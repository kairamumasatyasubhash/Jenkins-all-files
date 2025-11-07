pipeline {
    agent any
     stages {
        stage('Example') {
            steps {
                script {
                    def name = "subhash" 
                    println("my name is ${name}")
                }
            }
        }
    }
}


pipeline {
    agent any
    stages {
        stage('Retry Example') {
            steps {
                script {
                    retry(3) { 
                        echo "Trying to run the command..."
                        sh 'exit 1'  
                    }
                }
            }
        }
    }
}
