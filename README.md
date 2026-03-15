# Java Data Structures

Implementations of core data structures in Java, from Cuesta College CIS 232 (Data Structures I) and CIS 233 (Data Structures II).

## Implementations

### ArrayList (`arraylist/`)

A generic growable array list implementing the `List<AnyType>` interface.

- Extends `AbstractCollection<AnyType>`
- Constructor accepts a `Collection` and pre-sizes to match it
- Supports standard list operations: add, remove, get, set, size
- Generic type bound: `AnyType extends Comparable<? super AnyType>`

### AVL Tree (`avl-tree/`)

A self-balancing binary search tree (AVL Tree) implementation.

- Automatic rebalancing via rotations on insert/delete
- `insert`, `remove`, `contains`, `findMin`, `findMax` operations
- `Result` wrapper class for return values
- `UnderflowException` for operations on empty trees
- O(log n) guaranteed for all operations

## Requirements

- Java 8+
- No external dependencies

## Building

```bash
javac arraylist/A1232SClo.java
javac avl-tree/A1233SCloAVL.java avl-tree/Result.java avl-tree/UnderflowException.java
```
