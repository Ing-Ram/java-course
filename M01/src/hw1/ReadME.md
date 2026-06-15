# Java Class Design Rubric

## Inheritance Relationship — 10 points
Include at least one parent class and at least three child/grandchild classes that form an "is-a" relationship. Classes can be concrete or abstract.

---

## Class Design — 55 points

Each class must contain the following (directly OR inherited from a parent):

| Requirement | Points |
|---|---|
| Instance data variables | 10 |
| Constructor(s) | 10 |
| Getters and setters | 10 |
| Overridden `toString` method | 10 |
| Overridden `equals` method | 15 |

> **+5 Extra Credit:** Use pattern-matching `instanceof` in your `equals` method!
> Example: `if (obj instanceof EntryAlarm other) { ... }`

---

## Methods — 10 points

Your classes must have a total of at least **three class-specific methods**. Requirements:

- Must represent functionality of objects — some action or behavior the object takes or that is taken on the object
- Getters and setters do **not** count
- Must be **instance methods** (cannot be `static`)
- Must have three methods **total across all classes** — not required to have three in each class
- Simple `println` implementations are acceptable

---

## Driver Program — 15 points

Write a driver program to demonstrate your classes:

- Create an **array or list** using the parent class as the declared type
- Fill with several different child objects
- Invoke **at least two methods** on the objects
  - If the method exists only in the child class, use `instanceof` and a downcast

---

## Style — 10 points

- Follow [Java coding conventions](https://www.youtube.com/watch?v=va7zNueA9N0&list=PL5igFWijWBo1D0f-cJHH6jIJujtogqM_D&index=16)
- Follow general best practices of object-oriented design, encapsulation, and inheritance
- Properly format and indent code
- Follow naming conventions for variables, classes, and methods
- Reduce duplicated code

---

## Score Summary

| Criterion | Points |
|---|---|
| Inheritance Relationship | 10 |
| Instance Data Variables | 10 |
| Constructor(s) | 10 |
| Getters and Setters | 10 |
| `toString` Override | 10 |
| `equals` Override | 15 |
| Methods (3 instance) | 10 |
| Driver Program | 15 |
| Style | 10 |
| **Total** | **100** |
| Extra Credit (`instanceof` pattern matching) | +5 |