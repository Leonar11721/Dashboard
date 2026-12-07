# Manual de usuario
## Sistema Dashboard de Desempeño

### 1. Objetivo

El sistema Dashboard tiene como finalidad consultar y visualizar los resultados de desempeño de los colaboradores mediante indicadores, promedios y un sistema de clasificación por buckets. También permite al administrador gestionar los usuarios y consultar los resultados generales.

### 2. Acceso al sistema

Para ingresar al sistema:

1. Abrir la dirección web proporcionada para acceder al Dashboard.
2. Introducir el correo electrónico registrado.
3. Introducir la contraseña correspondiente.
4. Seleccionar el botón **Iniciar sesión**.

El acceso depende de las credenciales registradas y del rol asignado al usuario.

### 3. Panel principal del administrador

Después de iniciar sesión con una cuenta de administrador, se muestra el panel principal, desde el cual se puede acceder a las diferentes secciones del sistema.

Las opciones disponibles son:

- **Usuarios:** permite administrar las cuentas de colaboradores y supervisores.
- **Indicadores:** permite consultar y administrar las métricas de desempeño.
- **Reglas de puntuación:** permite configurar los criterios de evaluación.
- **Importación:** permite administrar la carga de archivos de resultados y consultar las importaciones.
- **Desempeño general:** permite consultar los resultados generales de los colaboradores.

### 4. Administración de usuarios

Dentro de la sección de administración de usuarios se encuentran las opciones para gestionar las cuentas del sistema.

Las funciones disponibles son:

- **Registrar colaborador:** permite crear una cuenta para un colaborador mediante sus datos personales y laborales.
- **Registrar supervisor:** permite crear una cuenta de supervisor.
- **Asignar cuenta a colaborador existente:** permite asociar una cuenta de acceso a un colaborador previamente registrado.
- **Consultar usuarios:** permite visualizar el listado de usuarios registrados.

#### 4.1 Registro de colaborador

Para registrar un colaborador se deben completar los campos solicitados:

- Nombre.
- Apellido.
- Número de empleado.
- Equipo.
- Correo electrónico.
- Contraseña inicial.

Una vez capturada la información, se selecciona el botón **Registrar colaborador**.

#### 4.2 Asignación de cuenta a colaborador existente

Esta opción permite seleccionar un colaborador que ya se encuentra registrado para crearle una cuenta de acceso al sistema.

Se debe seleccionar el colaborador correspondiente, verificar el correo electrónico y establecer una contraseña inicial. Posteriormente, se selecciona **Asignar cuenta**.

#### 4.3 Registro de supervisor

Para registrar un supervisor se solicitan los siguientes datos:

- Nombre completo.
- Correo electrónico.
- Contraseña.

Al completar los campos, se selecciona **Registrar supervisor**.

#### 4.4 Consulta de usuarios registrados

El listado permite visualizar la información de las cuentas existentes, incluyendo:

- Identificador.
- Nombre.
- Correo electrónico.
- Rol.
- Número de empleado.
- Equipo.
- Estado de la cuenta.

También se muestran las acciones disponibles para administrar cada registro, de acuerdo con su estado y permisos.

### 5. Dashboard general de desempeño

La sección de desempeño general permite consultar los resultados de los colaboradores registrados en el sistema.

En esta pantalla se pueden realizar consultas mediante los filtros disponibles:

- **ID del periodo:** permite seleccionar el periodo que se desea consultar.
- **Equipo:** permite filtrar los resultados por equipo.

Después de seleccionar los criterios, se utiliza el botón **Consultar** para mostrar la información.

#### 5.1 Indicadores generales

El dashboard presenta información resumida, como:

- Cantidad de colaboradores consultados.
- Promedio general.
- Periodo consultado.

#### 5.2 Resultados por colaborador

La tabla presenta los resultados individuales de los colaboradores y permite comparar sus indicadores.

Entre los datos mostrados se encuentran:

- Colaborador.
- Equipo.
- Resultados correspondientes a los diferentes buckets.
- Indicadores PTP, PTP% y KPI PTP%.
- Promedio.
- Bucket asignado.

Esta información permite observar el desempeño de cada colaborador durante el periodo seleccionado.

### 6. Dashboard individual del colaborador

El colaborador puede consultar su propio desempeño mediante la sección **Mi desempeño**.

En esta pantalla se muestra un resumen de sus resultados correspondientes al periodo consultado.

La información incluye:

- Nombre del colaborador.
- Rol.
- Periodo consultado.
- Bucket actual.
- Promedio general.
- Indicadores PTP, PTP% y KPI PTP%.
- Montos necesarios para subir de bucket.

### 7. Interpretación de buckets e indicadores

El sistema utiliza buckets para clasificar los resultados de desempeño de los colaboradores.

La clasificación permite identificar la posición de cada colaborador de acuerdo con su promedio y los resultados obtenidos.

En el dashboard individual se muestra el bucket actual del colaborador y los montos correspondientes a los diferentes rangos de días, con el propósito de visualizar cuánto necesita para avanzar al siguiente nivel.

Los indicadores PTP, PTP% y KPI PTP% permiten consultar diferentes aspectos del desempeño.

### 8. Ranking general de colaboradores

El ranking general permite consultar y comparar los resultados de los colaboradores durante el periodo seleccionado.

La tabla presenta información como:

- Bucket.
- Colaborador.
- Equipo.
- Resultados por bucket.
- Indicadores PTP, PTP% y KPI PTP%.
- Promedio general.

Los resultados se presentan ordenados de acuerdo con la clasificación y el desempeño registrado.

### 9. Cierre de sesión

Para salir del sistema de manera segura, se debe seleccionar el botón **Cerrar sesión**, disponible en la parte superior de las pantallas principales.

Esta acción finaliza la sesión del usuario y permite regresar al acceso del sistema.

### 10. Consideraciones generales

- El acceso a las funciones depende del rol asignado a cada cuenta.
- La información mostrada corresponde a los registros disponibles en la base de datos.
- Los resultados del dashboard dependen del periodo y los filtros seleccionados.
- El sistema distingue entre las funciones de administración y la consulta individual del desempeño.