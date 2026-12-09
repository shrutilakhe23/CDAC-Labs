# CDAC Labs

A collection of programming exercises and learning notes from my CDAC journey. This repository is used for practice, revision, and tracking progress across programming fundamentals and problem-solving.

## Languages and areas

- **Java** — programming fundamentals, control flow, loops, arrays, methods, and problem-solving.
- **C++** — laboratory exercises retained in the root-level ZIP archives.
- **Data Structures and Algorithms** — a topic-wise Java practice roadmap in the `DSA/` directory.

## Repository structure

```text
CDAC-Labs/
├── DSA/
│   └── README.md
├── Lab1/
├── Lab2/
├── Lab3/
├── Lab4/
├── Cpp Lab1.zip
├── Cpp Lab2.zip
├── Cpp Lab3.zip
├── .gitignore
└── README.md
```

## Topics covered in the current Java labs

- Variables, data types, and operators
- Conditional statements and switch
- Loops and nested loops
- Arrays and basic searching
- Methods and menu-driven programs
- Pattern printing

See [DSA/README.md](DSA/README.md) for the separate problem-solving roadmap and the format used to document DSA solutions.

## Run a Java program

1. Install a JDK (Java 17 or a compatible version).
2. Open a terminal in the folder containing the source file.
3. Compile the program using `javac`.
4. Run the class using `java`.

Example:

```bash
cd Lab4
javac Factorial.java
java Factorial
```

The source filename must match the public class name. Some existing lab exercises use package-private classes.

## Repository maintenance

- Keep source code (`.java`) in version control.
- Do not commit generated Java bytecode (`.class`) or IDE/build output.
- Add problem statements, sample runs, edge cases, and complexity analysis to DSA solutions as they are implemented.
- Keep project-specific setup instructions in each project's own README.

## Scope

This is a learning repository, not a production application. The exercises reflect ongoing study and will be refined as concepts are practised and reviewed.
