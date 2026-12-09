<div align="center">

# 🌊 Oceanica

**Juego multijugador académico por turnos, con arquitectura cliente-servidor y ambientación oceánica.**

<img alt="Java 18" src="https://img.shields.io/badge/Java-18-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
<img alt="Maven" src="https://img.shields.io/badge/Maven-3-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white">
<img alt="Java Swing" src="https://img.shields.io/badge/Interfaz-Swing-007396?style=for-the-badge&logo=openjdk&logoColor=white">
<img alt="TCP Sockets" src="https://img.shields.io/badge/Red-TCP%2FIP-00599C?style=for-the-badge">
<img alt="Proyecto académico" src="https://img.shields.io/badge/Estado-Proyecto%20acad%C3%A9mico-6A5ACD?style=for-the-badge">

<img src="diagrama%20de%20clases.png" alt="Diagrama de clases de Oceanica" width="820">

</div>

## Sobre el proyecto

**Oceanica** es un proyecto académico desarrollado en Java que explora la construcción de un videojuego multijugador por turnos. Los jugadores se conectan a un servidor central, crean y seleccionan sus luchadores, y compiten por el control de un mapa oceánico de **20 × 30 casillas**.

El proyecto combina lógica de juego, comunicación por red, serialización de comandos e interfaz gráfica de escritorio. Se conserva en su estado original como evidencia de aprendizaje y evolución académica.

## Funcionalidades principales

- Arquitectura **cliente-servidor** con sockets TCP y hasta **4 conexiones simultáneas**.
- Creación de luchadores con imagen, facción y atributos de poder, resistencia y sanidad.
- Selección de tres luchadores y reparto del mapa según su porcentaje de territorio.
- Seis facciones con estilos de ataque propios:
  - `FISH_TELEPATHY`
  - `POSEIDON_TRIDENT`
  - `RELEASE_THE_KRAKEN`
  - `THUNDERS_UNDER_THE_SEA`
  - `UNDERSEA_FIRE`
  - `WAVES_CONTROL`
- Mapa con casillas intactas, dañadas y destruidas, además de volcanes, remolinos y basura radiactiva.
- Sistema de turnos aleatorios, ataques por coordenadas, curación, escudos y potenciación.
- Detección de derrota y victoria al finalizar la partida.
- Mensajes generales y privados entre jugadores.
- Interfaz de escritorio con mapa, bitácora de eventos y panel de estado de los luchadores.

## Tecnologías utilizadas

| Área | Tecnología |
| --- | --- |
| Lenguaje | Java 18 |
| Interfaz gráfica | Java Swing / AWT |
| Comunicación | Sockets TCP y serialización de objetos Java |
| Construcción | Maven |
| Diseño de formularios | NetBeans GUI Builder (`.form`) |

## Requisitos

- **JDK 18** o superior.
- **Maven 3** para la compilación con `pom.xml` (opcional si se usa `javac`).
- Dos o más terminales para ejecutar el servidor y los clientes.

## Compilación y ejecución

### Opción A: Maven

```bash
cd PreOceanica
mvn clean compile
```

Inicia el servidor en una terminal:

```bash
mvn exec:java -Dexec.mainClass=Servidor.FrameServer
```

Inicia uno o más clientes en terminales adicionales:

```bash
mvn exec:java -Dexec.mainClass=Cliente.FrameClient
```

> El servidor escucha por defecto en `localhost:35500`. Inícialo antes que los clientes.

### Opción B: `javac` sin Maven

<details>
<summary>Ver comandos para PowerShell y Bash</summary>

**PowerShell (Windows):**

```powershell
cd PreOceanica
New-Item -ItemType Directory -Force target\classes | Out-Null
javac -encoding UTF-8 -d target\classes (Get-ChildItem -Recurse -Filter *.java src\main\java).FullName

# Servidor
java -cp "target\classes;src\main\resources" Servidor.FrameServer

# Cliente (en otra terminal)
java -cp "target\classes;src\main\resources" Cliente.FrameClient
```

**Bash (Linux / macOS):**

```bash
cd PreOceanica
mkdir -p target/classes
find src/main/java -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d target/classes

# Servidor
java -cp "target/classes:src/main/resources" Servidor.FrameServer

# Cliente (en otra terminal)
java -cp "target/classes:src/main/resources" Cliente.FrameClient
```

</details>

## Estructura del proyecto

```text
Oceanica/
├── diagrama de clases.png
├── README.md
└── PreOceanica/
    ├── pom.xml
    └── src/main/
        ├── java/
        │   ├── Cliente/
        │   ├── Servidor/
        │   ├── LogicaJuego/
        │   ├── Models/
        │   └── com/mycompany/preoceanica/
        └── resources/img/
```

## Créditos

Proyecto desarrollado en equipo como parte de un curso académico.

- **Diego**
- **Cristian (`crisb`)**
- **Reyne**

## Nota académica

Este repositorio conserva el código, la arquitectura, los comentarios y las funcionalidades originales como evidencia de la evolución académica del proyecto.
