# Sistema_Veterinaria

Proyecto desarrollado en **Java** para la gestión de turnos de una clínica veterinaria,
implementando estructuras de datos personalizadas (cola con prioridad y lista enlazada ordenada)
junto con los principios de Programación Orientada a Objetos.

---

## Descripción

La clínica atiende mascotas de manera presencial. Los clientes llegan y registran un turno,
el cual puede ser de dos tipos:

- **Consulta General** — se atiende por orden de llegada.
- **Emergencia** — tiene prioridad absoluta sobre las consultas generales,
  independientemente de la hora de llegada.

El sistema permite registrar hasta **20 pacientes** en espera, cancelar un turno en cualquier
posición de la cola, atender al siguiente paciente según su prioridad, y consultar el historial
completo de mascotas atendidas al final del día, ordenado alfabéticamente.

---

## Estructura del proyecto

```
src/
├── Mascota/
│   ├── Mascota.java              # Clase abstracta base
│   ├── MascotaGeneral.java       # Hereda de Mascota — prioridad 2
│   └── MascotaEmergencia.java    # Hereda de Mascota — prioridad 1
│
├── Estructuras/
│   ├── Cola/
│   │   ├── NodoCola.java         # Nodo genérico de la cola
│   │   └── ColaPrioridad.java    # Cola enlazada con prioridad
│   └── Lista/
│       ├── NodoLista.java        # Nodo genérico de la lista
│       └── ListaOrdenada.java    # Lista enlazada ordenada A → Z
│
├── Gestor/
│   └── GestorTurnos.java         # Lógica central del sistema + persistencia
│
└── APP/
    └── AppVeterinaria.java       # Menú principal y punto de entrada
```

---

## Estructuras de datos utilizadas

### Cola con Prioridad (`ColaPrioridad`)
Implementada con una **lista enlazada simple**. Maneja la fila de espera con las siguientes reglas:
- Las mascotas de **EMERGENCIA** se insertan antes que las de **GENERAL**.
- Mascotas del mismo tipo se atienden en orden de llegada (FIFO).
- Permite cancelar un turno en **cualquier posición** de la cola.
- Capacidad máxima de **20 pacientes**.

### Lista Ordenada (`ListaOrdenada`)
Implementada con una **lista enlazada simple**. Almacena el historial de pacientes atendidos
insertando cada elemento en su posición correcta para mantener el orden **alfabético por nombre**
de forma automática, sin necesidad de ordenar después de insertar.

---

## Diseño orientado a objetos

### Herencia
`MascotaGeneral` y `MascotaEmergencia` extienden la clase abstracta `Mascota`,
heredando sus atributos (`nombre`, `especie`, `titular`, `horaDeLlegada`) y
sus métodos base (`toString()`, `toFileString()`).

### Polimorfismo
| Método | Comportamiento |
|---|---|
| `getPrioridad()` | Abstracto en `Mascota`. `MascotaEmergencia` retorna `1`, `MascotaGeneral` retorna `2` |
| `getTipoServicio()` | Abstracto en `Mascota`. Cada subclase retorna su propio tipo |
| `toString()` | `MascotaEmergencia` lo sobreescribe añadiendo el prefijo `[!]` |

`ColaPrioridad` llama a `mascota.getPrioridad()` trabajando con referencias de tipo `Mascota`,
sin importar si el objeto real es `MascotaGeneral` o `MascotaEmergencia`.

---

## Persistencia de datos

El sistema guarda y recupera automáticamente el estado entre sesiones mediante dos archivos de texto:

| Archivo | Contenido |
|---|---|
| `cola_espera.txt` | Pacientes actualmente en espera |
| `historial.txt` | Pacientes ya atendidos |

Cada línea sigue el formato CSV:
```
nombre,especie,titular,tipoServicio,HH:MM:SS
```

---

## Compilación y ejecución

```bash
# Compilar todos los archivos desde la raíz del proyecto
javac -d out src/Mascota/*.java src/Estructuras/Cola/*.java src/Estructuras/Lista/*.java src/Gestor/*.java src/APP/*.java

# Ejecutar
java -cp out APP.AppVeterinaria
```

---

## Menú del sistema

```
|---------------------------------|
|              MENU               |
|---------------------------------|
| 1. Agregar turno                |
| 2. Atender siguiente paciente   |
| 3. Cancelar turno               |
| 4. Ver fila de espera           |
| 5. Ver historial de atendidos   |
| 6. Salir                        |
|---------------------------------|
```

---

## Tecnologías

- **Lenguaje:** Java 17+
- **Estructuras:** Implementadas desde cero con listas enlazadas (sin uso de `java.util`)
- **Persistencia:** Archivos de texto plano con `java.io`
- **Tiempo:** `java.time.LocalTime` para la hora de llegada
