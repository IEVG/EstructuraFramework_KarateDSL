# DOCUMENTANDO LA ESTRUCTURA DEL PROYECTO
___

## Descripción General

    Este framework está diseñado para automatizar pruebas de APIs REST usando Karate DSL. 
    Entre sus características principales se incluyen:
    
    1.- Gestión de entornos mediante archivos de configuración dinámicos.
    2.- Modularidad con features separados por recursos.
    3.- Reuso de headers y autenticación.
    4.- Retry automático para escenarios que pueden fallar por problemas transitorios.
    5.- Ejecución paralela con un runner personalizado.
    6.- Uso de mocks para simular servicios externos cuando no están disponibles o para pruebas controladas.
    7.- Validación de esquemas JSON para Contract Testing, asegurando que las APIs cumplan con los contratos definidos.
    8.- Logging centralizado con logback-test.xml para depuración y trazabilidad de pruebas.
    9.- Reportes automáticos en HTML.
    10.- Integración con Gradle para construcción y ejecución.

    Este enfoque asegura que las pruebas sean confiables, mantenibles y fáciles de 
    ejecutar en distintos entornos, desde QA hasta producción.

## FLUJO DE EJECUCIÓN DEL PROYECTO

### 1.- DIAGRAMA (FLUJO COMPLETO DEL FRAMEWORK)

    ![flujo de ejecucion](img.png)

    1. Gradle / CI/CD ejecuta el runner (./gradlew test).
    2. SetupAll levanta todos los MockServers (/payment en 8081 y /inventory en 8082).
    3. Token manager genera token reutilizable y headers centralizados se aplican a todas las requests.
    4. Features ejecutan requests hacia microservicios reales (/users y /photos) y servicios simulados (/payment y /inventory).
    5. Retry automático se aplica si el response es >= 500 o hay timeout.
    6. Contract testing valida que las responses cumplan con los schemas definidos (user-schema.json y photo-schema.json).
    7. Reportes HTML + Cucumber se generan automáticamente.
    8. TearDownAll cierra todos los MockServers, liberando puertos y manteniendo tests reproducibles.

### 2.- Documentación Técnica Completa del Framework Karate Avanzado
    
    1.-Configuración y Entornos
    Archivo
    Ubicación
    Propósito
    karate-config.js
    src/test/java/com/company/api/config/
    Configuración principal de Karate. Detecta el entorno 'qa' y asigna URLs base para /users y /photos.
    local.js
    src/test/java/com/company/api/config/environments/
    Configuración específica para entorno local: baseUrl, usuario y contraseña.
    qa.js
    src/test/java/com/company/api/config/environments/
    Configuración específica para entorno QA: baseUrl, usuario y contraseña.

### 3.- Autenticación

    (archivo) -> token-manager.feature
    (ubicacion) -> auth/
    (proposito) -> Genera y centraliza el token de autenticación reutilizable para todas las requests. Usa callonce para evitar regenerar el token en cada test.
    
### 4.- Headers Centralizado

    headers.feature
    common/
    Configura los headers globales para todas las requests: Authorization con token, Content-Type. Facilita mantenimiento y consistencia.

### 5.- Helpers

    * retry-utils.js
        helpers/
        Función para retry automático de requests fallidas (status >= 500 o timeout). Recibe una función que hace la request y el número máximo de reintentos.
    
    * data-generator.js
        helpers/
        Genera payloads dinámicos para pruebas (ej. usuarios aleatorios) para soportar tests data-driven y evitar duplicación de datos.

### 6.- Schemas (Contract Testing)

    * user-schema.json
        schemas/
        Define la estructura esperada para respuestas de /users (id, name, username, email). Facilita validar contract tests automáticamente.
    
    * photo-schema.json
        schemas/
        Define la estructura esperada para respuestas de /photos (albumId, id, title, url, thumbnailUrl).

### 7.- Features (Tests de API)
    Users

    * create-user.feature
        features/users/
        Test de creación de usuario. Valida contract test y usa data-generator.js para payload dinámico.
    * get-user.feature
        features/users/
        Test data-driven para obtener usuarios existentes y no existentes (id=1 y id=999).
    
    Photos

    * get-photos.feature
        features/photos/
        Test de obtención de todas las fotos, valida los primeros 10 contra photo-schema.json.
    * get-photo-by-id.feature
        features/photos/
        Test data-driven para obtener foto por ID, incluyendo casos de foto no existente (id=99999).

### 8.- Mock Services

    * fake-payment.feature
        mocks/
        Simula el servicio de pagos. Responde con status aprobado y transactionId. Se levanta en puerto 8081 usando MockServer.
    * fake-inventory.feature
        mocks/
        Simula el servicio de inventario. Responde con disponibilidad y cantidad. Se levanta en puerto 8082 usando MockServer.

### 9.- Runner

    RegressionRunner.java
    runners/
    Clase runner JUnit 5. Levanta todos los MockServers en setupAll antes de ejecutar tests, ejecuta tests en paralelo, y cierra los mocks en tearDownAll. Gestiona la suite completa de forma aislada y reproducible.

### 10.- Config
    karate-config.js
    /config.environment
    sirve para configurar el los entornos

## Ventajas de esta Arquitectura
    • Reproducible & Isolated: mocks levantados y detenidos centralizadamente.
    • Scalable: soporta múltiples microservicios simulados y tests paralelos.
    • Robust: retry automático ante fallos temporales.
    • Maintainable: headers y token manager centralizados, schemas y helpers reutilizables.
    • Data-Driven: payloads dinámicos y tests parametrizados.
    • Observable: reportes detallados y contract testing asegura consistencia.

