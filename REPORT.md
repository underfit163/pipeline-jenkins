# pipeline result

```
Started by user admin

[Pipeline] Start of Pipeline
[Pipeline] node
Running on Jenkins
in /var/jenkins_home/workspace/first-pipeline
[Pipeline] {
[Pipeline] stage
[Pipeline] { (Hello)
[Pipeline] echo
Привет! Jenkins запущен
[Pipeline] }
[Pipeline] // stage
[Pipeline] stage
[Pipeline] { (Build)
[Pipeline] echo
Сборка...
[Pipeline] sh
+ sleep 2
  [Pipeline] }
  [Pipeline] // stage
  [Pipeline] stage
  [Pipeline] { (Test)
  [Pipeline] echo
  Тесты...
  [Pipeline] sh
+ sleep 2
  [Pipeline] echo
  OK
  [Pipeline] }
  [Pipeline] // stage
  [Pipeline] stage
  [Pipeline] { (Deploy)
  [Pipeline] echo
  Деплой...
  [Pipeline] sh
+ sleep 2

[Pipeline] echo
Готово
[Pipeline] }
[Pipeline] // stage
[Pipeline] }

[Pipeline] // node
[Pipeline] End of Pipeline
Finished: SUCCESS
```
![img.png](img.png)

![img_1.png](img_1.png)