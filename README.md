📌 Proyecto: Sistema de Consulta SRI & ANT con Cache Redis
Fullstack App — Spring Boot + React + Redis Cloud

📖 Descripción del Proyecto
Este proyecto permite consultar información simulada del SRI (RUC) y la ANT (vehículos y licencias), utilizando:

✅ Backend con Spring Boot

✅ Frontend con React

✅ Redis Cloud para manejo de caché

La aplicación valida RUC, placas y cédulas, y guarda las consultas en cache temporal para mejorar el rendimiento.

🛠️ Tecnologías Utilizadas
Backend
Tecnología	Versión
Java	17
Spring Boot	3.x
Redis Cloud	Remote + Spring Data Redis
Maven	4.x
Frontend
Tecnología	Descripción
React	SPA para consultas
Axios	Peticiones HTTP
Bootstrap	UI moderna
📂 Estructura del Proyecto
📁 proyecto/
 ├── 📁 backend (Spring Boot)
 │     ├── controller/
 │     ├── model/
 │     ├── service/
 │     ├── cache/
 │     └── application.properties
 │
 └── 📁 frontend (React)
       ├── src/
       │   ├── App.js
       │   ├── App.css
       │   └── components/
⚙️ Configuración del Backend
En application.properties configurar Redis Cloud:

spring.redis.host=redis-xxxxx.cxx.cloud.redislabs.com
spring.redis.port=12345
spring.redis.password=TU_PASSWORD_AQUI
spring.redis.timeout=6000
▶️ Ejecutar Backend
mvn clean install
mvn spring-boot:run
El backend estará disponible en:

👉 http://localhost:8080

💻 Frontend
Instalar dependencias
npm install
Ejecutar React
npm start
El frontend correrá en:

👉 http://localhost:3000

🔄 Flujo de la Aplicación
Acción	Ruta del Backend	Cache
Consultar RUC	/api/sri/verificar/{ruc}	Sí
Consultar Vehículo	/api/vehiculo/{placa}	Sí
Consultar Licencia	/api/licencia/{cedula}/{placa}	Sí
🧪 Datos de Prueba
Tipo	Valor
RUC válido	1790016305001
Placa válida	ABC1234
Cédula válida	1720000000
