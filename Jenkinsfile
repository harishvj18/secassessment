pipeline {
    agent any

    tools {
        maven 'Maven'   // Manage Jenkins > Tools > Maven installations (Name: Maven)
        jdk   'JDK'     // Manage Jenkins > Tools > JDK installations   (Name: JDK, Java 17)
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                mvnCmd 'clean compile'
            }
        }

        stage('Testing') {
            steps {
                mvnCmd 'test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                // 'SonarQube-Local' = server name in Manage Jenkins > System > SonarQube servers
                withSonarQubeEnv('SonarQube-Local') {
                    mvnCmd 'verify sonar:sonar'
                }
            }
        }
    }

    post {
        success { echo 'Pipeline succeeded - open SonarQube dashboard to view the report.' }
        failure { echo 'Pipeline failed - check the Console Output of this build.' }
    }
}

// Runs Maven on both Windows (bat) and Linux/Docker (sh) Jenkins agents.
def mvnCmd(String goals) {
    if (isUnix()) {
        sh "mvn -B ${goals}"
    } else {
        bat "mvn -B ${goals}"
    }
}
