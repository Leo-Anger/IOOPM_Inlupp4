# Building and Running the Tests

This project uses `make` and JDK.

## Requirements

- JDK
- Make

Run the following commands from the project's root directory.

To compile all files:

```bash
make all
```

To run the main calculator executable:

```bash
make run
```

To compile only the test executable and dependencies:

```bash
make test
```

To run the test executable:

```bash
make testrun
```

To remove compiled object files and the test executable:

```bash
make clean
```


# Assumptions
- The user knows the syntax of the calculator and how it should be used.
- The user physically can input the correct letters, as opposed to using an inernational layout. 

# Project Overview

This assignment implements a console-based calculator and related classes. The calculator can handle arithmetic and assignment and evaluation of variables. The /ast folder holds all classes that handle calculation. The /parser folder handles the interpretation of input strings. The Calculator.java file holds the main driver loop and handles user interaction and error handling.  

# Design Decisions
- Error handling is handled by the main function/driver loop. All auxillary methods throw exceptions that need to be handled later.
- We opted for evaulation being handled in the operation classes. While structures and logic is handled in the parent classes such as symbolic expression and Unary.
- Everything is handled as a SymbolicExpression and is grouped further into abstract subclasses that denote whether they are numbers/variables, functions that take either one or two inputs, or a command.
- To add structure to our toString functions, we use the priority number in the classes. Which range from 60 -> -10. Where 0 is baseline.
