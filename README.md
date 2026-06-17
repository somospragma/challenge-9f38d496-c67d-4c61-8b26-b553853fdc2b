# Implementación de Pruebas Unitarias en Servicios Backend

El equipo de desarrollo de un sistema de gestión de carteras de inversión necesita implementar pruebas unitarias para validar el comportamiento de sus servicios backend. El objetivo es asegurar que cada componente funcione correctamente de forma aislada antes de integrarlo con el sistema completo. Las pruebas deben cubrir tanto la funcionalidad básica como los casos límite y de error.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | pruebas unitarias |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Configuración del Entorno de Pruebas

**Objetivo:** Establecer el entorno necesario para ejecutar las pruebas unitarias.

**Tiempo estimado:** 30 minutos

**Instrucciones:**

- Identifica las dependencias necesarias para las pruebas unitarias.
- Configura el entorno de desarrollo para que soporte la ejecución de pruebas unitarias.

**Entregable:** Entorno de pruebas configurado y listo para su uso.

<details>
<summary>Pistas de conocimiento</summary>

- Las pruebas unitarias suelen requerir frameworks específicos para su ejecución.
- Es importante separar las pruebas del código de producción para mantener la claridad y la mantenibilidad.

</details>

### Fase 2: Escritura de Pruebas Unitarias para Funcionalidad Básica

**Objetivo:** Escribir pruebas unitarias para validar la funcionalidad básica de los servicios backend.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica las funciones clave de los servicios backend que necesitan ser probadas.
- Escribe pruebas unitarias para validar el comportamiento esperado de estas funciones.

**Entregable:** Conjunto de pruebas unitarias para la funcionalidad básica de los servicios backend.

<details>
<summary>Pistas de conocimiento</summary>

- Las pruebas unitarias deben ser aisladas y no depender de otros componentes del sistema.
- Es importante cubrir tanto los casos de éxito como los casos de error.

</details>

### Fase 3: Escritura de Pruebas Unitarias para Casos Límite y de Error

**Objetivo:** Escribir pruebas unitarias para validar el comportamiento en casos límite y de error.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica los casos límite y de error que pueden ocurrir en los servicios backend.
- Escribe pruebas unitarias para validar el comportamiento del sistema en estos casos.

**Entregable:** Conjunto de pruebas unitarias para casos límite y de error de los servicios backend.

<details>
<summary>Pistas de conocimiento</summary>

- Los casos límite suelen ocurrir en los extremos de los rangos de valores permitidos.
- Los casos de error pueden incluir entradas inválidas o condiciones inesperadas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una prueba unitaria y por qué es importante en el desarrollo de software?
- **paraQueSirve**: ¿Para qué sirve escribir pruebas unitarias en los servicios backend?
- **comoSeUsa**: ¿Cómo se escribe una prueba unitaria para una función de servicio backend?
- **erroresComunes**: ¿Cuáles son los errores comunes al escribir pruebas unitarias y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica escribir pruebas unitarias para casos límite y de error?

## Criterios de Evaluacion

- Configurar correctamente el entorno de pruebas.
- Escribir pruebas unitarias para la funcionalidad básica de los servicios backend.
- Escribir pruebas unitarias para casos límite y de error de los servicios backend.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
