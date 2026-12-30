# SVN 工作副本转换说明

- 来源：`N:\L盘备份\3-备份-TODO\csc\resourceCode`（SVN 1.7 工作副本，`.svn/wc.db` 含 570 个 NODES、BASE 终态 322 节点）。
- 可见修订（按 `changed_revision`）：90、115、125、126、129、130、135、138、155、182（2018-03-12 至 2018-04-04，作者 xuc / xiaowb）。
- 原 SVN 服务器不可达且无 dump，本仓库按 `changed_revision` / `changed_author` / `changed_date` 递增重建提交链；提交内容来自工作副本终态中对应修订的节点，**不等同服务端完整历史**。
- 安全处理：`微信开发配置.txt` 中的 `APP_SECRET`、`API_KEY` 已替换为 `REDACTED_CREDENTIAL`；`微信支付证书.zip` 含商户私钥（`apiclient_key.pem` / `apiclient_cert.p12`），按凭据纪律排除未推送；本地原始文件未改动。
