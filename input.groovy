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
                input {
                    message "doing the apprrove"
                    ok 'yes'
                    submittesr 'kairamumasatyasubhash/subhash'  // users
                }
            }

        stage('Deploy') {
            steps {
                echo "Deploying the application"
            }
        }
    }

