# Arrendamientos Don Juan — GA7-220501096-AA3-EV01

## Descripción
Proyecto académico de un módulo web para gestionar información básica de inmuebles, usuarios y contratos de arrendamiento. Se utiliza Java 17, Spring Boot y una interfaz HTML/CSS/JavaScript.

## Requisitos
- Java JDK 17 o superior.
- Maven 3.6 o superior (o usar Maven Wrapper si se agrega posteriormente).
- Conexión a internet la primera vez para descargar dependencias.

## Cómo ejecutar
1. Descomprime la carpeta.
2. Abre una terminal dentro de la carpeta del proyecto.
3. Ejecuta `mvn spring-boot:run`.
4. Abre `http://localhost:8080`.
5. Presiona **Consultar inmuebles**.

## Endpoints de prueba
- `GET http://localhost:8080/api/inmuebles`
- `GET http://localhost:8080/api/usuarios`
- `GET http://localhost:8080/api/contratos`
- `POST http://localhost:8080/api/inmuebles`

Ejemplo JSON para crear inmueble:
```json
{
  "direccion": "Calle 20 # 10-15",
  "tipo": "Apartamento",
  "canonMensual": 850000,
  "disponible": true
}
```

## Estructura
- `model`: clases que representan los datos.
- `service`: lógica de negocio y manejo temporal de datos.
- `controller`: endpoints REST.
- `resources/static`: interfaz web.
- `src/test`: pruebas unitarias.

## Nota importante
Esta versión guarda los datos en memoria; por ello, los registros creados se pierden al reiniciar la aplicación. Es una base funcional para la evidencia académica, no un sistema de producción. No incluye autenticación ni base de datos persistente.
