# 云原生微服务电商平台（Java转型云原生实战）

# 云原生微服务电商平台实际架构图

## 整体架构图

```mermaid
graph TB
    subgraph "外部访问层"
        A1[用户浏览器]
        A2[移动端APP]
        A3[第三方API]
    end
    
    subgraph "安全防护层"
        B[网安云<br/>接口与静态资源分离<br/>WAF/CDN]
    end
    
    subgraph "API网关层"
        C1[Opeinx<br/>OpenResty/Nginx]
        C2[Apache APISIX<br/>API Gateway]
        C3[图害制<br/>Image Processing]
    end
    
    subgraph "微服务层"
        D1[mall-gateway<br/>内部网关]
        D2[mall-auth<br/>认证授权]
        D3[mall-product<br/>商品服务]
        D4[mall-user<br/>用户服务<br/>缓存]
    end
    
    subgraph "中间件层"
        E1[分布式ID<br/>Snowflake算法]
        E2[消息队列<br/>RabbitMQ]
        E3[数据库<br/>MySQL]
        E4[Redis<br/>缓存]
    end
    
    subgraph "日志监控层"
        F[ELK Stack<br/>Elasticsearch<br/>Logstash<br/>Kibana]
    end
    
    subgraph "中央服务管理"
        G[中串服务局<br/>Central Service Bureau]
    end
    
    %% 连接关系
    A1 --> B
    A2 --> B
    A3 --> B
    
    B --> C1
    B --> C2
    B --> C3
    
    C1 <--> C2
    C2 <--> C3
    
    C2 --> D1
    C2 --> D2
    C2 --> D3
    C2 --> D4
    
    D1 --> E1
    D2 --> E1
    D3 --> E1
    D4 --> E1
    
    D1 --> E2
    D2 --> E2
    D3 --> E2
    D4 --> E2
    
    D1 --> E3
    D2 --> E3
    D3 --> E3
    D4 --> E3
    
    D1 --> E4
    D2 --> E4
    D3 --> E4
    D4 --> E4
    
    E3 --> F
    E4 --> F
    
    D1 --> G
    D2 --> G
    D3 --> G
    D4 --> G
    F --> G
```

## 详细架构图

```mermaid
graph TB
    subgraph "用户访问层"
        A1[Web用户]
        A2[移动用户]
        A3[API调用方]
    end
    
    subgraph "安全防护层"
        B[网安云<br/>WAF防火墙<br/>DDoS防护<br/>SSL/TLS终止<br/>静态资源CDN]
    end
    
    subgraph "负载均衡层"
        C1[Opeinx<br/>OpenResty<br/>自定义逻辑处理<br/>请求预处理]
        C2[Apache APISIX<br/>API网关<br/>路由转发<br/>认证授权<br/>限流熔断]
        C3[图害制<br/>图片处理服务<br/>水印添加<br/>图片压缩<br/>内容审核]
    end
    
    subgraph "业务微服务层"
        D1[mall-gateway<br/>内部网关<br/>服务聚合<br/>协议转换]
        D2[mall-auth<br/>用户认证<br/>权限管理<br/>Token验证]
        D3[mall-product<br/>商品管理<br/>库存管理<br/>分类管理]
        D4[mall-user<br/>用户管理<br/>会员服务<br/>缓存优化]
    end
    
    subgraph "基础服务层"
        E1[分布式ID生成<br/>Snowflake算法<br/>全局唯一ID]
        E2[消息队列<br/>RabbitMQ<br/>异步通信<br/>解耦服务]
        E3[关系数据库<br/>MySQL主从<br/>数据持久化]
        E4[缓存服务<br/>Redis集群<br/>热点数据缓存]
    end
    
    subgraph "监控运维层"
        F[ELK日志栈<br/>Elasticsearch<br/>Logstash<br/>Kibana<br/>日志收集分析]
    end
    
    subgraph "中央管理"
        G[中串服务局<br/>服务注册发现<br/>配置管理<br/>监控告警<br/>运维管理]
    end
    
    %% 连接关系
    A1 --> B
    A2 --> B
    A3 --> B
    
    B --> C1
    B --> C2
    B --> C3
    
    C1 <--> C2
    C2 <--> C3
    
    C2 --> D1
    C2 --> D2
    C2 --> D3
    C2 --> D4
    
    D1 --> E1
    D2 --> E1
    D3 --> E1
    D4 --> E1
    
    D1 --> E2
    D2 --> E2
    D3 --> E2
    D4 --> E2
    
    D1 --> E3
    D2 --> E3
    D3 --> E3
    D4 --> E3
    
    D1 --> E4
    D2 --> E4
    D3 --> E4
    D4 --> E4
    
    E3 --> F
    E4 --> F
    
    D1 --> G
    D2 --> G
    D3 --> G
    D4 --> G
    F --> G
```

