pipeline {
    agent any
    environment {
        IMAGE = 'blueq0/backend-app'
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Compile') {
            steps { dir('backend') { sh 'mvn compile' } }
        }
        stage('Maven Package') {
            steps { dir('backend') { sh 'mvn clean package -DskipTests' } }
        }
        stage('Docker Build') {
            steps { dir('backend') { sh 'docker build -t backend-app:latest .' } }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials', usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker tag backend-app:latest $IMAGE:latest
                        docker push $IMAGE:latest
                    '''
                }
            }
        }
        stage('Deploy MySQL') {
            steps {
                sh '''
                    docker network inspect devops-network >/dev/null 2>&1 || docker network create devops-network
                    docker start mysql
                '''
            }
        }
        stage('Deploy Backend') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'mysql-backend-credentials', usernameVariable: 'DB_USER', passwordVariable: 'DB_PASS')]) {
                    sh '''
                        docker pull $IMAGE:latest
                        docker rm -f backend-app || true
                        docker run -d --name backend-app --network devops-network --restart unless-stopped -p 8083:8080 \
                          -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/devops_db \
                          -e SPRING_DATASOURCE_USERNAME="$DB_USER" \
                          -e SPRING_DATASOURCE_PASSWORD="$DB_PASS" \
                          $IMAGE:latest
                    '''
                }
            }
        }
        stage('Verify Deployment') {
            steps {
                sh '''
                    for i in $(seq 1 30); do
                        if docker logs backend-app 2>&1 | grep -q "Started BackendApplication"; then
                            echo "Backend started"
                            docker ps
                            exit 0
                        fi
                        sleep 5
                    done
                    docker logs backend-app
                    exit 1
                '''
            }
        }
    }
    post {
        success { echo 'CI/CD PIPELINE COMPLETED SUCCESSFULLY!' }
    }
}
