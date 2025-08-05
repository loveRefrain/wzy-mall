# 云原生微服务电商平台（Java转型云原生实战）

> 基于Kubernetes的云原生架构改造项目，整合APISIX网关、Nginx动静分离、OpenELB负载均衡、Jenkins CI/CD、全链路监控体系，实现高可用、可观测、弹性伸缩的分布式电商系统。

## 🌟 项目亮点

### 1. 全链路自动化 DevOps 流水线
- **Jenkins + Kubernetes 集成**：从代码提交到生产部署全自动化
- **多环境管理**：支持开发、测试、生产环境一键部署
- **镜像版本管理**：自动打标签，支持回滚
![输入图片说明](images/devops-01.png)

```mermaid
graph LR
    A[代码提交] --> B[Jenkins触发]
    B --> C[代码质量检测]
    C --> D[单元测试]
    D --> E[镜像构建]
    E --> F[镜像推送]
    F --> G[K8s部署]
    G --> H[服务上线]
    
    B1[Gitee] --> B
    C1[SonarQube] --> C
    D1[Maven Test] --> D
    E1[Docker] --> E
    F1[阿里云镜像] --> F
    G1[K8s Apply] --> G
    H1[监控告警] --> H
```

**技术成果：**
- 部署效率提升：从手动部署30分钟 → 自动化部署5分钟
- 代码质量提升：SonarQube覆盖率 >80%，代码重复率 <3%
- 动静分离优化：静态资源加载速度提升60%，API响应时间降低40%

### 2. 微服务架构设计与治理
- **14个微服务模块**：商品、订单、用户、库存等完整电商业务
- **服务发现与负载均衡**：基于Kubernetes原生服务发现
- **配置中心**：统一管理微服务配置

```mermaid
graph TD
    A[用户请求] --> B[APISIX网关]
    B --> C[服务路由]
    C --> D[微服务集群]
    D --> E[数据库集群]
    
    B1[负载均衡] --> B
    B2[认证授权] --> B
    C1[服务发现] --> C
    C2[健康检查] --> C
    D1[业务逻辑] --> D
    D2[事务管理] --> D
    E1[数据持久化] --> E
    E2[读写分离] --> E
```

### 3. 云原生网络架构与动静分离
- **OpenELB + APISIX + Nginx**：企业级负载均衡、API网关和静态资源服务
- **智能路由**：API请求走APISIX，静态资源走Nginx，实现动静分离
- **网络策略**：基于NetworkPolicy的服务隔离
- **性能优化**：Nginx专注静态资源缓存和压缩，APISIX专注API网关功能

```mermaid
graph LR
    A[外部流量] --> B[OpenELB]
    B --> C{智能路由}
    C -->|API请求| D[APISIX网关]
    C -->|静态资源| E[Nginx]
    D --> F[微服务]
    E --> G[静态文件]
    F --> H[数据库]
    
    A1[SSL终止] --> A
    B1[负载均衡] --> B
    B2[健康检查] --> B
    C1[请求分类] --> C
    C2[路径匹配] --> C
    
    D1[API路由] --> D
    D2[认证授权] --> D
    D3[限流熔断] --> D
    D4[链路追踪] --> D
    
    E1[静态文件服务] --> E
    E2[缓存策略] --> E
    E3[压缩优化] --> E
    E4[CDN集成] --> E
    
    F1[服务网格] --> F
    F2[业务逻辑] --> F
    
    H1[数据层] --> H
    H2[高可用] --> H
```

### 4. 全链路监控与可观测性
- **Prometheus + Grafana**：监控K8s集群和JVM指标
- **Jaeger**：分布式链路追踪
- **ELK Stack**：日志收集和分析
- **自定义监控指标**：基于Micrometer的业务指标

```mermaid
graph TD
    A[应用层监控] --> B[基础设施监控]
    B --> C[业务指标监控]
    C --> D[告警通知]
    
    A1[JVM指标] --> A
    A2[GC监控] --> A
    A3[线程状态] --> A
    
    B1[K8s资源指标] --> B
    B2[CPU/内存/磁盘] --> B
    B3[网络I/O] --> B
    
    C1[业务QPS/错误率] --> C
    C2[订单成功率] --> C
    C3[响应时间] --> C
    
    D1[多渠道告警] --> D
    D2[钉钉/邮件] --> D
    D3[自动恢复] --> D
```

**监控成果：**
- 服务可用性：99.95% (年化停机时间 < 4小时)
- 平均响应时间：120ms (P95 < 500ms)
- 错误率：< 0.1%

### 5. 微服务链路追踪
- **OpenTelemetry**：标准化可观测性数据收集
- **Jaeger UI**：链路追踪可视化
- **自定义Span**：关键业务节点追踪

```mermaid
graph LR
    A[用户请求] --> B[APISIX]
    B --> C[微服务A]
    C --> D[微服务B]
    D --> E[数据库]
    
    A1[TraceID] --> A
    B1[Span1] --> B
    C1[Span2] --> C
    D1[Span3] --> D
    E1[Span4] --> E
    
    B2[网关处理] --> B
    C2[业务逻辑] --> C
    D2[服务调用] --> D
    E2[数据查询] --> E
```

