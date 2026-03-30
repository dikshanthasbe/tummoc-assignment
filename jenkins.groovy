pipeline {
    agent any

    environment {
        DOCKER_IMAGE = "my-web-app"
        REGISTRY_USER = "dockerhub_username" 
    }

    stages {
        stage('Lint') {
            steps {
                echo 'Running Flake8 linting...'
                sh 'pip install flake8 && flake8 . --exclude=venv'
            }
        }

        stage('Test') {
            steps {
                echo 'Running Pytest...'
                sh 'pip install pytest && pytest tests/'
            }
        }

        stage('Build Image') {
            steps {
                script {
                    dockerImage = docker.build("${DOCKER_IMAGE}:${env.BUILD_ID}")
                }
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying to Production Server...'
                // In a real scenario, use SSH Agent to run docker-compose on the EC2 instance
                sh "docker stop web-app || true && docker rm web-app || true"
                sh "docker run -d --name web-app -p 80:5000 ${DOCKER_IMAGE}:${env.BUILD_ID}"
            }
        }
    }
    
    post {
        always {
            cleanWs()
        }
    }
}