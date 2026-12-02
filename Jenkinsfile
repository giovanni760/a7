node {
    try {
        stage('Build') {
            checkout scm
            sh 'mvn -B -ntp -DskipTests clean package'
        }

        stage('Test') {
            try {
                sh 'mvn -B -ntp verify'
            } finally {
                junit testResults: 'target/surefire-reports/TEST-*.xml',
                        allowEmptyResults: true
            }
        }

        stage('Deliver') {
            sh 'mvn -B -ntp compile exec:java -Dexec.mainClass=psp.programa7.Main -Dexec.args="datos/prueba1.txt datos/prueba2.txt datos/prueba3.txt datos/prueba4.txt"'
        }
    } finally {
        archiveArtifacts artifacts: 'target/site/jacoco/**, target/*.jar',
                allowEmptyArchive: true,
                fingerprint: true
    }
}