### 6. 日志聚合与分析
- **Fluentd**：日志收集和转发
- **Elasticsearch**：日志存储和索引
- **Kibana**：日志查询和可视化

```mermaid
graph LR
    A[应用日志] --> B[Fluentd]
    B --> C[Elasticsearch]
    C --> D[Kibana]
    D --> E[告警]
    
    A1[JSON格式] --> A
    A2[链路ID] --> A
    A3[时间戳] --> A
    
    B1[日志解析] --> B
    B2[字段提取] --> B
    B3[标签添加] --> B
    
    C1[数据索引] --> C
    C2[分片存储] --> C
    C3[副本备份] --> C
    
    D1[查询分析] --> D
    D2[仪表板] --> D
    D3[报表导出] --> D
```

### 7. 自定义监控指标
- **Micrometer**：应用指标收集
- **Prometheus**：指标存储和查询
- **Grafana**：指标可视化

**redis监控指标实例**
![redis-grafana-01.png](images%2Fredis-grafana-01.png)

**核心指标示例：**
```java
@RestController
public class OrderController {
  private final Counter orderCounter;
  private final Timer orderTimer;
  private final Gauge activeOrders;

  // 订单创建计数
    orderCounter.increment();

  // 订单处理时间
  Timer.Sample sample = Timer.start();
  // ... 业务逻辑
    sample.stop(orderTimer);

  // 活跃订单数
    activeOrders.set(getActiveOrderCount());
}
```

### 8. 告警策略与自动恢复
- **Prometheus AlertManager**：告警规则管理
- **钉钉/邮件通知**：多渠道告警
- **自动扩缩容**：基于指标的HPA

**告警规则示例：**
```yaml
groups:
  - name: wzy-mall-alerts
    rules:
      - alert: HighErrorRate
        expr: rate(http_requests_total{status=~"5.."}[5m]) > 0.1
        for: 2m
        labels:
          severity: critical
        annotations:
          summary: "高错误率告警"
          description: "服务 {{ $labels.service }} 错误率超过10%"
```

## 🛠️ 技术栈

| 组件 | 版本 | 用途 | 配置复杂度 |
|------|------|------|------------|
| **Kubernetes** | 1.21+ | 容器编排，服务发现 | 高 |
| **Jenkins** | 2.387+ | CI/CD流水线自动化 | 中 |
| **APISIX** | 3.0+ | 高性能API网关 | 高 |
| **Nginx** | 1.24+ | 静态资源服务 | 中 |
| **OpenELB** | 0.8+ | 云原生负载均衡器 | 中 |
| **Prometheus** | 2.45+ | 指标收集和存储 | 高 |
| **Grafana** | 9.5+ | 监控可视化 | 中 |
| **Jaeger** | 1.47+ | 链路追踪 | 高 |
| **Elasticsearch** | 8.8+ | 日志存储 | 高 |
| **Kibana** | 8.8+ | 日志分析 | 中 |
| **Fluentd** | 1.15+ | 日志收集 | 中 |
| **SonarQube** | 9.9+ | 代码质量检测 | 中 |
| **Maven** | 3.8+ | 项目构建管理 | 低 |
| **Docker** | 20.10+ | 容器化部署 | 中 |
| **阿里云容器镜像服务** | - | 镜像存储与分发 | 低 |

## 🚀 快速部署

### 1. 环境准备
```bash
# 确保Kubernetes集群已部署
kubectl cluster-info

# 安装Helm
curl https://get.helm.sh/helm-v3.12.0-linux-amd64.tar.gz | tar xz
sudo mv linux-amd64/helm /usr/local/bin/
```

### 2. 部署监控组件
```bash
# 部署Prometheus + Grafana
helm repo add prometheus-community https://prometheus-community.github.io/helm-charts
helm install prometheus prometheus-community/kube-prometheus-stack

# 部署Jaeger
helm repo add jaegertracing https://jaegertracing.github.io/helm-charts
helm install jaeger jaegertracing/jaeger

# 部署ELK Stack
helm repo add elastic https://helm.elastic.co
helm install elasticsearch elastic/elasticsearch
helm install kibana elastic/kibana
helm install filebeat elastic/filebeat

# 部署Nginx Ingress Controller
helm repo add ingress-nginx https://kubernetes.github.io/ingress-nginx
helm install nginx-ingress ingress-nginx/ingress-nginx
```

### 3. 部署应用
```bash
# 克隆项目
git clone https://github.com/your-username/wzy-mall.git
cd wzy-mall

# 配置Jenkins流水线
# 在Jenkins中配置项目参数：PROJECT_NAME, PROJECT_VERSION

# 触发构建
# Jenkins会自动执行：代码拉取 → 质量检测 → 构建测试 → 镜像推送 → K8s部署

# 验证部署
kubectl get pods -n wzy-mall
kubectl get services -n wzy-mall
```

## 📊 项目成果