## 数据流架构图

```mermaid
sequenceDiagram
    participant User as 用户
    participant WAF as 网安云WAF
    participant Opeinx as Opeinx
    participant APISIX as Apache APISIX
    participant ImageProc as 图害制
    participant Gateway as mall-gateway
    participant Auth as mall-auth
    participant Product as mall-product
    participant UserService as mall-user
    participant Snowflake as 分布式ID
    participant RabbitMQ as 消息队列
    participant MySQL as MySQL数据库
    participant Redis as Redis缓存
    participant ELK as ELK日志栈
    participant Central as 中串服务局
    
    User->>WAF: HTTP请求
    WAF->>WAF: 安全检查
    WAF->>Opeinx: 转发请求
    Opeinx->>Opeinx: 请求预处理
    Opeinx->>APISIX: 路由转发
    
    alt 图片请求
        APISIX->>ImageProc: 图片处理
        ImageProc->>ImageProc: 水印/压缩
        ImageProc-->>APISIX: 处理结果
    end
    
    APISIX->>Gateway: API请求
    Gateway->>Auth: 认证验证
    Auth->>Redis: 查询Token
    Redis-->>Auth: Token信息
    Auth-->>Gateway: 认证结果
    
    Gateway->>Product: 商品查询
    Product->>Redis: 查询缓存
    alt 缓存命中
        Redis-->>Product: 商品数据
    else 缓存未命中
        Product->>MySQL: 查询数据库
        MySQL-->>Product: 商品数据
        Product->>Redis: 更新缓存
    end
    Product-->>Gateway: 商品信息
    
    Gateway->>UserService: 用户信息
    UserService->>Snowflake: 生成用户ID
    Snowflake-->>UserService: 唯一ID
    UserService->>RabbitMQ: 发送用户事件
    UserService-->>Gateway: 用户信息
    
    Gateway-->>APISIX: 响应数据
    APISIX-->>Opeinx: 响应转发
    Opeinx-->>WAF: 响应数据
    WAF-->>User: HTTP响应
    
    Product->>ELK: 记录日志
    UserService->>ELK: 记录日志
    Gateway->>ELK: 记录日志
    
    ELK->>Central: 上报监控数据
    Central->>Central: 聚合分析
```

## 网络架构图

```mermaid
graph LR
    subgraph "外部网络"
        A[Internet]
    end
    
    subgraph "安全防护层"
        B[网安云WAF<br/>DDoS防护<br/>CC攻击防护]
    end
    
    subgraph "网关层"
        C1[Opeinx<br/>OpenResty<br/>端口: 80/443]
        C2[Apache APISIX<br/>API网关<br/>端口: 9080]
        C3[图害制<br/>图片处理<br/>端口: 8080]
    end
    
    subgraph "微服务层"
        D1[mall-gateway<br/>端口: 8072]
        D2[mall-auth<br/>端口: 30000]
        D3[mall-product<br/>端口: 8040]
        D4[mall-user<br/>端口: 20300]
    end
    
    subgraph "中间件层"
        E1[Snowflake<br/>端口: 8080]
        E2[RabbitMQ<br/>端口: 5672]
        E3[MySQL<br/>端口: 3306]
        E4[Redis<br/>端口: 6379]
    end
    
    subgraph "监控层"
        F[ELK Stack<br/>Elasticsearch: 9200<br/>Kibana: 5601]
    end
    
    A --> B
    B --> C1
    B --> C2
    B --> C3
    
    C1 <--> C2
    C2 <--> C3
    
    C2 --> D1
    C2 --> D2
    C2 --> D3
    C2 --> D4
    
    D1 --> E1
    D2 --> E1
    D3 --> E1
    D4 --> E1
    
    D1 --> E2
    D2 --> E2
    D3 --> E2
    D4 --> E2
    
    D1 --> E3
    D2 --> E3
    D3 --> E3
    D4 --> E3
    
    D1 --> E4
    D2 --> E4
    D3 --> E4
    D4 --> E4
    
    E3 --> F
    E4 --> F
```

## 部署架构图

