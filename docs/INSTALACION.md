# Instalación del sistema Dashboard

## 1. Introducción

Este documento describe los requisitos previos y los pasos necesarios para preparar el entorno de desarrollo, compilar y desplegar la aplicación web Dashboard.

El proyecto está desarrollado con Java EE 7, utiliza Maven para la administración de dependencias y MySQL como sistema gestor de base de datos.

## 2. Requisitos previos

Para instalar y ejecutar el proyecto se requieren las siguientes herramientas:

| Herramienta | Versión |
|---|---|
| Java JDK | JDK 27 (entorno utilizado durante el desarrollo) |
| Apache NetBeans | 31 |
| Apache Maven | Compatible con el proyecto |
| GlassFish Server | 4.1.2 |
| MySQL Server | Compatible con MySQL Connector/J 8.0.33 |
| Git | Versión compatible con GitHub |

También se requiere conexión a internet para descargar las dependencias administradas por Maven.

## 3. Obtener el código fuente

Clonar el repositorio desde GitHub utilizando el siguiente comando:

```bash
git clone https://github.com/Leonar11721/Dashboard.git
```

Ingresar al directorio del proyecto:

```bash
cd Dashboard
```

La rama de trabajo utilizada para integrar los cambios del proyecto es `develop`.

Para cambiar a dicha rama:

```bash
git checkout develop
```

## 4. Abrir el proyecto en NetBeans

1. Ejecutar Apache NetBeans.
2. Seleccionar la opción **File → Open Project**.
3. Buscar la carpeta donde se descargó el repositorio.
4. Seleccionar la carpeta `Dashboard`.
5. Abrir el proyecto y esperar a que NetBeans reconozca la configuración de Maven.
6. Permitir que Maven descargue las dependencias necesarias.

## 5. Configuración de la base de datos

Dashboard utiliza MySQL para almacenar la información del sistema.

La base de datos utilizada durante el desarrollo tiene el siguiente nombre:

`dashboard_desempeno`

Antes de ejecutar la aplicación se debe contar con:

- Una instancia de MySQL Server en funcionamiento.
- La base de datos correspondiente.
- La estructura de tablas requerida por la aplicación.
- Un usuario de MySQL con permisos para realizar las operaciones necesarias.

La configuración de conexión se encuentra en el componente `Conexion.java`, dentro del paquete `com.dashboard.dao`.

Los parámetros de conexión deben corresponder al entorno local donde se ejecutará la aplicación.

**Importante:** no publicar contraseñas ni credenciales de acceso en el repositorio.

## 6. Compilación del proyecto

El proyecto utiliza Maven para administrar sus dependencias y generar el archivo de despliegue.

Desde la terminal, ubicarse en la carpeta raíz del proyecto y ejecutar:

```bash
mvn clean package
```

Este comando realiza las siguientes operaciones:

- Limpia los archivos generados anteriormente.
- Descarga o verifica las dependencias necesarias.
- Compila el código fuente.
- Ejecuta las pruebas configuradas.
- Genera el archivo WAR cuando la compilación termina correctamente.

## 7. Ejecución de pruebas

Para ejecutar las pruebas unitarias del proyecto, utilizar:

```bash
mvn test
```

Maven ejecutará las pruebas configuradas mediante JUnit.

## 8. Despliegue en GlassFish

Para ejecutar la aplicación se utiliza GlassFish Server 4.1.2.

Los pasos generales son:

1. Iniciar GlassFish Server desde NetBeans.
2. Verificar que el servidor se encuentre en ejecución.
3. Abrir las propiedades del proyecto.
4. Seleccionar GlassFish como servidor de aplicaciones.
5. Ejecutar la opción **Clean and Build**.
6. Desplegar la aplicación mediante la opción **Run**.

También es posible desplegar el archivo WAR generado por Maven desde la consola de administración de GlassFish.

## 9. Acceso a la aplicación

Una vez que la aplicación se haya desplegado correctamente, se puede acceder desde un navegador utilizando la dirección local correspondiente al servidor y al contexto de despliegue configurado.

La dirección y el puerto dependerán de la configuración de GlassFish en el entorno de ejecución.

## 10. Solución de problemas comunes

| Problema | Posible solución |
|---|---|
| Maven no descarga dependencias | Verificar la conexión a internet y actualizar las dependencias del proyecto. |
| Error de conexión con MySQL | Comprobar que MySQL esté iniciado y revisar los parámetros de conexión. |
| GlassFish no inicia | Verificar que el puerto configurado no esté siendo utilizado por otro proceso. |
| Error durante la compilación | Revisar los mensajes de Maven y comprobar la configuración del JDK. |
| La aplicación no se despliega | Verificar que GlassFish esté iniciado y revisar los registros del servidor. |
| Error al acceder a la aplicación | Comprobar que el despliegue haya finalizado correctamente y revisar la dirección de acceso. |

## 11. Consideraciones finales

La instalación y ejecución de Dashboard dependen de la correcta configuración del entorno Java, Maven, GlassFish y MySQL.

Se recomienda verificar cada uno de los requisitos antes de iniciar la aplicación y mantener las credenciales de conexión protegidas.
