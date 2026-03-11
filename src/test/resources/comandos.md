# EJECUTAR USANDO COMANDOS GRADLE
___
```
gradlew clean test --tests "com.isa.api.runners.ParallelRunner"

gradlew clean test --tests "com.isa.api.runners.ParallelRunner" -Dkarate.env=qa

-Dkarate.env=qa --> en eta linia le especifico el entorno (dev, qa, preproduction, prod)

