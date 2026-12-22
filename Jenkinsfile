
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Purchase Service'
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t abinabrahammathew/purchase-service:latest .'
            }
        }

        stage('Docker Push') {
            steps {
                echo 'Docker push will be configured with Jenkins credentials'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Kubernetes deployment will be configured'
            }
        }
    }
}
