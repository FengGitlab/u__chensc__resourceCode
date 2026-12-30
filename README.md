# JavaWebSocket.zip 来源核实与处理说明

> 核实日期：2026-12-29；判定口径：公开可重新获取且无业务改动的教程示例，删除本地副本并记录来源。

## JavaWebSocket（Java WebSocket 教学示例 Demo）

- 性质：**网络公开博客教程示例 Demo**（非严格意义的开源项目——无 LICENSE、无开源代码仓库，`.idea/vcs.xml` 中 `vcs=""`、无 remote）
- 来源：博客园 / CSDN「孤傲苍狼（gacl）」《Java后端WebSocket的Tomcat实现》配套示例，包名 `me.gacl.websocket`；另含 `com.byteslounge.websockets` 目录痕迹（源自 byteslounge 的 Java EE 7 WebSocket 教程，同为公开示例）
- 公开链接：
  - https://blog.csdn.net/evilcry2012/article/details/78661553 （原文 http://blog.chenzuhuang.com/archive/28.html ，文末提供「示例项目代码下载」）
  - https://www.byteslounge.com/tutorials/java-ee-html5-websocket-example
- 压缩包：`JavaWebSocket.zip`（27,197 B / 0.03 MB，SHA256 `936c12ffa308d8ebe58e3312d456cc21457fc90005eacd3f9d98379c5018dfc4`，54 个条目）
- 内容：`src/main/java/me/gacl/websocket/WebSocketTest.java`、`index.jsp`（标题「Java后端WebSocket的Tomcat实现」、`ws://localhost:8080/websocket`）、`pom.xml`（仅依赖 `javaee-api:7.0`）、`.idea/` 与 `target/` 编译产物
- 改动核对：核心源码与公开教程逐行一致，无业务定制、无现场配置或凭据
- 判定：公开可重下的教程示例、无自研价值 → 已删除本地副本（test 与 csc 两侧同步删除）

## 保留
- 同目录其余文件（`XssFilterUtil.java`、`专题图`、`pom.xml`、配置 txt 等）非本次核实范围，保持不动。