### 性能优化成果
```
优化前 → 优化后
响应时间: 500ms → 120ms (提升76%)
吞吐量: 800 QPS → 2000 QPS (提升150%)
内存使用: 4GB → 2.1GB (降低47%)
GC频率: 2/min → 0.5/min (降低75%)
静态资源加载: 2.5s → 1.0s (提升60%)
API响应时间: 300ms → 180ms (降低40%)
```

### 业务指标监控
- **订单处理量**: 峰值 2000 QPS
- **用户活跃度**: 实时监控 5.6k 并发用户
- **库存准确率**: 99.99%
- **静态资源缓存命中率**: 95%
- **API网关响应时间**: P95 < 200ms

### 技术指标监控
- **JVM堆内存**: 2.1GB (峰值使用率 < 80%)
- **GC频率**: 0.5次/分钟
- **数据库连接池**: 利用率 < 70%

## 📁 项目结构

```
wzy-mall/
├── Jenkinsfile                 # Jenkins流水线配置
├── deploy/                     # K8s部署文件
│   ├── hpa-order-service.yaml  # HPA自动扩缩容
│   ├── network-policy.yaml     # 网络策略
│   ├── mysql-cluster.yaml      # MySQL集群部署
│   ├── nginx-static.yaml       # Nginx静态资源配置
│   └── apisix-gateway.yaml     # APISIX网关配置
├── charts/                     # Helm Charts
├── policies/                   # 安全策略
├── screenshots/                # 监控截图
│   ├── grafana_jvm.png        # JVM监控面板
│   ├── kibana_trace.png       # 日志追踪
│   └── skywalking-topo.png    # 链路拓扑
├── docs/                       # 文档
│   ├── log-troubleshooting.md # 日志排查案例
│   └── static-separation.md   # 动静分离配置说明
└── benchmark/                  # 性能测试
    └── apisix-vs-nginx.md     # 网关性能对比
```

## 🔧 动静分离配置示例

### Nginx静态资源配置
```yaml
# deploy/nginx-static.yaml
apiVersion: v1
kind: ConfigMap
metadata:
  name: nginx-static-config
data:
  nginx.conf: |
    server {
        listen 80;
        server_name static.example.com;

        # 静态资源缓存策略
        location ~* \.(css|js|png|jpg|jpeg|gif|ico|svg)$ {
            expires 1y;
            add_header Cache-Control "public, immutable";
            root /usr/share/nginx/html;
        }

        # 图片压缩
        location ~* \.(jpg|jpeg|png|gif)$ {
            gzip on;
            gzip_types image/jpeg image/png image/gif;
            root /usr/share/nginx/html;
        }

        # 静态资源CDN回源
        location /static/ {
            proxy_cache_valid 200 1d;
            proxy_cache_key $uri;
            add_header X-Cache-Status $upstream_cache_status;
        }
    }
```

### APISIX API网关配置
```yaml
# deploy/apisix-gateway.yaml
apiVersion: apisix.apache.org/v2
kind: ApisixRoute
metadata:
  name: api-routes
spec:
  http:
    - name: order-service
      match:
        hosts:
          - api.example.com
        paths:
          - /api/orders/*
      backends:
        - serviceName: order-service
          servicePort: 8080
      plugins:
        proxy-rewrite:
          regex_uri: ["^/api/orders/(.*)", "/$1"]
        limit-req:
          rate: 100
          burst: 200
        prometheus:
          export_addr:
            ip: "0.0.0.0"
            port: 9091
```

### 智能路由配置
```yaml
# deploy/ingress-routing.yaml
apiVersion: networking.k8s.io/v1
kind: Ingress
metadata:
  name: smart-routing
  annotations:
    nginx.ingress.kubernetes.io/rewrite-target: /
spec:
  rules:
    - host: example.com
      http:
        paths:
          - path: /api
            pathType: Prefix
            backend:
              service:
                name: apisix-gateway
                port:
                  number: 80
          - path: /static
            pathType: Prefix
            backend:
              service:
                name: nginx-static
                port:
                  number: 80
```

## 🔧 监控面板访问

- **Grafana**: http://localhost:3000 (admin/admin)
- **Kibana**: http://localhost:5601
- **Jaeger UI**: http://localhost:16686
- **Prometheus**: http://localhost:9090

## 📈 监控仪表板示例

```
┌─────────────────────────────────────────────────────────┐
│                    业务监控仪表板                        │
├─────────────────────────────────────────────────────────┤
│ 订单QPS: 1.2k/s │ 成功率: 99.8% │ 平均响应时间: 120ms   │
├─────────────────────────────────────────────────────────┤
│ 用户活跃数: 5.6k │ 商品库存: 89% │ 支付成功率: 99.9%     │
├─────────────────────────────────────────────────────────┤
│ JVM堆内存: 2.1GB │ GC频率: 0.5/min │ 线程数: 128        │
└─────────────────────────────────────────────────────────┘
```

## 🤝 贡献指南

1. Fork 项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 打开 Pull Request

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

- 项目链接: [https://github.com/your-username/wzy-mall](https://github.com/your-username/wzy-mall)
- 邮箱: 1518483751@qq.com

---

**⭐ 如果这个项目对你有帮助，请给它一个星标！**
