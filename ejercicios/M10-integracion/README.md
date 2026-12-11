# Módulo 10 · Integración y evaluación final

## Objetivo

Vas a escribir la **prueba unitaria del recurso** `CuentaResource`: lo pruebas como una **clase Java más**, con el servicio simulado por Mockito, **sin levantar el servidor**. Es la última capa que faltaba probar: dominio (módulo 5), servicio (módulo 6), repositorio (módulo 9) y, hoy, el recurso.

Al terminar la práctica, tu proyecto tendrá `src/test/java/mx/taller/cuentas/resource/CuentaResourceTest.java` con cuatro pruebas en verde. Después viene la **evaluación final**: el proyecto final (individual, 90 min) y el examen escrito. Las reglas del proyecto final están en `ejercicios/M10-proyecto-final/README.md`, que llega en este mismo ZIP.

### Cómo trabajan en pareja

Solo la **práctica guiada** es en pareja. Cada una conserva su propio proyecto:

- **Prueba de `abrir`:** la escribe primero una en su computadora (la otra navega: dice qué comprobar y qué método usar) y después la otra la escribe en la suya, con los roles al revés.
- **Prueba de `cerrar`:** igual, pero empieza la otra.

A partir de la evaluación práctica **las parejas se separan**: cada una trabaja sola en su propio proyecto.

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m09`** y tu proyecto en `taller-java/trabajo/cuentas-api/`, con al menos 37 pruebas en verde. Descomprime `taller-java-M10.zip` **dentro** de `taller-java/`: trae esta carpeta y `ejercicios/M10-proyecto-final/`.

```bash
cd ~/Documents/taller-java
git status          # aparecen como nuevas ejercicios/M10-integracion/ y ejercicios/M10-proyecto-final/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m09
```

Si tu proyecto no llegó al tag `m09`, avísale al instructor antes de empezar.

## Material base

| Archivo del material base | Cópialo en `trabajo/cuentas-api/` |
|---|---|
| `src/test/java/mx/taller/cuentas/resource/CuentaResourceTest.java` | misma ruta (la carpeta `resource` de `src/test/java` es nueva) |

Es el **esqueleto** de la prueba: la clase con `@ExtendWith(MockitoExtension.class)`, el `@Mock` de `CuentaService` y el `@InjectMocks` de `CuentaResource`. **No trae pruebas**: las escribes tú.

Con el esqueleto copiado, `mvn test` sigue dando las mismas pruebas que en el módulo 9 (37, 38 o 39, según las extensiones del módulo 9 que hiciste): una clase sin métodos `@Test` no suma.

## Lo que ya sabes y lo nuevo

| Ya lo hiciste en… | Hoy |
|---|---|
| `CuentaServiceImplTest` (módulo 6): `@Mock` del repositorio, `@InjectMocks` del servicio, `when(…)`, `verify(…)` | Lo mismo, una capa arriba: `@Mock` del **servicio**, `@InjectMocks` del **recurso** |
| Postman (módulo 7): ves el código de estado, la cabecera `Location` y el cuerpo | En la prueba los lees del objeto `Response`: `getStatus()`, `getLocation()` y `getEntity()` |
| Los `ExceptionMapper` (módulo 7) convierten la excepción en 404, 400 o 409 | **En la prueba unitaria no participan:** sin servidor no hay Jersey que los llame. La excepción sale del método y se comprueba con `assertThrows` |

## Demo (la ves, después la replicas)

El instructor escribe dos pruebas en el esqueleto. Cópialas en tu proyecto al iniciar la guiada:

```java
@Test
@DisplayName("consultar responde 200 con la cuenta que devuelve el servicio")
void consultarResponde200ConLaCuenta() {
    Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
    cuenta.setId(1L);
    when(cuentaService.consultar(1L)).thenReturn(cuenta);

    Response response = cuentaResource.consultar(1L);

    assertEquals(200, response.getStatus());
    assertSame(cuenta, response.getEntity());
}

