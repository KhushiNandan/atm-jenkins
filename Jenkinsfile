
pipeline {

    agent any

    tools {
        jdk 'JDK 25'
        maven 'maven3'
    }

    stages {

        stage('SCM Synchronization') {
            steps {
                echo 'Fetching ATM project from GitHub'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Validating Maven project'
                bat 'mvn validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo 'Running ATM JUnit tests'
                bat 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis'
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }

    }

    post {
        success {
            echo 'ATM Banking System build completed successfully!'
        }

        failure {
            echo 'ATM Banking System build failed!'
        }
    }

}
