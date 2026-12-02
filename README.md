# Stack Complex Calculator

![Java](https://img.shields.io/badge/Language-Java-blue) ![JavaFX](https://img.shields.io/badge/GUI-JavaFX-007C83) ![Maven](https://img.shields.io/badge/Build-Maven-C71A36) ![JUnit 5](https://img.shields.io/badge/Testing-JUnit%205-25A162) ![UML](https://img.shields.io/badge/Design-UML-536B7B)

[English](#english) | [Italiano](#italiano)

## English

### Overview

**Programmable Scientific Calculator** is a Java desktop application for real and complex number arithmetic using a stack-based approach inspired by Reverse Polish Notation (RPN). Developed as a three-person Software Engineering course project at the University of Salerno (academic year 2023/24), it covers the complete academic software development lifecycle: project planning, requirements engineering, design, implementation and testing.

This repository is a portfolio edition of the recovered project. The Java sources, FXML, CSS, assets, Maven POM and NetBeans run configuration are preserved as recovered. The documentation has been visually standardized; the original academic results and the recovered source snapshot are distinguished below.

### Features

- Arithmetic operations with real and complex numbers in Cartesian form (`a+bj`), including addition, subtraction, multiplication, division, square root and sign inversion.
- LIFO stack manipulation with `Clear`, `Drop`, `Dup`, `Swap` and `Over`.
- 26 variables (`a`–`z`) with commands to store, retrieve, add or subtract values (`>x`, `<x`, `+x`, `-x`).
- JavaFX interface with stack display, input controls, feedback and error handling.
- JUnit 5 test sources covering complex arithmetic, stack operations and variable management.

### Application demo

Example: `(8+6j) / 2 = 4+3j`, verified manually in December 2026.

| Enter operator | Confirm operator | Result |
|---|---|---|
| ![Enter division operator](img/01-enter-operator.png) | ![Stack ready to solve](img/02-stack-ready.png) | ![Complex division result](img/03-result.png) |

The alternate keypad provides access to variables and stack commands.

<img src="img/04-variable-mode.png" alt="Variable and stack command mode" width="320">

### Software development lifecycle

| Phase | Deliverable | Contents |
|---|---|---|
| 01 · Planning | [Project Planning](docs/01-project-planning.pdf) | WBS, work packages, Gantt chart and milestones |
| 02 · Requirements | [Requirements Engineering](docs/02-requirements-engineering.pdf) | Functional/non-functional requirements, prioritization, use cases, initial traceability matrix and UI sketches |
| 03 · Design | [Software Design](docs/03-software-design.pdf) | MVC architecture, class, sequence and activity diagrams, traceability matrix v1.1 |
| Implementation | [Java sources](src/main/java/gruppo17/finalcalculator/) · [UI resources](src/main/resources/gruppo17/finalcalculator/) | Java, JavaFX, FXML and CSS |
| 04 · Testing | [Testing Documentation](docs/04-testing-documentation.pdf) · [Test sources](src/test/java/gruppo17/finalcalculator/) | Functional, unit/integration, usability and acceptance test plans; historical test output and traceability matrix v1.2 |
| 05 · Presentation | [Final presentation (PDF)](docs/05-final-presentation.pdf) · [PowerPoint](docs/05-final-presentation.pptx) | Schedule deviations, use cases, architecture and live-demo section |

### Architecture

The design follows the Model–View–Controller (MVC) pattern. The original software design document contains the detailed UML diagrams.

| Component | Responsibility |
|---|---|
| `ScientificCalculator` | JavaFX application entry point and view initialization |
| `CalculatorController` | UI event handlers, input validation and feedback |
| `StackCalculator` | Stack data structure, operation execution and stack commands |
| `ComplexNumber` | Complex number representation, parsing and arithmetic |
| `VarToValue` | Mapping of variables to values and variable operations |
| `CalcolatriceException` and subclasses | Error handling |

### Run the recovered project

The original Maven project targets **Java 8** and uses JavaFX without declaring separate OpenJFX dependencies. Use a Java 8 JDK distribution that includes JavaFX, or configure JavaFX separately. A recent JDK alone is not sufficient with the original POM.

1. Open the repository folder in Apache NetBeans using **File → Open Project** (the folder contains `pom.xml`).
2. Select a compatible JDK for the project and resolve Maven dependencies.
3. Run the project. Its entry point is `gruppo17.finalcalculator.ScientificCalculator`.
4. Run the JUnit tests from the IDE.

Example interaction: enter `2+3j`, confirm with `ENTER`; enter `1-2j`, confirm; enter `+`, confirm; then enter `=` and confirm. The mathematical expected result is `3+1j`.

Alternatively, with Maven and a JavaFX-enabled JDK 8 selected in `JAVA_HOME`:

```bash
mvn clean test
java -cp target/classes gruppo17.finalcalculator.ScientificCalculator
```

Verified on Windows 11 with Azul Zulu JDK 8 FX (8u514) and Maven 3.9.11 on 1 December 2026.

### Testing and archival notes

- The original test report (16 December 2023) records **45 tests run, 0 failures, 0 errors, 0 skipped**.
- The recovered project was rebuilt and tested on 1 December 2026: **45 tests run, 0 failures, 0 errors, 0 skipped** (`BUILD SUCCESS`). The executed suite comprised 17 complex-number tests, 18 stack tests and 10 variable tests. The GUI was also launched and a complex division verified manually.
- JVM crash logs were excluded because they are generated files and may include local system details. The local filesystem path in the historical test-output screenshot was redacted.
- The planning document contains an original apparent date inconsistency (28/10/2023 versus 28/11/2023 in the Gantt chart and final presentation). The original schedule and reported deviations were retained rather than retroactively corrected. The original documents also contain some numbering and terminology inconsistencies.
- The recovered archive does not contain the original Git history. This portfolio repository presents the recovered snapshot, not an exact replay of all historical submissions.

### Team

Group 17 — Software Engineering, University of Salerno, A.Y. 2023/24.

- Francesco Pio Gargiulo
- Gerardo Catapano
- Sara Fortunato

This was a collaborative academic project. No individual contribution breakdown is asserted here. No new open-source license is assigned by this portfolio edition.

---

## Italiano

### Panoramica

**Programmable Scientific Calculator** è un'applicazione desktop Java per l'esecuzione di operazioni con numeri reali e complessi mediante una struttura dati stack, secondo un approccio ispirato alla notazione polacca inversa (RPN). È stata sviluppata da un gruppo di tre studenti per il corso di Ingegneria del Software dell'Università degli Studi di Salerno (A.A. 2023/24), seguendo le fasi di pianificazione, ingegneria dei requisiti, progettazione, implementazione e testing.

Questa versione portfolio contiene i sorgenti recuperati, mantenuti invariati, e i documenti originali riformattati graficamente.

### Funzionalità

- Operazioni aritmetiche con numeri complessi in forma cartesiana (`a+bj`) e numeri reali.
- Comandi di manipolazione dello stack LIFO: `Clear`, `Drop`, `Dup`, `Swap`, `Over`.
- Gestione di 26 variabili da `a` a `z` mediante `>x`, `<x`, `+x`, `-x`.
- Interfaccia JavaFX con visualizzazione dello stack, input, feedback e gestione degli errori.
- Sorgenti dei test automatizzati in JUnit 5.

### Demo dell'applicazione

Esempio verificato manualmente a dicembre 2026: `(8+6j) / 2 = 4+3j`.

| Inserimento operatore | Conferma operatore | Risultato |
|---|---|---|
| ![Inserimento](img/01-enter-operator.png) | ![Conferma](img/02-stack-ready.png) | ![Risultato](img/03-result.png) |

La tastiera alternativa consente di accedere alle variabili e ai comandi dello stack.

<img src="img/04-variable-mode.png" alt="Modalità variabili e comandi stack" width="320">

### Documentazione

| Fase | Documento |
|---|---|
| Planning | [Pianificazione del progetto](docs/01-project-planning.pdf) |
| Requirements | [Analisi e specifica dei requisiti](docs/02-requirements-engineering.pdf) |
| Design | [Progettazione software e diagrammi UML](docs/03-software-design.pdf) |
| Implementation | [Sorgenti Java](src/main/java/gruppo17/finalcalculator/) · [Risorse UI](src/main/resources/gruppo17/finalcalculator/) |
| Testing | [Documentazione di testing](docs/04-testing-documentation.pdf) · [Sorgenti JUnit](src/test/java/gruppo17/finalcalculator/) |
| Presentazione finale | [PDF](docs/05-final-presentation.pdf) · [PPTX](docs/05-final-presentation.pptx) |

### Avvio

Aprire la cartella contenente `pom.xml` in Apache NetBeans. Il POM originale utilizza Java 8 e non dichiara dipendenze OpenJFX separate: occorre un JDK 8 con JavaFX incluso oppure configurare JavaFX. Dopo aver risolto le dipendenze Maven, eseguire il progetto e i test dall'IDE. La classe di avvio è `gruppo17.finalcalculator.ScientificCalculator`.

In alternativa, con Maven e un JDK 8 con JavaFX configurato in `JAVA_HOME`:

```bash
mvn clean test
java -cp target/classes gruppo17.finalcalculator.ScientificCalculator
```

Ambiente verificato il 1 dicembre 2026: Windows 11, Azul Zulu JDK 8 FX (8u514), Maven 3.9.11.

### Note sulla versione recuperata

Il report storico del 16/12/2023 documenta 45 test superati, senza errori, fallimenti o test saltati. Il 1 dicembre 2026 il progetto recuperato è stato ricompilato e ha superato 45 test, senza errori, fallimenti o test saltati (17 ComplexNumberTest, 18 StackCalculatorTest, 10 VarToValueTest). È stato verificato anche l’avvio della GUI e un esempio di divisione complessa. I log di crash della JVM sono stati esclusi e il percorso locale nello screenshot dei risultati è stato oscurato. Le discrepanze storiche di date, terminologia e numerazione sono state conservate. La cronologia Git originale non è presente nell'archivio.

### Team

Gruppo 17: Francesco Pio Gargiulo, Gerardo Catapano e Sara Fortunato.

Progetto accademico di gruppo; non viene attribuito individualmente l'intero lavoro. Nessuna nuova licenza open source è stata aggiunta.
