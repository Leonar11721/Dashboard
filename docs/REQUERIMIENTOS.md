# Requerimientos del sistema – Dashboard

## 1. Introducción

Este documento presenta los requerimientos definidos para el proyecto Dashboard, una aplicación web académica orientada a la consulta y administración de indicadores de desempeño de colaboradores.

Los requerimientos describen las funcionalidades, condiciones técnicas, criterios de diseño y atributos de calidad considerados para el sistema.

La información utilizada en el prototipo es ficticia y tiene fines exclusivamente académicos.

## 2. Requerimientos funcionales

Los requerimientos funcionales describen las operaciones y servicios que contempla el sistema.

| ID | Requerimiento funcional | Prioridad | Dependencia |
|---|---|---|---|
| RF-01 | El sistema deberá permitir el inicio y cierre de sesión de los usuarios registrados. | Alta | Usuarios y base de datos |
| RF-02 | El sistema deberá identificar al colaborador autenticado y asociar únicamente sus resultados personales en el dashboard. | Alta | RF-01; datos importados |
| RF-03 | El sistema deberá mostrar las seis métricas definidas para el periodo seleccionado. | Alta | RF-02; catálogo de métricas |
| RF-04 | El sistema deberá mostrar la puntuación de cada métrica en una escala de 0 a 5, incluyendo decimales cuando existan. | Alta | RF-03; reglas de puntuación |
| RF-05 | El sistema deberá calcular el promedio general de las seis métricas y presentarlo con dos decimales. | Alta | RF-04; ponderaciones confirmadas |
| RF-06 | El sistema deberá mostrar el bucket del colaborador conforme a las reglas de clasificación autorizadas. | Alta | RF-05; reglas de buckets |
| RF-07 | El sistema deberá contemplar empates y permitir cantidades variables de colaboradores en cada bucket. | Alta | RF-06; datos del equipo |
| RF-08 | El sistema deberá mostrar cuánto falta para alcanzar el siguiente nivel de puntos de cada métrica, cuando existan umbrales y datos suficientes. | Alta | RF-03; umbrales por métrica |
| RF-09 | El sistema deberá mostrar cuánto falta para alcanzar cinco puntos en cada métrica. | Media | RF-08 |
| RF-10 | El sistema deberá mostrar una tabla comparativa del equipo con los campos autorizados. | Alta | Datos del equipo; permisos |
| RF-11 | El sistema deberá permitir filtrar los resultados por periodo de evaluación. | Media | Datos con periodo |
| RF-12 | El sistema deberá permitir consultar el historial de resultados disponibles. | Media | Datos históricos |
| RF-13 | El sistema deberá permitir la importación de archivos con una plantilla definida por un usuario autorizado. | Alta | Módulo administrativo; formato de archivo |
| RF-14 | El sistema deberá validar los datos importados e informar registros incompletos, duplicados o con formato incorrecto. | Alta | RF-13 |
| RF-15 | El sistema deberá permitir administrar los umbrales y reglas de puntuación únicamente a usuarios autorizados, si la organización permite esta función. | Media | Rol administrador; autorización |

## 3. Requerimientos no funcionales

Los requerimientos no funcionales establecen condiciones de calidad, seguridad y operación del sistema.

| ID | Categoría | Descripción | Prioridad |
|---|---|---|---|
| RNF-01 | Seguridad | Las contraseñas deberán almacenarse mediante un mecanismo de hash seguro; nunca en texto plano. | Alta |
| RNF-02 | Privacidad | Cada colaborador solo podrá consultar sus datos personales; la comparación del equipo respetará los permisos y la política autorizada. | Alta |
| RNF-03 | Control de acceso | El sistema deberá diferenciar al menos los roles de colaborador y administrador; el rol de supervisor podrá añadirse si se autoriza. | Alta |
| RNF-04 | Integridad | Los datos importados deberán validarse y conservar su asociación correcta con colaborador y periodo. | Alta |
| RNF-05 | Usabilidad | La interfaz deberá ser clara, consistente y comprensible para usuarios sin conocimientos técnicos. | Media |
| RNF-06 | Compatibilidad | La plataforma deberá funcionar en navegadores web modernos y adaptarse a computadoras y dispositivos móviles. | Media |
| RNF-07 | Rendimiento | Las consultas comunes del dashboard deberán responder en un tiempo razonable con el volumen de datos de prueba previsto. | Media |
| RNF-08 | Mantenibilidad | El código deberá organizarse por capas o módulos y documentarse para facilitar futuras modificaciones. | Media |
| RNF-09 | Disponibilidad | El prototipo deberá estar disponible durante las pruebas y demostraciones programadas. | Media |
| RNF-10 | Trazabilidad | Las importaciones y modificaciones administrativas relevantes deberán registrar usuario, fecha y acción. | Media |

