# leyou

乐优商城是基于 Spring Boot 2 和 Spring Cloud 的微服务电商项目，包含注册中心、网关、商品、搜索、页面、用户、鉴权、上传、短信等模块，使用 MySQL、Elasticsearch、Redis、RabbitMQ 等技术，需要 JDK 8 和 Maven 构建。先启动注册中心，再依次启动网关和其他服务。

## 模块

| 目录 | 服务名 | 端口 | 作用 |
| --- | --- | --- | --- |
| `ly-registry` | ly-registy | 10086 | Eureka 注册中心 |
| `ly-gateway` | api-gateway | 10010 | Zuul 网关，统一入口 `/api`，登录校验 |
| `ly-item/ly-item-service` | item-service | 8081 | 商品：品牌、分类、规格、SPU/SKU |
| `ly-upload` | upload-service | 8082 | 图片上传，存到本地磁盘 |
| `ly-search` | search-service | 8083 | 商品搜索（Elasticsearch） |
| `ly-page` | page-service | 8084 | 商品详情页渲染（Thymeleaf） |
| `ly-user/ly-user-service` | user-service | 8085 | 用户注册与数据校验 |
| `ly-smessage` | sms-service | 8085 | 短信验证码（阿里云 + Redis），不注册到 Eureka |
| `ly-auth/ly-auth-service` | auth-service | 8087 | 登录鉴权，签发 JWT |

公共模块，不单独启动：

- `ly-common`：通用工具、异常处理、分页结果
- `ly-item/ly-item-interface`、`ly-user/ly-user-interface`、`ly-auth/ly-auth-common`：各服务的 Feign 接口、实体类和 JWT 工具

> 注意：`user-service` 和 `sms-service` 配置的端口都是 8085，同时启动会冲突，需要先改掉其中一个。
