pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                echo "Building the project..."
            }
        }
    }
    post {
        success {
            echo "Build succeeded!"
        }
        failure {
            echo " Build failed!"
        }
        always {
            echo " Build finished (success or fail)"
        }
    }
}
