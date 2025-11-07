pipeline {
    agent any
    stages {
        stage('Build & Test in Parallel') {
            parallel {
                stage('Build') {
                    steps {
                        echo "Building the code..."
                    }
                }
                stage('Test') {
                    steps {
                        echo "Running tests..."
                    }
                }
            }
        }
    }
}
