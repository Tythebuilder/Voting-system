pipeline {
    agent any
    environment {
        DOCKER_IMAGE = "sabarishselva23/voting-system:latest"
    }
    tools {
        maven 'Maven-3.9'   // Must match the name configured in Jenkins → Manage Jenkins → Tools
        jdk 'JDK-17'        // Must match the name configured in Jenkins → Manage Jenkins → Tools
    }
    stages {
        stage('Clone Repository') {
            steps {
                git branch: 'master',
                    url: 'https://github.com/Tythebuilder/Voting-system.git'
            }
        }
        stage('Build with Maven') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }
        stage('Run JUnit Tests') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/surefire-reports/*.xml', allowEmptyArchive: true
                }
            }
        }
        stage('Build Docker Image') {
            steps {
                bat 'docker logout || exit 0' // clear old token
                bat 'docker build -t %DOCKER_IMAGE% .'
            }
        }
        stage('Push to DockerHub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    bat 'docker login -u %DOCKER_USER% -p %DOCKER_PASS%'
                    bat 'docker push %DOCKER_IMAGE%'
                }
            }
        }
        stage('Deploy to Kubernetes') {
            steps {
                bat 'kubectl apply -f deployment.yaml'
                bat 'kubectl rollout restart deployment/voting-system-deployment'
            }
        }
    }
    post {
        success { echo 'Voting System deployed successfully!' }
        failure { echo 'Pipeline failed. Check logs.' }
    }
}
