# Kata 4 – Servicio web con Javalin

**Rama final evaluable:** `master`

## Objetivo

Exponer como servicio web, con Javalin, las operaciones de un pequeño gestor de tareas: listar,
consultar, crear y reemplazar. Los manejadores HTTP actúan como adaptador de entrada: leen la
petición, delegan en el caso de uso y preparan la respuesta. El dominio no depende de Javalin ni de Gson.

## Requisitos

| Herramienta | Versión |
|---|---|
| JDK | **25 o superior** |
| Maven | 3.9 o superior |
| Javalin | 6.3.0 |
| Gson | 2.11.0 |
| slf4j-simple | 2.0.13 (logs de Javalin) |

## Compilar y ejecutar

```bash
mvn compile exec:java
```

El servicio escucha en **http://localhost:7070**. Arranca con una tarea de ejemplo.

## Contrato HTTP

Todas las respuestas tienen `Content-Type: application/json`. Los errores devuelven `{"error": "<mensaje>"}`.

| Método | Ruta | Cuerpo | Éxito | Errores |
|---|---|---|---|---|
| GET | `/tareas` | — | 200, lista de tareas | — |
| GET | `/tareas/{id}` | — | 200, la tarea | 400 si el id no es un número; 404 si no existe |
| POST | `/tareas` | `{"titulo": "…", "hecha": false}` | 201, la tarea creada con su id | 400 si el JSON es inválido, el cuerpo está vacío, el título falta o `hecha` no es booleano |
| PUT | `/tareas/{id}` | `{"titulo": "…", "hecha": true}` | 200, la tarea reemplazada | 400 como en POST; 404 si no existe |

## Ejemplos reproducibles

```bash
curl -i localhost:7070/tareas
```
`200` → `[{"id":1,"titulo":"Estudiar IS2","hecha":false}]`

```bash
curl -i -X POST localhost:7070/tareas -d '{"titulo":"Kata 4","hecha":false}'
```
`201` → `{"id":2,"titulo":"Kata 4","hecha":false}`

```bash
curl -i -X PUT localhost:7070/tareas/2 -d '{"titulo":"Kata 4 v2","hecha":true}'
```
`200` → `{"id":2,"titulo":"Kata 4 v2","hecha":true}`

```bash
curl -i localhost:7070/tareas/99
```
`404` → `{"error":"Tarea no encontrada"}`

```bash
curl -i localhost:7070/tareas/abc
```
`400` → `{"error":"El id debe ser un número"}`

```bash
curl -i -X POST localhost:7070/tareas -d '{"titulo":"","hecha":false}'
```
`400` → `{"error":"El titulo es obligatorio"}`

```bash
curl -i -X POST localhost:7070/tareas -d '{bad'
```
`400` → `{"error":"JSON inválido"}`

```bash
curl -i -X POST localhost:7070/tareas -d '{"titulo":"x","hecha":"quizas"}'
```
`400` → `{"error":"'hecha' debe ser true o false"}`

```bash
curl -i -X POST localhost:7070/tareas -d ''
```
`400` → `{"error":"Cuerpo vacío"}`

## Estructura y clases principales

```text
src/main/java/software/ulpgc/kata4/
├── Main.java                         Arranca Javalin y registra las rutas
├── TareaController.java              Adaptador HTTP: lee la petición, llama al servicio, responde con Gson
├── TareaRequest.java                 DTO del cuerpo JSON de entrada
├── Tarea.java                        Entidad de dominio (record): id, titulo, hecha
├── TareaService.java                 Casos de uso: listar, buscar, crear, reemplazar; valida el título
├── TareaRepository.java              Puerto de salida
└── InMemoryTareaRepository.java      Adaptador en memoria (ConcurrentHashMap + AtomicInteger)
```

`TareaService` y `Tarea` no importan nada de Javalin ni de Gson.

## Verificación

- `TareaServiceTest` (`mvn test`), sin servidor: crear una tarea, listarla, rechazar un 
 título vacío, reemplazar una tarea existente y no reemplazar una inexistente.
- Comprobaciones manuales con curl: las de la sección anterior, incluida una creación seguida de un
  `GET /tareas` que muestra el cambio.

```text
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## Repeticiones

| Repetición | Rama / etiqueta | Variación |
|---|---|---|
| 1 | `master` (try 1) | — |
| 2 | `rep2` | <!-- TODO: rehacer; el código estaba dentro de .idea/ y no compilaba --> |
| 3 | `rep3` | <!-- TODO: idéntica a la 1; introduce una variación pequeña --> |

## Vídeo

[Vídeo explicativo](TODO) <!-- máximo 7 minutos -->

## Uso de IA

He usado la IA para el desarrollo de la kata y su pulido: para corregir los distintos errores
que fueron surgiendo y como revisor para detectar mis fallos durante el desarrollo.