## 4. Requerimientos externos

Los requerimientos externos establecen las condiciones relacionadas con el entorno y las restricciones organizacionales del proyecto.

- La plataforma requerirá un navegador web moderno y un entorno de ejecución compatible con la tecnología seleccionada.
- Para el prototipo académico se utilizarán datos ficticios
- La estructura del archivo de importación deberá definirse y documentarse antes de realizar las pruebas.

**Condición actual del proyecto:** Dashboard se desarrolló de manera independiente. Los usuarios y colaboradores utilizados son ficticios.


## 5. Requerimientos de diseño

Los requerimientos de diseño establecen criterios para organizar y presentar la información en la interfaz.

- El dashboard deberá priorizar la lectura rápida del promedio general, bucket y resultados de las métricas.
- Cada métrica deberá mostrar nombre, resultado, puntos obtenidos y periodo.
- La calculadora deberá distinguir claramente el resultado actual, el umbral siguiente y la diferencia pendiente.
- La tabla comparativa deberá permitir identificar empates sin asignar posiciones artificialmente distintas.
- Los colores y gráficos serán elementos de apoyo y no el único medio para comunicar el estado de un indicador.
- La interfaz deberá mantener una navegación consistente entre dashboard, detalle, comparativa e historial.

## 6. Atributos de calidad

Se consideran los siguientes atributos para evaluar la calidad esperada del sistema:

| Atributo | Descripción |
|---|---|
| Exactitud | Los cálculos deberán seguir las fórmulas, umbrales y reglas de clasificación confirmadas. |
| Confidencialidad | Los datos individuales solo estarán disponibles para usuarios autorizados. |
| Integridad | Los registros no deberán mezclarse entre colaboradores o periodos. |
| Usabilidad | Los resultados deberán entenderse sin que el usuario tenga que interpretar fórmulas complejas. |
| Mantenibilidad | Las reglas que puedan cambiar deberán mantenerse separadas de la lógica de presentación. |
| Escalabilidad básica | El diseño deberá soportar el volumen inicial aproximado de un equipo de 35 colaboradores y permitir crecer si fuera necesario. |

## 7. Dependencias y prioridades

La prioridad indica la importancia de cada funcionalidad para el alcance inicial. La dependencia señala qué componente o información debe estar disponible antes de desarrollarla.

- **Alta:** funcionalidad esencial para el alcance principal del sistema.
- **Media:** funcionalidad complementaria que amplía las capacidades de consulta y administración.

Las dependencias permiten identificar la relación entre los requerimientos y el orden lógico para su implementación.

## 8. Consideraciones de seguridad y privacidad

Debido a que el sistema contempla información de desempeño, se consideran las siguientes medidas:

- Separación de permisos de acuerdo con el perfil del usuario.
- Restricción de consulta de resultados individuales.
- Protección de contraseñas mediante mecanismos de hash.
- Validación de los archivos importados.
- Protección de los datos almacenados.


## 9. Alcance de los requerimientos

Los requerimientos de este documento describen tanto las funcionalidades contempladas en la planeación como las condiciones y mejoras propuestas para el sistema.

Su inclusión no significa que todos se encuentren implementados o verificados en la versión actual de Dashboard.

Cualquier ampliación futura deberá evaluarse y documentarse por separado, sin alterar el alcance académico ya desarrollado.