#!/bin/bash

# 批量更新所有部署文件的 imagePullSecrets
# 将 aliyun-registry-secret 更新为 aliyunregistry

echo "正在更新所有部署文件的 imagePullSecrets..."

# 查找所有 deploy.yaml 文件并更新 imagePullSecrets
find . -name "deploy.yaml" -path "*/deploy/*" -exec sed -i 's/- name: aliyun-registry-secret/- name: aliyunregistry/g' {} \;

echo "✅ 所有部署文件的 imagePullSecrets 已更新为 aliyunregistry"

# 显示更新结果
echo "📋 更新后的文件列表："
find . -name "deploy.yaml" -path "*/deploy/*" -exec grep -l "aliyunregistry" {} \;

echo ""
echo "🔍 验证更新结果："
echo "检查是否还有遗漏的 aliyun-registry-secret："
find . -name "deploy.yaml" -path "*/deploy/*" -exec grep -l "aliyun-registry-secret" {} \; || echo "✅ 所有文件都已正确更新" 