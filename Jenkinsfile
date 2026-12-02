pipeline {
    agent any

    parameters {
        choice(name: 'PRUEBA',
               choices: ['todas', 'prueba1', 'prueba2', 'prueba3', 'prueba4'],
               description: 'Prueba a ejecutar en la etapa Deliver')
    }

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
                script {
                    def archivos = params.PRUEBA == 'todas'
                            ? 'datos/prueba1.txt datos/prueba2.txt datos/prueba3.txt datos/prueba4.txt'
                            : "datos/${params.PRUEBA}.txt"
                    sh "mvn -B -ntp compile exec:java -Dexec.mainClass=psp.programa7.Main -Dexec.args=\"${archivos}\""
                }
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
