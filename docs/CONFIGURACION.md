# Configuración del sistema Dashboard

## 1. Introducción

Este documento describe los parámetros y procedimientos necesarios para configurar el entorno de ejecución de Dashboard, incluyendo la conexión con MySQL y el servidor de aplicaciones GlassFish.

## 2. Configuración de Java y Maven

Dashboard utiliza Java EE 7 y Maven para la administración de dependencias y construcción del proyecto.

La configuración del entorno debe considerar:

- Tener instalado un JDK compatible con la compilación del proyecto.
- Contar con Maven configurado en el entorno de desarrollo.
- Verificar que NetBeans reconozca la instalación del JDK.
- Permitir que Maven descargue las dependencias declaradas en `pom.xml`.

## 3. Configuración de MySQL

### 3.1 Base de datos

El sistema utiliza MySQL como gestor de base de datos.

Nombre de la base de datos utilizada durante el desarrollo:

`dashboard_desempeno`

La instancia de MySQL debe estar iniciada y disponible antes de ejecutar la aplicación.

### 3.2 Parámetros de conexión

La conexión con MySQL se administra mediante la clase `Conexion.java`, ubicada en el paquete:

`com.dashboard.dao`

Los parámetros necesarios para establecer la conexión son:

| Parámetro | Descripción |
|---|---|
| Servidor | Dirección del servidor MySQL. |
| Puerto | Puerto configurado para MySQL. |
| Base de datos | `dashboard_desempeno`. |
| Usuario | Usuario autorizado para acceder a la base de datos. |
| Contraseña | Credencial correspondiente al usuario. |

Los valores deben configurarse de acuerdo con el entorno local.

### 3.3 Consideraciones de seguridad

Las credenciales de conexión deben mantenerse protegidas.

Se recomienda:

- No publicar contraseñas en GitHub.
- No compartir credenciales en archivos de documentación.
- Utilizar usuarios con permisos adecuados para las operaciones del sistema.
- Evitar almacenar información sensible directamente en archivos públicos del repositorio.

## 4. Configuración de GlassFish Server

### 4.1 Servidor de aplicaciones

Dashboard utiliza GlassFish Server 4.1.2 como servidor de aplicaciones.

Desde NetBeans se debe registrar y configurar la instancia de GlassFish para permitir el despliegue de la aplicación.

### 4.2 Configuración en NetBeans

1. Abrir NetBeans.
2. Acceder a la pestaña **Services**.
3. Localizar la sección **Servers**.
4. Verificar que GlassFish Server esté registrado.
5. Comprobar que la configuración del servidor sea correcta.
6. Iniciar el servidor antes de desplegar la aplicación.

### 4.3 Puertos del servidor

GlassFish utiliza puertos configurados para sus servicios de administración y ejecución.

Es necesario verificar que los puertos requeridos estén disponibles y que no exista otro proceso utilizando el mismo puerto.

## 5. Configuración del proyecto Maven

El archivo `pom.xml` contiene la configuración del proyecto y sus dependencias.

Entre sus principales componentes se encuentran:

- Configuración de compilación Java.
- Dependencias de Java EE.
- Controlador de conexión MySQL.
- Biblioteca Apache POI para el procesamiento de archivos Excel.
- Biblioteca jBCrypt para el manejo de contraseñas.
- JUnit para las pruebas unitarias.
- Configuración de empaquetado WAR.

Para actualizar las dependencias desde NetBeans se puede utilizar la opción de recarga del proyecto Maven.

## 6. Configuración de seguridad y acceso

El sistema contempla mecanismos de autenticación y administración de permisos mediante roles.

Los usuarios deben acceder utilizando las credenciales registradas en el sistema.

Las funcionalidades disponibles dependen del rol asignado a cada usuario.

## 7. Verificación de la configuración

Antes de ejecutar Dashboard se recomienda comprobar los siguientes elementos:

- [ ] Java está instalado y reconocido por NetBeans.
- [ ] Maven reconoce el proyecto y sus dependencias.
- [ ] MySQL Server está iniciado.
- [ ] La base de datos `dashboard_desempeno` está disponible.
- [ ] Los parámetros de conexión son correctos.
- [ ] GlassFish Server está registrado e iniciado.
- [ ] Los puertos requeridos están disponibles.
- [ ] El proyecto compila correctamente.

## 8. Consideraciones finales

La correcta configuración de Java, Maven, MySQL y GlassFish permite preparar el entorno necesario para ejecutar Dashboard.

Los parámetros de conexión y las configuraciones locales pueden variar dependiendo del equipo y del entorno donde se despliegue la aplicación.
