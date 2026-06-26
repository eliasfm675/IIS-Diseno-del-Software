[![Open in Visual Studio Code](https://classroom.github.com/assets/open-in-vscode-2e0aaae1b6195c2367325f4f02e2d04e9abb55f0b24a779b69b11b9e10269abc.svg)](https://classroom.github.com/online_ide?assignment_repo_id=20707088&assignment_repo_type=AssignmentRepo)
# Práctica 2: Máquina virtual / Lab 2: Virtual Machine

## Instrucciones / Instructions

### Código inicial / Starter code

El enlace a la tarea en el campus virtual os habrá llevado a una tarea de GitHub Classroom. Una vez iniciada sesión en GitHub, se os pedirá que aceptéis la tarea. En ese momento, GitHub Classroom habrá creado automáticamente un repositorio privado para cada alumno (por ejemplo, `ds-acebal-2025-26/lab-03-username`, donde `03` es el número de la sesión de prácticas correspondiente y `username` vuestro nombre de usuario en GitHub).

---

The link in the virtual campus will have taken you to a GitHub Classroom assignment. Once you are logged into GitHub, you will be asked to accept the assignment. At that point, GitHub Classroom will automatically create a private repository for each student (for example, `ds-acebal-2025-26/lab-03-username`, where `03` is the lab session number and `username` is your GitHub username).

### Clonar el repositorio / Cloning the repository locally

A continuación, clonaréis dicho repositorio en vuestra máquina. Para el ejemplo anterior:

```bash
git clone git@github.com:ds-acebal-2024-26/lab-03-username.git
cd lab-03-username
```

---

Next, clone this repository to your local machine. Using the example above:

```bash
git clone git@github.com:ds-acebal-2024-26/lab-03-username.git
cd lab-03-username
```

### Importar el proyecto / Importing the project in your IDE

Para importar el proyecto, en Visual Studio Code e IntelliJ IDEA basta con abrir la carpeta raíz del proyecto (la que contiene el fichero `pom.xml`) y el entorno lo reconocerá automáticamente como un proyecto Maven. Si utilizáis Eclipse, aseguraos de importarlo mediante la opción de __Maven__ y no la típica de Java: `File → Import → Maven → Existing Maven Projects`.

---

To import the project, in Visual Studio Code or IntelliJ IDEA you just need to open the project root folder (the one containing the `pom.xml` file), and the IDE will automatically detect it as a Maven project. If you use Eclipse, make sure to import it using the __Maven__ option, not the usual Java import: `File → Import → Maven → Existing Maven Projects`.

### Ejecutar el proyecto / Running the project

Además de las opciones habituales de vuestro entorno de desarrollo, podéis emplear las instrucciones típicas de Maven para compilar y ejecutar el proyecto (y lo mismo si hubiera pruebas unitarias):

```bash
# Compila el proyecto
mvn compile

# Ejecuta la clase principal definida en el fichero pom.xml en la extensión exec
mvn exec:java

# Ejecuta las pruebas, si las hubiera
mvn test
```

> [!NOTE]  
> Usaremos el convenio de que la clase principal se llame siempre `Main` y esté siempre en un paquete `main` directamente bajo `es.uniovi.eii.ds`, por lo que no cambiará de unas prácticas a otras.

---

Besides the usual options in your IDE, you can use the typical Maven commands to compile and run the project (and the same applies if there are unit tests):

```bash
# Compile the project
mvn compile

# Run the main class defined in the pom.xml via the exec plugin
mvn exec:java

# Run the tests, if any
mvn test
```

> [!NOTE]
> We follow the convention that the main class is always named `Main` and is located in a `main` package directly under `es.uniovi.eii.ds`. This does not change across labs.

### Entrega de la práctica / Submitting the assignment

Recordad que, salvo que se indique lo contrario, la práctica deberá entregarse antes de la siguiente clase de laboratorio. Para ello, deberéis hacer un _commit_ final y sincronizar los cambios con GitHub:

```bash
git add .
git commit -m "Final submission"
git push origin main
```

---

Remember that, unless stated otherwise, the assignment must be submitted before the next lab session. To do this, you should make a final commit and push your changes to GitHub:

```bash
git add .
git commit -m "Final submission"
git push origin main
```

## Solución / Solution

Al comienzo de la siguiente clase de prácticas, y una vez que se haya explicado en el laboratorio, podréis acceder al repositorio con la solución aquí:

➡️ <https://github.com/ds-acebal/lab-02-solution.git>

Se recomienda encarecidamente que lo clonéis en vuestra máquina y dediquéis unos minutos a compararlo con vuestra solución, antes de pasar a la siguiente práctica.

---

At the beginning of the next lab session, once it has been explained in class, you can access the solution repository here:

➡️ <https://github.com/ds-acebal/lab-02-solution.git>

It is strongly recommended that you clone it to your machine and spend a few minutes comparing it with your own solution before moving on to the next assignment.
