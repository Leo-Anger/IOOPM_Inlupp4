# Ticket 1: AST Unit Tests

## Atoms
- [x] ConstantTests
  - Already written — verify that all tests pass.
- [x] VariableTests
  - getidentifier(), isVariable(), assigned and unassigned variables.
- [x] NamedConstantTests
  - Name, numerical value and evaluation.

## Binary operations
- [x] AdditionTests
  - 5 + 2 = 7, symbolic addition.
- [x] SubtractionTests
  - 5 − 2 = 3, operand order and parentheses.
- [x] MultiplicationTests
  - 5 × 2 = 10, operator precedence.
- [x] DivisionTests
  - 10 / 2 = 5, nested division and division by zero.
- [ ] AssignmentTests
  - Environment updates, reassignment and illegal assignments.

## Unary operations
- [ ] NegationTests
  - Negating constants, variables and expressions.
- [ ] SinTests
  - sin(π/2) = 1.
- [ ] CosTests
  - cos(0) = 1.
- [ ] ExpTests
  - exp(0) = 1.
- [ ] LogTests
  - log(1) = 0, invalid mathematical inputs.

## Commands
- [ ] QuitTests
  - Singleton, isCommand(), evaluation exception.
- [ ] VarsTests
  - Singleton, isCommand(), evaluation exception.
- [ ] ClearTests
  - Singleton, isCommand(), evaluation exception.
