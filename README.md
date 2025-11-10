# Pipeline jenkins

#### 1) Запуск Jenkins в Docker

##### папка для данных Jenkins (персистентность)

mkdir -p ~/demo/jenkins

##### старт Jenkins на 8083

docker run -d --name jenkins \
-p 8083:8080 \
-v ~/demo/jenkins:/var/jenkins_home \
jenkins/jenkins:lts

#### 2) Пароль для “Unlock Jenkins”

##### смотреть логи (пароль будет в логах)
docker logs -f jenkins

##### или напрямую файл с паролем
docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword

#### 3) Открыть веб-интерфейс
http://localhost:8083

(Вставить пароль → Install suggested plugins → создать админа.)

#### 4) Создать Pipeline и вставить скрипт

Путь в UI: New Item → Pipeline → OK → Pipeline (в меню слева) → Definition: Pipeline script → Script.

##### Вставить:
```
pipeline {

agent any

stages {

    stage('Hello')  { steps { echo 'Привет! Jenkins запущен ' } }

    stage('Build')  { steps { echo 'Сборка...'; sh 'sleep 2' } }

    stage('Test')   { steps { echo 'Тесты...';  sh 'sleep 2'; echo 'OK ' } }

    stage('Deploy') { steps { echo 'Деплой...'; sh 'sleep 2'; echo 'Готово ' } }

}

}
```

Save → Build Now.

Логи: открыть билд → Console Output.

Стадии: Stage View.

#### 5) Полезные команды

docker ps                      # контейнеры

docker logs -f jenkins         # логи Jenkins

docker restart jenkins         # перезапуск

docker stop jenkins            # стоп

docker rm -f jenkins           # удалить контейнер

