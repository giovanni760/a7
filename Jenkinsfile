pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B -ntp -DskipTests clean package'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B -ntp verify'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/TEST-*.xml',
                            allowEmptyResults: true
                }
            }
        }

        stage('Deliver') {
            steps {
                sh 'mvn -B -ntp compile exec:java'
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar',
                            allowEmptyArchive: true,
                            fingerprint: true
                }
            }
        }
    }
}