```mermaid
graph TB
    subgraph "K8s节点1"
        A1[Node1]
        A2[网安云WAF Pod]
        A3[Opeinx Pod]
        A4[Apache APISIX Pod]
    end
    
    subgraph "K8s节点2"
        B1[Node2]
        B2[mall-gateway Pod]
        B3[mall-auth Pod]
        B4[图害制 Pod]
    end
    
    subgraph "K8s节点3"
        C1[Node3]
        C2[mall-product Pod]
        C3[mall-user Pod]
        C4[RabbitMQ Pod]
    end
    
    subgraph "K8s节点4"
        D1[Node4]
        D2[MySQL Master Pod]
        D3[MySQL Slave Pod]
        D4[Redis Pod]
    end
    
    subgraph "K8s节点5"
        E1[Node5]
        E2[Elasticsearch Pod]
        E3[Logstash Pod]
        E4[Kibana Pod]
    end
    
    A2 --> A3
    A3 --> A4
    A4 --> B2
    A4 --> B3
    A4 --> B4
    
    B2 --> C2
    B2 --> C3
    B3 --> C2
    B3 --> C3
    
    C2 --> D2
    C3 --> D2
    C4 --> D2
    
    B2 --> D4
    C2 --> D4
    C3 --> D4
    
    B2 --> C4
    C2 --> C4
    C3 --> C4
    
    D2 --> E2
    D4 --> E2
    C4 --> E2
    
    E2 --> E3
    E3 --> E4
```

## 技术栈架构图

```mermaid
graph TB
    subgraph "前端技术"
        A1[Vue.js/React]
        A2[移动端APP]
        A3[第三方SDK]
    end
    
    subgraph "网关技术"
        B1[OpenResty<br/>Lua脚本]
        B2[Apache APISIX<br/>动态路由]
        B3[图片处理服务<br/>ImageMagick]
    end
    
    subgraph "微服务技术"
        C1[Spring Cloud Gateway]
        C2[Spring Security]
        C3[Spring Boot]
        C4[MyBatis Plus]
    end
    
    subgraph "中间件技术"
        D1[Snowflake算法<br/>分布式ID]
        D2[RabbitMQ<br/>AMQP协议]
        D3[MySQL<br/>主从复制]
        D4[Redis<br/>集群模式]
    end
    
    subgraph "监控技术"
        E1[Elasticsearch<br/>分布式搜索]
        E2[Logstash<br/>日志收集]
        E3[Kibana<br/>数据可视化]
    end
    
    subgraph "容器技术"
        F1[Docker<br/>容器化]
        F2[Kubernetes<br/>编排调度]
        F3[Helm<br/>包管理]
    end
    
    A1 --> B1
    A2 --> B1
    A3 --> B1
    
    B1 --> B2
    B2 --> B3
    
    B2 --> C1
    B2 --> C2
    B2 --> C3
    B2 --> C4
    
    C1 --> D1
    C2 --> D1
    C3 --> D1
    C4 --> D1
    
    C1 --> D2
    C2 --> D2
    C3 --> D2
    C4 --> D2
    
    C1 --> D3
    C2 --> D3
    C3 --> D3
    C4 --> D3
    
    C1 --> D4
    C2 --> D4
    C3 --> D4
    C4 --> D4
    
    D3 --> E1
    D4 --> E1
    D2 --> E1
    
    E1 --> E2
    E2 --> E3
    
    C1 --> F1
    C2 --> F1
    C3 --> F1
    C4 --> F1
    
    F1 --> F2
    F2 --> F3
```


> 基于Kubernetes的云原生架构改造项目，整合APISIX网关、Nginx动静分离、OpenELB负载均衡、Jenkins CI/CD、全链路监控体系，实现高可用、可观测、弹性伸缩的分布式电商系统。
![kubesphere-01.png](images%2Fkubesphere-01.png)
## 🌟 项目亮点

### 1. 全链路自动化 DevOps 流水线
- **Jenkins + Kubernetes 集成**：从代码提交到生产部署全自动化
- **多环境管理**：支持开发、测试、生产环境一键部署
- **镜像版本管理**：自动打标签，支持回滚
![devops-01.png](images%2Fdevops-01.png)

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

模版：1860
![pro-linux-01.png](images%2Fpro-linux-01.png)
![pro-linux-02.png](images%2Fpro-linux-02.png)

## 📈 监控仪表板示例
** redis **
模版：763
![redis-grafana-01.png](images%2Fredis-grafana-01.png)

** mall-order **
模版：4701、12856
![mall-order-01.png](images%2Fmall-order-01.png)
![mall-order-02.png](images%2Fmall-order-02.png)

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

- 项目链接: [https://github.com/your-username/wzy-mall](https://github.com/your-username/wzy-mall)
- 邮箱: 1518483751@qq.com

---

**⭐ 如果这个项目对你有帮助，请给它一个星标！**
