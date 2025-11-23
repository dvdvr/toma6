# Toma6 (Take 6) - Java Implementation

Implementación en Java del popular juego de cartas **Toma6** (también conocido como **6 Nimmt!**), un juego de estrategia para 2-10 jugadores.

## Reglas del Juego

**Objetivo:** Conseguir la menor cantidad de puntos posible. Cada carta que recojas suma puntos negativos.

**Preparación:**
- Se reparten 10 cartas a cada jugador
- Se colocan 4 cartas boca arriba en la mesa formando 4 filas

**Cómo se juega:**
1. Todos los jugadores eligen una carta de su mano simultáneamente y la revelan
2. Las cartas se colocan en orden ascendente, de menor a mayor
3. Cada carta debe colocarse en la fila cuya última carta sea la más cercana (sin pasarse)
4. Si una carta es menor que todas las últimas cartas de las filas, el jugador elige qué fila llevarse
5. Cuando una fila alcanza 6 cartas, el jugador que colocó la sexta carta debe recoger las primeras 5 (y su carta inicia la nueva fila)

**Puntuación:**
- Cartas normales: 1 punto
- Cartas con 2 cifras iguales (11, 22, 33...): 5 puntos
- Múltiplos de 5: 2 puntos
- Múltiplos de 10: 3 puntos
- La carta 55: 7 puntos

El juego termina cuando se han jugado las 10 rondas. ¡Gana quien tenga menos puntos!

## Cómo Ejecutar

### Requisitos
- Java 8 o superior
- Maven (opcional, para compilar con pom.xml)

### Compilación y Ejecución

**Opción 1: Con Maven**
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="iu.Main"
```

**Opción 2: Compilación manual**
```bash
# Compilar
javac -d bin -sourcepath src src/iu/Main.java

# Ejecutar
java -cp bin iu.Main
```

## 📁 Estructura del Proyecto

```
Toma6/
├── src/
│   ├── core/
│   │   ├── Baraja.java
│   │   ├── Carta.java
│   │   ├── Juego.java
│   │   ├── Jugador.java
│   │   └── Mesa.java
│   └── iu/
│       ├── IU.java
│       └── Main.java
├── pom.xml
├── .gitignore
└── README.md
```

- **core/**: Lógica del juego (cartas, baraja, reglas, jugadores)
- **iu/**: Interfaz de usuario y punto de entrada del programa

## Características

- Soporte para 2-10 jugadores
- Implementación completa de las reglas oficiales de Toma6
- Interfaz de usuario por consola
- Sistema de puntuación automático

## Tecnologías

- Java
- Maven

## Autor

David Vázquez Regueira

## Licencia

Este proyecto es de código abierto y está disponible para fines educativos.