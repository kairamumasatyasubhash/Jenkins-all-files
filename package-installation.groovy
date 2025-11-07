pipeline {
    agent any

    stages {

        stage('Setup Environment') {
            steps {
                sh '''
                    echo "Updating packages and installing Git, Maven, and Java 25..."
                    sudo apt update -y
                    sudo apt install -y git maven openjdk-25-jdk || true

                    echo " Tool versions:"
                    git --version
                    mvn --version
                    java --version
                '''
            }
        }

        stage('Clone Repository') {
            steps {
                sh '''
                    echo " Cloning Spring PetClinic repository..."
                    rm -rf spring-petclinic
                    git clone https://github.com/spring-projects/spring-petclinic.git
                    cd spring-petclinic
                    echo "Repository cloned successfully."
                '''
            }
        }

        stage('Build Project') {
            steps {
                dir('spring-petclinic') {
                    sh '''
                        echo " Building the project with Maven (Java 25)..."
                        mvn clean package -DskipTests
                        echo " Build completed successfully!"
                    '''
                }
            }
            post {
                success {
                    archiveArtifacts artifacts: 'spring-petclinic/target/*.jar', fingerprint: true
                }
            }
        }

        stage('Verify Build') {
            steps {
                sh '''
                    echo " Checking build output..."
                    ls -lh spring-petclinic/target || true
                '''
            }
        }
    }

    post {
        success {
            echo "Pipeline completed successfully!"
        }
        failure {
            echo " Pipeline failed. Check logs above for details."
        }
    }
}
