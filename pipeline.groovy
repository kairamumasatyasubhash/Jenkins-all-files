pipeline {
    agent any
    stages {
        stage ('build') {
            steps {
                sh 'apt update -y'
                sh 'apt install git -y'
                sh 'apt install openjdk-21-jdk -y'
                sh 'apt install maven -y'
            }
        }
        stage ('deploying') {
            steps {
                sh 'git init'
                sh 'git clone https://github.com/spring-projects/spring-petclinic.git'
                sh 'cd spring-petclinic'
                sh 'mvn package'
            }
        }
        stage ('testing') {
            steps {
                sh 'git --version'
                sh 'mvn --version'
                sh 'java --version'
            }
        }
    }
}





pipeline {
    agent any

    stages {
        stage('Setup Environment') {
            steps {
                sh '''
                    echo "🔧 Installing latest Java (JDK 25), Maven, and Git..."
                    sudo apt update -y
                    sudo apt install -y git maven wget

                    echo "📦 Installing OpenJDK 25 manually..."
                    wget https://download.java.net/java/GA/jdk25/latest/binaries/openjdk-25_linux-x64_bin.tar.gz -O /tmp/jdk25.tar.gz
                    sudo mkdir -p /usr/lib/jvm
                    sudo tar -xzf /tmp/jdk25.tar.gz -C /usr/lib/jvm
                    export JAVA_HOME=$(find /usr/lib/jvm -type d -name "jdk-25*" | head -1)
                    export PATH=$JAVA_HOME/bin:$PATH

                    java --version
                '''
            }
        }

        stage('Clone and Build Project') {
            steps {
                sh '''
                    echo "📥 Cloning Spring PetClinic repository..."
                    rm -rf spring-petclinic
                    git clone https://github.com/spring-projects/spring-petclinic.git

                    echo "🏗️ Building project with Maven..."
                    cd spring-petclinic
                    mvn clean package
                '''
            }
        }

        stage('Verify Versions') {
            steps {
                sh '''
                    git --version
                    mvn --version
                    java --version
                '''
            }
        }
    }
}
