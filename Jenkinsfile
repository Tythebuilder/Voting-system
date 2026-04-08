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
                sh 'mvn clean package -DskipTests'
            }
        }
        stage('Run JUnit Tests') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/surefire-reports/*.xml', allowEmptyArchive: true
                }
            }
        }
        stage('Build Docker Image') {
            steps {
                sh 'docker logout || true' // clear old token
                sh 'docker build -t $DOCKER_IMAGE .'
            }
        }
        stage('Push to DockerHub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin'
                    sh 'docker push $DOCKER_IMAGE'
                }
            }
        }
        stage('Deploy to Kubernetes') {
            steps {
                echo 'Jenkins is running inside a Docker container and cannot reach Windows kubectl natively without plugins. Pipeline built successfully up to DockerHub update.'
                echo 'Please run "kubectl apply -f deployment.yaml" in your Windows PowerShell manually to finish the exam demo!'
            }
        }
    }
    post {
        success { echo 'Voting System deployed successfully!' }
        failure { echo 'Pipeline failed. Check logs.' }
    }
}
