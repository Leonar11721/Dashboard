# Manual de administrador

## Sistema Dashboard de Desempeño

### 1. Objetivo

Este manual describe las funciones administrativas del sistema Dashboard, enfocadas en la gestión de usuarios, el registro de colaboradores y supervisores, la asignación de cuentas y la consulta de resultados generales de desempeño.

### 2. Acceso como administrador

Para ingresar al sistema como administrador:

1. Abrir la dirección web del Dashboard.
2. Introducir el correo electrónico de la cuenta administrativa.
3. Introducir la contraseña correspondiente.
4. Seleccionar **Iniciar sesión**.

El sistema valida las credenciales y permite acceder a las funciones correspondientes al rol de administrador.

### 3. Panel principal

Al iniciar sesión correctamente, se presenta el panel principal del administrador.

Desde esta pantalla se puede acceder a las siguientes secciones:

- **Usuarios:** administración de cuentas de colaboradores y supervisores.
- **Indicadores:** consulta y administración de métricas.
- **Reglas de puntuación:** configuración de criterios de evaluación.
- **Importación:** acceso a las funciones relacionadas con la carga de información.
- **Desempeño general:** consulta de resultados y estadísticas de los colaboradores.

### 4. Gestión de usuarios

La sección de usuarios permite administrar las cuentas que tienen acceso al sistema.

Desde esta sección se encuentran las siguientes opciones:

- Registrar colaborador.
- Registrar supervisor.
- Asignar cuenta a colaborador existente.
- Consultar usuarios registrados.

#### 4.1 Registro de colaboradores

Para registrar un nuevo colaborador:

1. Ingresar a la sección **Usuarios**.
2. Seleccionar **Registrar colaborador**.
3. Capturar la información solicitada:
   - Nombre.
   - Apellido.
   - Número de empleado.
   - Equipo.
   - Correo electrónico.
   - Contraseña inicial.
4. Verificar que los datos sean correctos.
5. Seleccionar **Registrar colaborador**.

Una vez completado el proceso, el colaborador queda registrado en el sistema.

#### 4.2 Asignación de cuenta a un colaborador existente

Esta función permite habilitar el acceso al sistema para un colaborador que ya se encuentra registrado.

Procedimiento:

1. Ingresar a **Usuarios**.
2. Seleccionar **Asignar cuenta a colaborador existente**.
3. Seleccionar al colaborador correspondiente.
4. Verificar el correo electrónico.
5. Establecer una contraseña inicial.
6. Seleccionar **Asignar cuenta**.

Esta opción permite vincular la información del colaborador con una cuenta de acceso.

#### 4.3 Registro de supervisores

Para registrar un supervisor:

1. Ingresar a la sección **Usuarios**.
2. Seleccionar **Registrar supervisor**.
3. Capturar los datos solicitados:
   - Nombre completo.
   - Correo electrónico.
   - Contraseña.
4. Verificar la información.
5. Seleccionar **Registrar supervisor**.

El sistema registra la cuenta con el rol correspondiente.

#### 4.4 Consulta de usuarios registrados

La opción **Consultar usuarios** permite visualizar las cuentas registradas.

La tabla presenta información como:

- Identificador.
- Nombre.
- Correo electrónico.
- Rol.
- Número de empleado.
- Equipo.
- Estado de la cuenta.

Esta consulta permite revisar los registros existentes y las acciones administrativas disponibles.

### 5. Consulta del desempeño general

La sección **Desempeño general** permite consultar los resultados de los colaboradores.

Para realizar una consulta:

1. Ingresar a la sección **Desempeño general**.
2. Seleccionar el ID del periodo que se desea consultar.
3. Seleccionar un equipo, si se requiere limitar los resultados.
4. Presionar **Consultar**.
5. Revisar los indicadores y resultados mostrados.

#### 5.1 Indicadores generales

El dashboard presenta información resumida del periodo consultado, incluyendo:

- Cantidad de colaboradores.
- Promedio general.
- Periodo seleccionado.

#### 5.2 Resultados individuales

La tabla de resultados permite revisar el desempeño de cada colaborador.

Se muestran datos como:

- Colaborador.
- Equipo.
- Resultados por bucket.
- Indicadores PTP, PTP% y KPI PTP%.
- Promedio.
- Bucket asignado.

Esta información permite comparar resultados y consultar la clasificación de los colaboradores.

### 6. Interpretación del ranking

El ranking general permite visualizar la clasificación de los colaboradores de acuerdo con sus resultados.

La información se presenta mediante una tabla que incluye el bucket, nombre del colaborador, equipo, indicadores y promedio general.

El administrador puede utilizar esta información para identificar la distribución de los resultados y comparar el desempeño dentro del periodo consultado.

### 7. Buenas prácticas administrativas

Para mantener un uso adecuado del sistema se recomienda:

- Verificar los datos antes de registrar usuarios.
- Asignar correctamente los roles de acceso.
- Evitar compartir las credenciales administrativas.
- Revisar que se haya seleccionado el periodo correcto antes de consultar resultados.
- Mantener actualizada la información de los colaboradores.
- Utilizar la información del sistema únicamente para los fines autorizados.

### 8. Consideraciones generales

- Las funciones disponibles dependen de los permisos asociados al rol de administrador.
- La información presentada depende de los registros existentes en la base de datos.
- Los resultados pueden variar según el periodo y los filtros seleccionados.
- La administración de usuarios y la consulta del desempeño son funciones distintas dentro del sistema.