## Archivos de configuración y entornos
    a) karate-config.js
        • Es el primer archivo que Karate carga al ejecutar cualquier test.
        • Detecta el entorno en el que estamos (QA, preprod).
        • Define URLs base, para que los tests no tengan URLs “hardcodeadas”.
        • Ejemplo: si karate.env = 'qa', usa https://jsonplaceholder.typicode.com como base.
    
    Es como decirle: “Oye Karate, hoy voy a probar en mi máquina local, así que usa estas URLs y credenciales”.

    b) config/environments/*.js
        • Cada archivo define variables específicas por entorno.
        • Ejemplo qa.js:
            baseUrl: 'https://jsonplaceholder.typicode.com',
            user: 'local_user',
            password: 'local_pass'
        • Así, cuando quieras ejecutar en QA, no necesitas cambiar los tests: solo cambias karate.env=qa.
        • Para el ejemplo no use user ni passswor

### Token Manager (auth/token-manager.feature)
    • Genera un token de autenticación para usar en todas las requests.
    • Usamos callonce para que no regenere el token en cada test, ahorrando tiempo y simulando un login centralizado.
    Es como un pase VIP: todos los tests lo usan para entrar al API.

### Headers (common/headers.feature)
    • Define los headers que se usan en todas las requests:
    • Authorization: Bearer <token>
    • Content-Type: application/json
    • Esto evita duplicar headers en cada test y asegura consistencia.

### Helpers
    a) Retry Utils (helpers/retry-utils.js)
        • Permite reintentar requests fallidas hasta X veces.
        • Ejemplo de uso: si el servidor devuelve un 500 o hay timeout, intenta de nuevo hasta 3 veces.
        Es como un niño que vuelve a intentar abrir la puerta si la primera vez estaba cerrada.
    b) Data Generator (helpers/data-generator.js)
        • Genera datos aleatorios para tests, por ejemplo usuarios o fotos.
        • Evita hardcodear datos y permite tests data-driven.

### Schemas (Contract Testing)
    • Cada API tiene un schema JSON que define cómo debería verse la respuesta.
    • Ejemplo user-schema.json:
    {
    "id": "#number",
    "name": "#string",
    "username": "#string",
    "email": "#string"
    }
    • Karate compara automáticamente la respuesta real contra este schema.
    • Si no coincide, el test falla.
    Es como un molde: la respuesta debe caber en el molde correcto.

### Features (Tests de API)
    a) Users
    • create-user.feature: prueba la creación de usuarios y valida contract test.
    • get-user.feature: prueba la obtención de usuarios existentes y no existentes, usando data-driven tests.
    b) Photos
    • get-photos.feature: obtiene fotos y valida que los primeros 10 cumplan el schema.
    • get-photo-by-id.feature: obtiene una foto específica por ID y valida status.
    Cada feature es como una “aventura”: verifica que la API haga exactamente lo que esperamos.

### Mocks (Microservicios simulados)
    • fake-payment.feature → simula pagos (puerto 8081).
    • fake-inventory.feature → simula inventario (puerto 8082).
    Es como jugar a los microservicios sin tener los servidores reales encendidos.

### Runner (RegressionRunner.java)
    El runner es el director de orquesta que controla todo:
    a) SetupAll
        paymentMock = MockServer.feature("classpath:mocks/fake-payment.feature").http(8081);
        inventoryMock = MockServer.feature("classpath:mocks/fake-inventory.feature").http(8082);
        • Levanta todos los mocks antes de empezar los tests.
        • Evita conflictos de puerto y asegura tests aislados.
    b) Ejecución de tests
        Karate.run("classpath:com/company/api/features").tags("~@ignore").parallel(8); 
        
        • .tags() permite filtrar qué tests ejecutar.
        • Por ejemplo: @smoke solo pruebas críticas.
        • ~@ignore ignora tests marcados como “ignorados”.
        • .parallel(8) ejecuta tests en paralelo, acelerando el suite completo.
    c) TearDownAll
        if (paymentMock != null) paymentMock.stop();
        if (inventoryMock != null) inventoryMock.stop();
        • Cierra todos los mocks al final.
        • Libera puertos y evita que los mocks queden corriendo después de los tests.

### Variables de sistema y ejecución con Gradle
    Cuando ejecutas tests con Gradle, puedes pasar variables de sistema para controlar tests o entornos:
    ./gradlew test -Dkarate.env=qa -DbaseUrl=https://jsonplaceholder.typicode.com -Duser=myuser
    • karate.env → define qué configuración usar (local, qa)
    • baseUrl → sobrescribe baseUrl si es necesario
    • user → usuario para autenticación o pruebas especiales
    Karate automáticamente toma estas variables y las pone disponibles en tus features.

### Flujo completo resumido
    1. Gradle ejecuta el runner.
    2. Runner levanta todos los MockServers (Payment + Inventory).
    3. Token manager genera token.
    4. Headers se configuran con token y content-type.
    5. Features ejecutan requests a APIs reales (/users, /photos) y mocks (/payment, /inventory).
    6. Retry automático reintenta requests fallidas.
    7. Contract testing valida responses contra schemas.
    8. Reportes HTML/Cucumber se generan automáticamente.
    9. TearDownAll detiene todos los MockServers.

### Por qué esta arquitectura es profesional
    * Aislada: mocks levantados/detenidos centralmente.
    * Reutilizable: token manager, headers y helpers centralizados.
    * Robusta: retry automático y contract testing.
    * Escalable: soporta múltiples microservicios y tests paralelos.
    * Mantenible: fácil agregar nuevas APIs o mocks.
    * Visible: reportes claros y contract testing asegura consistencia.