@Test
@DisplayName("consultar una cuenta inexistente deja pasar la excepción")
void consultarInexistenteLanzaLaExcepcion() {
    when(cuentaService.consultar(99L)).thenThrow(new CuentaNoEncontradaException(99L));

    assertThrows(CuentaNoEncontradaException.class, () -> cuentaResource.consultar(99L));
}
```

`Response` se importa de **`jakarta.ws.rs.core.Response`** (no de `javax`, que es la versión anterior).

## Práctica guiada: `abrir` y `cerrar`

Con las dos pruebas de la demo ya en tu proyecto, agrega estas dos. Como el recurso ya funciona, cada una pasa a la primera: comprueba que falla por la razón correcta cambiando un momento lo esperado (201 por 200), córrela, lee el mensaje y regrésalo.

| # | Prueba | Debe comprobar |
|---|---|---|
| 1 | `abrir` | Que responde **201**, que `getLocation()` es **`/cuentas/1`** (el `id` de la cuenta que devuelve el mock) y que el recurso **llamó** al servicio con el titular y el saldo del DTO (`verify`) |
| 2 | `cerrar` | Que responde **204** y que el recurso **llamó** a `cerrar` del servicio con el `id` (`verify`) |

**Pistas:**

- Para `abrir` necesitas un `CuentaRequestDto` con `setTitular(…)` y `setSaldoInicial(…)`, y preparar con `when(…)` lo que devuelve `cuentaService.abrir(…)`: una cuenta con `id` 1.
- `getLocation()` devuelve un **`URI`**, no un `String`: compáralo con `URI.create("/cuentas/1")` (importa `java.net.URI`).
- El `BigDecimal` del `when(…)` debe ser **igual** al del DTO: `new BigDecimal("100")` y `new BigDecimal("100.00")` **no** son `equals`, y Mockito no reconocería la llamada.
- `cerrar` del servicio es `void`: no hace falta `when(…)`. Si el mock no tiene nada preparado, no hace nada.

Corre las pruebas desde `trabajo/cuentas-api`:

```bash
mvn test
```

**Debes ver:** `Tests run: 41, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS` si llegaste del módulo 9 con 37 pruebas: las 37 de antes y tus 4 de `CuentaResourceTest`. Si hiciste una extensión del módulo 9, son **42**; si hiciste las dos, **43**. Cada prueba opcional de abajo suma una más.

Commit desde la raíz del repositorio (incluye las dos carpetas del ZIP):

```bash
cd ~/Documents/taller-java
git add ejercicios/M10-integracion ejercicios/M10-proyecto-final trabajo/cuentas-api
git commit -m "CuentaResourceTest con Mockito"
```

**Si terminas antes (opcional):**

1. **`listar`:** prepara el mock para que devuelva una lista de dos cuentas y comprueba que el recurso devuelve esa misma lista.
2. **Cerrar con saldo:** con `doThrow(…).when(cuentaService).cerrar(1L)` haz que el servicio lance `CuentaConSaldoException` y comprueba con `assertThrows` que el recurso la deja pasar. ¿Qué código verías en Postman? ¿Quién lo pone?

## Criterios de terminado

- [ ] `CuentaResourceTest` tiene las cuatro pruebas (dos de la demo y dos tuyas) y pasan en verde
- [ ] `mvn test` da 41 pruebas en verde (42 o 43 con las extensiones del módulo 9), sin modificar ninguna prueba anterior
- [ ] Ninguna prueba arranca el servidor: no hay `@SpringBootTest` en `CuentaResourceTest`
- [ ] El commit `CuentaResourceTest con Mockito` está en tu repositorio

## Después: la evaluación final

| Momento | Duración | Cómo |
|---|---|---|
| Proyecto final | 90 min | **Individual.** Reglas en `ejercicios/M10-proyecto-final/README.md`; el enunciado de tu recurso se entrega impreso al iniciar |
| Receso | 15 min | |
| Examen escrito | 40 min | **Individual.** 20 preguntas |

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
|---|---|---|
| `NullPointerException: Cannot invoke "…CuentaService.…" because "this.cuentaService" is null` | Falta `@ExtendWith(MockitoExtension.class)` sobre la clase: Mockito no creó los dobles | Recupera la anotación del esqueleto |
| `NullPointerException: Cannot invoke "…Cuenta.getId()" because "cuenta" is null` | En `abrir` no preparaste lo que devuelve `cuentaService.abrir(…)`: el mock devuelve `null` | Agrega el `when(…).thenReturn(…)` con una cuenta que tenga `id` |
| `PotentialStubbingProblem` y `Strict stubbing argument mismatch` | Los argumentos del `when(…)` no son iguales a los que usó el recurso (por ejemplo, `100` frente a `100.00`) | Usa exactamente los mismos valores que pusiste en el DTO |
| `expected: java.lang.String@…</cuentas/1> but was: java.net.URI@…</cuentas/1>` | Comparaste `getLocation()` con un `String` | Compáralo con `URI.create("/cuentas/1")` |
| La prueba de la cuenta inexistente falla con `CuentaNoEncontradaException: No existe la cuenta con id 99` | Esperabas un `Response` con 404, pero en la prueba unitaria no hay mapper | Usa `assertThrows`; el 404 lo compruebas en Postman |
| `package javax.ws.rs.core does not exist` | Importaste `Response` de la versión anterior (`javax`) | Usa `jakarta.ws.rs.core.Response` |
| `mvn test` da las mismas pruebas que antes | La clase no está en `src/test/java/mx/taller/cuentas/resource/` o no guardaste el archivo | Revisa la ruta y guarda |

## Referencias

- Diapositivas del módulo 10: "Una prueba para cada capa", "El recurso es una clase Java", "El mapper no participa" y la demo
- Tu `CuentaServiceImplTest` del módulo 6: es el mismo patrón, una capa abajo
