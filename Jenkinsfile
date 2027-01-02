pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    options {
        timestamps()
        skipDefaultCheckout(false)
    }

    stages {
        stage('Verify Environment') {
            steps {
                sh '''
                    java -version
                    mvn -version
                '''
            }
        }

        stage('Build and Execute Tests') {
            steps {
                sh 'mvn clean test'
            }
        }
    }

    post {
        always {
            junit(
                testResults: 'target/surefire-reports/TEST-*.xml',
                allowEmptyResults: true
            )

            archiveArtifacts(
                artifacts: 'target/cucumber-reports/**,target/surefire-reports/**',
                allowEmptyArchive: true
            )
        }
    }
}

// Verify Jenkins Poll SCM automation
