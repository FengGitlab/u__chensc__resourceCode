package com.orbita.thematic_product_data.service;

import com.orbita.thematic_product_core.annotation.DubboService;
import com.orbita.thematic_product_core.exception.GeoServerException;
import com.orbita.thematic_product_core.service.GeoServerService;
import it.geosolutions.geoserver.rest.GeoServerRESTManager;
import it.geosolutions.geoserver.rest.GeoServerRESTPublisher;
import it.geosolutions.geoserver.rest.GeoServerRESTReader;
import it.geosolutions.geoserver.rest.encoder.GSLayerEncoder;
import it.geosolutions.geoserver.rest.encoder.datastore.GSPostGISDatastoreEncoder;
import it.geosolutions.geoserver.rest.encoder.feature.GSFeatureTypeEncoder;
import org.springframework.beans.factory.annotation.Value;

import java.net.MalformedURLException;
import java.net.URL;

@DubboService
public class GeoServerServiceImpl implements GeoServerService {

    @Value("${geoserver.url}")
    private String geoserverUrl;

    @Value("${geoserver.username}")
    private String geoserverUsername;

    @Value("${geoserver.password}")
    private String geoserverPassword;

    @Value("${geoserver.workspace}")
    private String geoserverWorkspace;

    @Value("${spring.datasource.url}")
    private String dataSourceUrl;

    @Value("${spring.datasource.username}")
    private String dataSourceUsername;

    @Value("${spring.datasource.password}")
    private String dataSourcePassword;

    @Override
    public void publishPostgre(String name) throws MalformedURLException, GeoServerException {
        GeoServerRESTManager manager = new GeoServerRESTManager(
                new URL(geoserverUrl),
                geoserverUsername,
                geoserverPassword);

        GeoServerRESTPublisher publisher = manager.getPublisher();
        GeoServerRESTReader reader = manager.getReader();

        if (!reader.existsWorkspace(geoserverWorkspace)) {
            publisher.createWorkspace(geoserverWorkspace);
        }

        if (!reader.existsDatastore(geoserverWorkspace, name)) {
            GSPostGISDatastoreEncoder store = new GSPostGISDatastoreEncoder(name);

            // jdbc:postgresql://127.0.0.1:5432/postgis_sample?useSSL=true
            String postgreInfo = dataSourceUrl.substring(dataSourceUrl.indexOf("://") + 3);
            String postgreHost = postgreInfo.substring(0, postgreInfo.indexOf(":"));
            int postgrePort = Integer.parseInt(postgreInfo.substring(postgreInfo.indexOf(":") + 1, postgreInfo.indexOf("/")));
            String postgreDatabase = postgreInfo.substring(postgreInfo.indexOf("/") + 1,
                    postgreInfo.contains("?") ? postgreInfo.indexOf("?") : postgreInfo.length());

            store.setHost(postgreHost);//设置url
            store.setPort(postgrePort);//设置端口
            store.setUser(dataSourceUsername);// 数据库的用户名
            store.setPassword(dataSourcePassword);// 数据库的密码
            store.setDatabase(postgreDatabase);// 那个数据库;
            store.setSchema("public"); //当前先默认使用public这个schema
            store.setConnectionTimeout(20);// 超时设置
            store.setMaxConnections(20); // 最大连接数
            store.setMinConnections(1);     // 最小连接数
            store.setExposePrimaryKeys(true);

            boolean success = manager.getStoreManager().create(geoserverWorkspace, store);

            if (!success) {
                throw new GeoServerException("发布数据存储失败，请查看GeoServer日志");
            }

            if (!reader.existsLayer(geoserverWorkspace, name)) {
                GSFeatureTypeEncoder encoder = new GSFeatureTypeEncoder();
                encoder.setTitle(name);
                encoder.setName(name);
                GSLayerEncoder layerEncoder = new GSLayerEncoder();
                boolean publish = publisher.publishDBLayer(geoserverWorkspace, name, encoder, layerEncoder);

                if (!publish) {
                    throw new GeoServerException("发布图层失败，请查看GeoServer日志");
                }
            } else {
                throw new GeoServerException("该影像名已存在于GeoServer图层之中");
            }
        } else {
            throw new GeoServerException("该影像名已存在于GeoServer数据存储之中");
        }

    }


}
