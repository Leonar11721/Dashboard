# Dashboard de Desempeño

## 1. Descripción del proyecto

Dashboard es una aplicación web desarrollada en Java que permite administrar y consultar información relacionada con el desempeño de colaboradores. Su objetivo es centralizar indicadores, facilitar la interpretación de resultados y ofrecer herramientas para visualizar métricas, comparar resultados y consultar rankings.

El sistema contempla diferentes roles de usuario, como administrador, supervisor y colaborador, con funcionalidades de acuerdo con sus permisos.

## 2. Problemática identificada

La problemática que da origen al proyecto es la falta de una herramienta estandarizada que permita consultar y organizar los indicadores de desempeño de los colaboradores desde una plataforma centralizada.

Cuando la información se administra mediante archivos independientes, su consulta y comparación puede resultar menos práctica, además de dificultar el seguimiento de resultados y el análisis del desempeño.

## 3. Objetivo del proyecto

Desarrollar una aplicación web que permita administrar y consultar información de desempeño mediante una plataforma centralizada, facilitando la visualización de indicadores, resultados y clasificaciones de colaboradores.

## 4. Solución propuesta

Se desarrolló una aplicación web que integra funcionalidades para:

- Administrar usuarios y colaboradores.
- Consultar indicadores de desempeño.
- Visualizar resultados y rankings.
- Clasificar resultados mediante un sistema de buckets.
- Importar información desde archivos Excel.
- Consultar registros e historiales de importación.
- Gestionar el acceso mediante roles y permisos.

## 5. Arquitectura del sistema

La aplicación utiliza una arquitectura organizada por capas y paquetes para separar las responsabilidades del sistema.

| Componente | Responsabilidad |
|---|---|
| Model | Representación de las entidades del sistema. |
| DAO | Acceso y operaciones con la base de datos. |
| Controller | Recepción y procesamiento de solicitudes mediante Servlets. |
| Service | Ejecución de la lógica de negocio. |
| Filter | Autenticación y autorización de solicitudes. |
| JSP | Presentación de información e interacción con el usuario. |
| MySQL | Almacenamiento y consulta de información. |

## 6. Tecnologías utilizadas

| Tecnología | Versión o configuración |
|---|---|
| Java | Compatibilidad de compilación Java 8 |
| Java EE | 7.0 |
| Apache Maven | Gestión y construcción del proyecto |
| GlassFish Server | 4.1.2 |
| MySQL | Base de datos |
| MySQL Connector/J | 8.0.33 |
| Apache NetBeans | 31 |
| Git | Control de versiones |
| GitHub | Administración del repositorio |
| Drone CI | Integración continua |

### 6.1 Dependencias principales

| Dependencia | Versión | Función |
|---|---|---|
| Java EE Web API | 7.0 | Funcionalidades web empresariales |
| MySQL Connector/J | 8.0.33 | Conexión con MySQL |
| jBCrypt | 0.4 | Protección de contraseñas |
| Apache POI | 5.2.5 | Lectura de archivos Excel XLSX |
| JUnit | 4.13.2 | Pruebas unitarias |

## 7. Requerimientos del sistema

El proyecto cuenta con requerimientos funcionales y no funcionales que describen las funcionalidades, restricciones y características esperadas del sistema.

Para consultar el detalle de los requerimientos, sus prioridades, dependencias, interfaces externas, atributos de calidad y consideraciones de seguridad, revisar el siguiente documento:

[Ver requerimientos del sistema](docs/REQUERIMIENTOS.md)

## 8. Instalación

### 8.1 Requisitos previos

Antes de instalar el proyecto se requiere:

- JDK compatible con la configuración de compilación.
- Apache Maven.
- MySQL Server.
- GlassFish Server 4.1.2.
- Git.
- NetBeans IDE o un entorno compatible con proyectos Maven.

### 8.2 Clonar el repositorio

Ejecutar el siguiente comando desde una terminal:

```bash
git clone https://github.com/Leonar11721/Dashboard.git
```

