sh 'echo "Hello from Linux"'


       stage('Build') {
            steps {
                echo "Hello world"
            }
        }


            steps {
                timeout(time: 2, unit: 'MINUTES') {
                    sh 'sleep 180'   
                }
            }




        stage('Approval') {
            steps {
                input "Do you want to continue the deployment?"
                echo "User approved — proceeding with deployment."
            }
        }


            steps {
                checkout([$class: 'GitSCM',
                    branches: [[name: '*/main']],
                    userRemoteConfigs: [[url: 'https://github.com/example/my-repo.git']]
                ])
                echo "Code checkout completed!"
            }


      stage('Check') {
            steps {
                echo 'Checking files...'
                error("File not found!") 
            }
        }