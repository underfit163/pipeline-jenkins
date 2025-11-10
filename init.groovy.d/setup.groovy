import jenkins.model.*
import hudson.security.*

// 1. Создаем пользователя admin с паролем
def instance = Jenkins.getInstance()
def hudsonRealm = new HudsonPrivateSecurityRealm(false)
hudsonRealm.createAccount("admin", "password")
instance.setSecurityRealm(hudsonRealm)

// 2. Устанавливаем права
def strategy = new FullControlOnceLoggedInAuthorizationStrategy()
strategy.setAllowAnonymousRead(false)
instance.setAuthorizationStrategy(strategy)

// 3. Отключаем проверку CSRF для Pipeline
instance.setCrumbIssuer(null)

instance.save()