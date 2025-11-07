pipeline {
    agent any
    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9'
    }
    stages {
        stage('Build') {
            steps {
                sh '''
                    echo "Using configured tools..."
                    java -version
                    mvn -version
                '''
            }
        }
    }
}
