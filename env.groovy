pipeline {
    agent any

    environment {
        APP_NAME = "subhashapp"
        VERSION = "s1.0"
        git-name = "credentials(lokesh-git)"
    }

    stages {
        stage('Build') {
            steps {
                echo "Building ${APP_NAME} version ${VERSION}"
                echo "deploying the cred values: ${git-name}"
            }
        }
    }
}
