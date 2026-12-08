
pipeline {

    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {

        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn -B clean package'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t user-service:1.0 .'
            }
        }

        stage('Docker Compose Deploy') {
            steps {
                bat 'docker compose up -d --force-recreate'
            }
        }

        stage('Verify Containers') {
            steps {
                bat 'docker compose ps'
            }
        }
    }

    post {
        success {
            echo 'Build and deployment completed successfully!'
        }

        failure {
            echo 'Build or deployment failed. Check console output.'
        }
    }
}