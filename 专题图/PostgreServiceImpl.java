package com.orbita.thematic_product_data.service;

import com.orbita.thematic_product_core.annotation.DubboService;
import com.orbita.thematic_product_core.service.PostgreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@DubboService
public class PostgreServiceImpl implements PostgreService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Map<String, Object>> query(String sql) {
        return jdbcTemplate.queryForList(sql);
    }

    @Override
    public List<String> getAllPublicTables() {
        List<Map<String, Object>> tableMap = query("select tablename from pg_tables where schemaname='public'");
        return tableMap.stream().map(map -> map.get("tablename").toString()).collect(Collectors.toList());
    }

}
