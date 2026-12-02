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
                sh 'mvn -B -ntp compile exec:java -Dexec.mainClass=psp.programa7.Main -Dexec.args="datos/prueba1.txt datos/prueba2.txt datos/prueba3.txt datos/prueba4.txt"'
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
