pipeline {
  agent {
    node {
      label 'maven'
    }

  }
  stages {
    stage('获取项目代码') {
      agent none
      steps {
        git(url: 'https://gitee.com/Jayiloveyou/wzy-mall.git', credentialsId: 'gitee-id', branch: 'master', changelog: true, poll: false)
        sh 'echo "$PROJECT_NAME"  echo "$PROJECT_VERSION" '
      }
    }

    stage('代码质量检测和分析') {
      agent none
      steps {
        container('maven') {
          withCredentials([string(credentialsId : 'sonar-qube' ,variable : 'SONAR_TOKEN' ,)]) {
            withSonarQubeEnv('sonar') {
              sh ''' echo 当前目录 $(pwd)

              mvn clean install -Dmaven.test.skip=true -gs $(pwd)/mvn_settings.xml

              # 使用sonar-scanner进行代码分析
              echo "使用sonar-scanner进行代码分析..."

              # 检查是否已安装sonar-scanner
              if command -v sonar-scanner &> /dev/null; then
                echo "使用系统已安装的sonar-scanner..."
              else
                echo "下载并使用sonar-scanner..."
                # 下载sonar-scanner
                wget https://binaries.sonarsource.com/Distribution/sonar-scanner-cli/sonar-scanner-cli-4.7.0.2747-linux.zip
                unzip sonar-scanner-cli-4.7.0.2747-linux.zip
                export PATH=$PATH:$(pwd)/sonar-scanner-4.7.0.2747-linux/bin
              fi

              # 创建sonar-project.properties文件
              cat > sonar-project.properties << EOF
              # 项目基本信息
              sonar.projectKey=wzy-mall
              sonar.projectName=wzy-mall
              sonar.projectVersion=1.0

              # SonarQube服务器配置
              sonar.host.url=http://192.168.31.201:32248
              sonar.login=$SONAR_TOKEN

              # Java配置
              sonar.java.source=1.8
              sonar.java.target=1.8

              # 源代码路径（包含所有模块）
              sonar.sources=mall-commons/src/main/java,mall-ware/src/main/java,mall-member/src/main/java,mall-coupon/src/main/java,mall-order/src/main/java,mall-product/src/main/java,renren-fast-master/src/main/java,renren-generator-master/src/main/java,mall-gateway/src/main/java,mall-third-party/src/main/java,mall-search/src/main/java,mall-auth_server/src/main/java,mall-cart/src/main/java,mall-seckill/src/main/java

              # 编译后的class文件路径
              sonar.java.binaries=mall-commons/target/classes,mall-ware/target/classes,mall-member/target/classes,mall-coupon/target/classes,mall-order/target/classes,mall-product/target/classes,renren-fast-master/target/classes,renren-generator-master/target/classes,mall-gateway/target/classes,mall-third-party/target/classes,mall-search/target/classes,mall-auth_server/target/classes,mall-cart/target/classes,mall-seckill/target/classes

              # 排除路径
              sonar.exclusions=**/target/**,**/test/**,**/*Test.java,**/*Tests.java

              # 编码设置
              sonar.sourceEncoding=UTF-8
              EOF

              # 执行sonar-scanner
              sonar-scanner '''
            }

          }

        }

      }
    }

    stage('测试') {
      agent none
      steps {
        container('maven') {
          script {
            sh ''' mvn clean package -Dmaven.test.skip=true -gs $(pwd)/mvn_settings.xml '''
          }

        }

      }
    }

    stage('构建和推送镜像源') {
      agent none
      steps {
        container('maven') {
          script {
            sh 'mvn clean package -Dmaven.test.skip=true -gs $(pwd)/mvn_settings.xml  '
            sh 'cd "$PROJECT_NAME" && docker build -f Dockerfile -t $REGISTRY/$DOCKERHUB_NAMESPACE/"$PROJECT_NAME":SNAPSHOT-$BUILD_NUMBER . '
            withCredentials([usernamePassword(credentialsId : 'aliyun-id' ,passwordVariable : 'DOCKER_PASSWORD' ,usernameVariable : 'DOCKER_USERNAME' ,)]) {
              sh 'echo "$DOCKER_PASSWORD" | docker login "$REGISTRY" -u "$DOCKER_USERNAME" --password-stdin'
              sh 'echo "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":SNAPSHOT-"$BUILD_NUMBER"'
              sh 'docker tag  "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":SNAPSHOT-"$BUILD_NUMBER" "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":latest'
              sh 'docker push  "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":latest'
            }
          }

        }

      }
    }

    stage('准备项目并记录代码仓库标签') {
      agent none
      when {
        expression {
          return params.PROJECT_VERSION =~ /v.*/
        }

      }
      steps {
        container('maven') {
          input(message: '''@ws-admin
是否提交提交带有tag的发布版本和镜像?''', submitter: 'ws-admin')
          withCredentials([usernamePassword(credentialsId : 'gitee-id' ,passwordVariable : 'GITEE_PASSWORD' ,usernameVariable : 'GITEE_USERNAME' ,)]) {
            sh 'git config --global user.email "1518483751@qq.com" '
            sh 'git config --global user.name "我一路向北" '
            sh 'git tag -a "$PROJECT_VERSION" -m "$PROJECT_VERSION" '
            sh 'git push https://"$GITEE_USERNAME":"$GITEE_PASSWORD"@gitee.com/Jayiloveyou/wzy-mall.git --tags --ipv4'
          }

          sh 'docker tag  "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":SNAPSHOT-$BUILD_NUMBER "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":"$PROJECT_VERSION" '
          sh 'docker push  "$REGISTRY"/"$DOCKERHUB_NAMESPACE"/"$PROJECT_NAME":"$PROJECT_VERSION"'
        }

      }
    }

    stage('部署到k8s') {
      agent none
      steps {
        input(message: '''@ws-admin
是否确认部署到k8s？''', submitter: 'ws-admin')
        container('maven') {
          withCredentials([kubeconfigContent(credentialsId : 'kubeconfig' ,variable : 'KUBECONFIG_CONTENT' ,)]) {
            sh '''mkdir ~/.kube
              echo "$KUBECONFIG_CONTENT" > ~/.kube/config
              # 应用 YAML 配置
              envsubst < "$PROJECT_NAME"/deploy/deploy.yaml | kubectl apply -f -
              # 强制重启 Deployment 以使用最新镜像
              kubectl rollout restart deployment/$PROJECT_NAME -n sangomall-dev'''
          }

        }

      }
    }

  }
  environment {
    ALIYUN_ID = 'aliyun-id'
    GITEE_CREDENTIAL_ID = 'gitee-id'
    KUBECONFIG_CREDENTIAL_ID = 'kubeconfig'
    REGISTRY = 'crpi-nb0biqh8biporhrq.cn-shanghai.personal.cr.aliyuncs.com'
    DOCKERHUB_NAMESPACE = 'ali-repositories'
    GITEE_ACCOUNT = '17607138290'
    SONAR_CREDENTIAL_ID = 'sonar-qube'
  }
  parameters {
    string(name: 'PROJECT_VERSION', defaultValue: 'v1.0', description: '')
    string(name: 'PROJECT_NAME', defaultValue: '', description: '')
  }
}