Ingresar al directorio del proyecto:

```bash
cd Dashboard
```

### 8.3 Compilar el proyecto

Ejecutar:

```bash
mvn clean package
```

Maven descargará las dependencias necesarias y generará el archivo WAR si la compilación termina correctamente.

### 8.4 Ejecutar pruebas

Para ejecutar las pruebas unitarias:

```bash
mvn test
```

## 9. Configuración

### 9.1 Base de datos

El proyecto utiliza MySQL y una base de datos denominada `dashboard_desempeno`.

Antes de ejecutar la aplicación se debe contar con una instancia de MySQL disponible y con la estructura de base de datos correspondiente.

### 9.2 Conexión a la base de datos

La conexión se configura localmente mediante la clase `Conexion.java`.

Se deben establecer los siguientes parámetros:

- Servidor y puerto de MySQL.
- Nombre de la base de datos.
- Usuario de conexión.
- Contraseña correspondiente.

**Importante:** las credenciales locales no deben publicarse en GitHub. Se debe utilizar el archivo `Conexion.java.example` como referencia para configurar el entorno, sin incluir contraseñas reales en el repositorio.

### 9.3 Servidor de aplicaciones

La aplicación está desarrollada para ejecutarse en GlassFish 4.1.2.

Se debe configurar el servidor en el entorno de desarrollo y desplegar el archivo WAR generado por Maven.

## 10. Uso del sistema

El sistema contempla diferentes tipos de usuario:

### 10.1 Administrador

Permite gestionar usuarios, colaboradores y funciones administrativas del sistema.

### 10.2 Supervisor

Permite consultar información de desempeño y acceder a las funcionalidades de seguimiento correspondientes a su rol.

### 10.3 Colaborador

Permite consultar información relacionada con sus resultados y métricas de desempeño, de acuerdo con los permisos establecidos.

### 10.4 Funcionalidades principales

- Inicio y cierre de sesión.
- Administración de usuarios y colaboradores.
- Consulta de indicadores de desempeño.
- Visualización de rankings y buckets.
- Importación de resultados mediante archivos Excel.
- Consulta del historial de importaciones.

## 11. Control de versiones e integración continua

El proyecto utiliza Git y GitHub para administrar el código fuente y mantener un flujo de trabajo organizado mediante ramas.

Se consideran las siguientes ramas:

- `master`: versión principal del proyecto.
- `develop`: rama de integración.
- `feature/*`: ramas destinadas al desarrollo de funcionalidades o modificaciones.

También se utiliza Drone CI para ejecutar procesos automatizados de compilación y pruebas mediante la configuración del archivo `.drone.yml`.

## 12. Documentación complementaria

La documentación adicional del proyecto se encuentra organizada en la carpeta `docs/`.

| Documento | Descripción |
|---|---|
| `REQUERIMIENTOS.md` | Requerimientos funcionales, no funcionales y criterios de calidad. |
| `administracion-usuarios.md` | Documentación relacionada con la administración de usuarios. |

## 13. Estado del proyecto

Dashboard es un proyecto académico desarrollado con fines educativos, cuyo propósito es diseñar e implementar una aplicación web para la consulta y administración de indicadores de desempeño.

La problemática que da origen al proyecto está basada en una situación identificada en un contexto laboral; sin embargo, el desarrollo de la aplicación se realizó de manera independiente, sin que exista una autorización o participación oficial de la empresa.

Toda la información utilizada en el sistema, incluyendo usuarios, colaboradores, indicadores y resultados, es completamente ficticia y se emplea exclusivamente para pruebas y demostraciones académicas.

Por lo tanto, Dashboard no representa un sistema oficial ni está integrado a su infraestructura o bases de datos.

## 14. Derechos de uso

Dashboard es un proyecto académico desarrollado con fines educativos.

Su publicación en GitHub tiene como finalidad la revisión, documentación y seguimiento del desarrollo académico.

La publicación del repositorio no implica la concesión de una licencia de uso, modificación o distribución del software.
