pipeline {
    agent any
    parameters {
        choice(name: 'ENVIRONMENT', choices: ['DEV', 'QA', 'PROD'], description: 'Select environment to deploy')
    }
    stages {
        stage('Deploy') {
            steps {
                echo "Deploying to ${params.ENVIRONMENT} environment"
            }
        }
    }
}



pipeline {
    agent any
    parameters {
        string(name: 'USERNAME', defaultValue: 'admin', description: 'Enter user name')
        booleanParam(name: 'DEPLOY', defaultValue: true, description: 'Deploy after build?')
    }
    stages {
        stage('Build') {
            steps {
                echo "Building for user: ${params.USERNAME}"
                echo "Deploy option: ${params.DEPLOY}"
            }
        }
    }
}