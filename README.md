## **Desarrollando microservicios complejos con integración de BD**

## Para esta actividad se solicitan los siguientes servicios:

*c. Crea un microservicio que gestione el seguimiento de envíos de productos para*
*mascotas. Implementa operaciones para registrar nuevos envíos, actualizar su estado y*
*consultar la ubicación actual. Añade validaciones para los datos de los envíos.*

*d. Desarrolla un microservicio que facilite la reserva de citas médicas.*
*Incluye funcionalidades para programar nuevas citas, cancelarlas y consultar la disponibilidad de horarios.*
*Implementa validaciones para garantizar la integridad de los datos.*

## Características Generales
> Base de Datos: Oracle Cloud (ATP).

> Persistencia: Spring Data JPA con Hibernate.

> Seguridad: Configuración de CORS y CSRF deshabilitado para pruebas en Postman.

> Inicialización Automática: Ambos servicios están configurados para crear el esquema y poblar datos de prueba automáticamente al iniciar (data.sql).

## **1. Microservicio: Centro Médico**

## Endpoints Principales:
```
POST /api/appointments: Agendar nueva cita. (Lógica: crea paciente si el RUT no existe).

PUT /api/appointments/cancel/{id}: Cancelar cita existente.

GET /api/appointments/availability: Consultar horas disponibles. (Parámetros: doctorId, date).

GET /api/appointments/patient/{rut}: Visualizar historial completo de un paciente.
```

## **2. Microservicio: Envios tienda de mascotas**
Sistema de seguimiento de pedidos y estados logísticos para tienda de mascotas.

## Endpoints Principales:
```
GET /api/petshop: Listar todos los envíos con su último estado conocido.

GET /api/petshop/{id}: Detalle completo de un envío y su historial de movimientos.

POST /api/petshop/create: Registrar nuevo envío. (Estado inicial automático: PENDING).

PUT /api/petshop/update/{id}: Actualizar estado y ubicación. (Estados permitidos: PENDING, IN_TRANSIT, DELIVERED, CANCELLED).
```
--------------------------------------------------------------------------------------------------------------------

## Configuración y Ejecución
Requisitos Previos:
> Java 17 o superior.
> Maven instalado.
> Oracle Wallet: Asegúrate de que la ruta en el archivo application.properties apunte correctamente a tu Wallet local (ej. C:/Wallet_FullStack).

Datos de Prueba:
> No es necesario insertar datos manualmente. Gracias a la propiedad spring.jpa.defer-datasource-initialization=true, al levantar cada servicio:

> Hibernate creará las tablas necesarias.

> El archivo data.sql insertará automáticamente 5 registros iniciales (Pacientes, Médicos y Envíos) para que los endpoints de consulta funcionen de inmediato.

## Manejo de Errores:
> Ambos servicios cuentan con un GlobalExceptionHandler que devuelve respuestas JSON limpias ante errores de validación o lógica de negocio (ej. choque de horarios o códigos duplicados).

## Tecnologías Utilizadas
> Spring Boot 3.x
> Spring Security (CORS/CSRF Config)
> Jakarta Validation (Anotaciones de integridad)
> Lombok / Slf4j (Logging)
