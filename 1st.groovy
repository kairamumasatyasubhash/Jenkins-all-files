pipeline {
    agent {
        label 'slave-vm'
    }
    stages {
        stage ('Building application') {
            steps {
                
                sh "sudo apt update -y" 
                sh "sudo apt install openjdk-21-jdk -y"
                sh "sudo apt install git -y"
                sh "sudo apt install maven -y"
                sh "git clone https://github.com/spring-projects/spring-petclinic.git"
                sh "sudo cd spring-petclinic"
                sh "mvn clean package -DskipTests"

            }
        }
    }
}


pipeline {
    agent {
        label 'slave-vm'
    }
    stages {
        stage ('Clean workspace and install dependencies') {
            steps {
                sh "sudo apt update -y" 
                sh "sudo apt install openjdk-21-jdk -y"
                sh "sudo apt install git -y"
                sh "sudo apt install maven -y"
            }
        }
        stage ('Clone and build application') {
            steps {
                script {
                    // Clean up existing directory if it exists
                    sh 'rm -rf spring-petclinic'
                    
                    // Clone the repository
                    sh "git clone https://github.com/spring-projects/spring-petclinic.git"
                    
                    // Change directory and build (using correct cd syntax)
                    dir('spring-petclinic') {
                        sh "mvn clean package -DskipTests"
                    }
                }
            }
        }
    }
    post {
        always {
            // Optional: Clean up workspace after build
            cleanWs()
        }
    }
}