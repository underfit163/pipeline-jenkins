pipeline {
    agent any

    stages {
        stage('Hello')  {
            steps {
                echo 'Привет! Jenkins запущен'
            }
        }
        stage('Build')  {
            steps {
                echo 'Сборка...'
                sh 'sleep 2'
            }
        }
        stage('Test')   {
            steps {
                echo 'Тесты...'
                sh 'sleep 2'
                echo 'OK'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Деплой...'
                sh 'sleep 2'
                echo 'Готово'
            }
        }
    }
}