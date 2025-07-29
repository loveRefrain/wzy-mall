# 云原生电商平台（Java微服务K8S改造）

> 基于Kubernetes的云原生架构改造项目，整合APISIX网关、OpenELB负载均衡、SkyWalking链路追踪、EFK日志体系、RocketMQ消息队列及Nacos配置中心，实现高可用、可观测、弹性伸缩的分布式系统。

## 🌟 核心亮点
### 1. 全流量智能治理（APISIX + OpenELB）
- **高性能API网关**
    - 使用APISIX替代Nginx Ingress，QPS提升3倍（[基准测试报告](benchmark/apisix-vs-nginx.md)）
    - 动态路由配置：金丝雀发布、熔断限流（展示`route.yaml`配置）
- **云原生负载均衡**
    - OpenELB实现BGP模式负载均衡，替代阿里云SLB，成本降低60%
    - 保留客户端真实IP（`externalTrafficPolicy: Local`配置）

### 2. 全链路可观测性（SkyWalking + EFK）
- **分布式追踪**
    - SkyWalking监控Java微服务链路，P99延迟下降40%（[拓扑图截图](screenshots/skywalking-topo.png)）
    - 集成APISIX网关追踪（`skywalking-plugin`配置）
- **日志中心化**
    - EFK收集Pod日志，Kibana实现`trace_id`串联（[日志排查案例](docs/log-troubleshooting.md)）
    - 日志告警：RocketMQ消息堆积自动触发企业微信通知

### 3. 消息驱动架构（RocketMQ on K8S）
- **云原生消息队列**
    - 使用Operator部署RocketMQ 5.0集群（[部署清单](deploy/rocketmq-operator)）
    - 消息持久化：OpenEBS提供动态存储卷
- **流量削峰实践**
    - 订单峰值期间，RocketMQ堆积消息触发HPA自动扩容（[HPA配置](deploy/hpa-order-consumer.yaml)）

### 4. 配置与注册中心（Nacos高可用）
- **容器化Nacos集群**
    - StatefulSet部署3节点Nacos，MySQL外部化配置（[Nacos部署图](diagrams/nacos-arch.drawio)）
    - 从Eureka迁移到Nacos，服务发现效率提升50%
- **配置安全管理**
    - 敏感配置通过Secrets注入，并通过RBAC限制访问

### 5. 自动化流水线（Jenkins + GitOps）
- **CI/CD流水线**
  ```mermaid
  graph LR
    A[代码提交] --> B(Jenkins构建镜像)
    B --> C[推送镜像到Harbor]
    C --> D[ArgoCD同步部署]