import com.subhash.builds.Calculator
def call(Map pipelineParams){
   Calculator cal = new Calculator(this)
pipeline {
    agent any
    environment {
        APP_NAME = "${pipelineParams.appName}"
    }
}
    stages {
        stage('Build') {
            steps {
                script {
                    echo "Building application: ${APP_NAME}"
                    def result = cal.add(5, 3)
                }
            }
        }
        stage('Test') {
            steps {
                echo "Testing application: ${APP_NAME}"
            }
        }
        stage('Deploy') {
            steps {
                echo "Deploying application"
            }
        }
    }

}









pipeline {
    agent any
    environment {
        APP_NAME = "${pipelineParams.appName}"
    }
    stages {
        stage('Build') {
            steps {
                    echo "Building application: ${APP_NAME}"
            }
        }
        stage('Test') {
            steps {
                echo "Testing application: ${APP_NAME}"
            }
        }
        stage('Deploy') {
            steps {
                echo "Deploying application"
            }
        }
    }
}  


