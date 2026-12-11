# Módulo 10 · Proyecto final: reglas de la evaluación

Este archivo explica **cómo** se hace la evaluación práctica. **Qué** recurso construyes lo dice el enunciado impreso que te entrega el instructor al iniciar los 90 minutos: se asigna por sorteo entre cuatro recursos de la misma complejidad.

## Qué vas a hacer

Agregar a **tu propio** `cuentas-api` un **recurso nuevo completo**, con el mismo patrón que usaste para `Cuenta` del módulo 3 al 9:

```text
entidad JPA → repositorio → servicio (con TDD y Mockito) → recurso Jersey → Postman
```

| Parte | Obligatorio (90 puntos) |
|---|---|
| Entidad | Clase en `model/` con `@Entity`, `@Id`, `@GeneratedValue` y atributos con tipos coherentes |
| Repositorio | Interfaz en `repository/` que extiende `JpaRepository`, con el método derivado que pide el enunciado |
| Servicio | Interfaz en `service/` e implementación en `service/impl/`, con la regla de negocio del enunciado, **construido con TDD**: la prueba antes del código |
| Pruebas del servicio | Con Mockito (`@Mock` del repositorio, `@InjectMocks` del servicio). **Mínimo cuatro:** `crear` correcto, `crear` violando la regla, `buscarPorId` correcto y `buscarPorId` no encontrado |
| Recurso | Clase en `resource/` con el CRUD completo: `GET` lista, `GET` por id, `POST`, `PUT` y `DELETE`, con los códigos HTTP correctos, **registrada en `JerseyConfig`** |
| Postman | Las peticiones de tu recurso en tu colección, **con al menos un caso de error**, guardadas en `postman/` de tu proyecto |

| Parte | Opcional (10 puntos extra) |
|---|---|
| Autenticación | Tu recurso responde con credenciales y da 401 sin ellas, comprobado en Postman (ya está protegido: el filtro del módulo 8 aplica a toda la API) |
| Prueba del recurso | Prueba unitaria de tu recurso con Mockito: un caso de éxito que compruebe el código de estado y un caso de error |

Puedes reutilizar sin cambios `ErrorDto`, los dos `ExceptionMapper` y las excepciones base del proyecto (`RecursoNoEncontradoException`, `DatoInvalidoException`, `ReglaNegocioException`). Para el **404** lanza una subclase de `RecursoNoEncontradoException` (como `CuentaNoEncontradaException`); para el **400**, `DatoInvalidoException`; para el **409**, `ReglaNegocioException` o una subclase. El mapper arma el `ErrorDto`: el código del 404 es siempre `NO_ENCONTRADO` y el de los demás sale del nombre de la excepción (`ClaveDuplicadaException` → `CLAVE_DUPLICADA`).

## Lo que no debes olvidar

- **Registra tu recurso en `JerseyConfig`:** una línea `register(…)`. Sin ella, Jersey responde **404** aunque tu clase compile y tenga `@Path`.
- **La prueba primero** en el servicio: haz un commit con la prueba en rojo y otro con el código que la pone en verde. El historial es la evidencia de TDD.
- Arranca la app solo cuando la entidad, el repositorio, el servicio y el recurso compilen.

## Condiciones

- **Individual.** No puedes consultar a tu pareja ni a nadie más, ni copiar código ajeno.
- **Sí puedes consultar** tu propio proyecto, las diapositivas, tu libro de trabajo y este README.
- **90 minutos** cronometrados, incluida la lectura del enunciado. El instructor anuncia la hora de término y la deja escrita a la vista.
- El instructor solo aclara dudas sobre el **enunciado**, no sobre el código.

## Git durante la evaluación

Como tu repositorio es público, **durante los 90 minutos no se hace `push`** (ni de commits ni de tags). Sí haces `git add` y `git commit` las veces que quieras.

Al terminar el tiempo, cuando el instructor lo indique, todas a la vez, desde la raíz de tu repositorio:

```bash
cd ~/Documents/taller-java
git add .
git commit -m "Entrega del proyecto final"
git tag m10-final
git push
git push origin m10-final
```

**Debes ver:** `* [new tag]         m10-final -> m10-final`. Si no puedes subirlo (red o credenciales), avísale al instructor: copiará tu carpeta `trabajo/cuentas-api/` en una USB.

## Ritmo sugerido

| Minutos | Qué |
|---|---|
| 0-15 | Leer el enunciado; entidad y repositorio |
| 15-45 | Servicio con TDD y sus cuatro pruebas |
| 45-70 | Recurso Jersey con el CRUD y su línea en `JerseyConfig` |
| 70-80 | Postman, con un caso de error; guardar la colección |
| 80-90 | Margen o los opcionales |

Si a los 45 minutos tu servicio no está en verde, termina primero las cuatro pruebas obligatorias y pasa al recurso.

## Cómo se califica

Con una rúbrica de 100 puntos (90 obligatorios y 10 opcionales). Cada criterio vale completo si se cumple, la mitad si se cumple en parte y cero si no se cumple. El proyecto vale el **60 %** de tu calificación final; el examen escrito, el 30 %, y tu asistencia y participación en las diez sesiones, el 10 %. Se aprueba con 70 de 100.
