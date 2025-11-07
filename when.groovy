pipeline {
    agent any

    environment {
        DEPLOY_ENV = "production"
    }

    stages {
        stage('Deploy') {
            when {
                environment name: 'DEPLOY_ENV', value: 'production'
            }
            steps {
                echo "Deploying to ${DEPLOY_ENV} environment..."
            }
        }
    }
}

 
 // allOf
pipeline {
    agent any
    environment {
        DEPLOY_ENV = 'production'
    }
    stages {
        stage('Production Deploy') {
            when {
                allOf {
                    branch 'main'
                    environment name: 'DEPLOY_ENV', value: 'production'
                }
            }
            steps {
                echo 'Deploying to production from main branch'
            }
        }
    }
}

// anyOf
pipeline {
    agent any
    stages {
        stage('Deploy') {
            when {
                anyOf {
                    branch 'main'
                    branch 'dev'
                }
            }
            steps {
                echo 'Deploying from main or dev branch'
            }
        }
    }
}