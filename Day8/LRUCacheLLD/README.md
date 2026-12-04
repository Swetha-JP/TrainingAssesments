# LRU Cache – Low-Level Design (Java)

A runnable Java implementation of an LRU (Least Recently Used) Cache using a HashMap and a Doubly Linked List.

## Features
- `get(key)` returns a value and marks the key as most recently used.
- `put(key, value)` inserts or updates an entry.
- Evicts the least recently used entry when capacity is exceeded.
- O(1) average-time `get` and `put`.
- Validates capacity and handles cache misses and updates.
- No external dependencies; Java 8 or later.

## Run

```bash
javac -d out src/main/java/lru/*.java
java -cp out lru.Main
```

## Classes
- `LRUCache`: public cache API and coordination.
- `DoublyLinkedList`: tracks usage order (most recent at front).
- `Node`: stores key, value, and previous/next references.
- `Main`: runnable demonstration.

## Data structures
- `HashMap<Integer, Node>` provides O(1) average lookup.
- Doubly linked list provides O(1) node removal and insertion.

## Example (capacity = 2)

```text
put(1, 10)  -> [1:10]
put(2, 20)  -> [2:20 -> 1:10]
get(1)      -> returns 10; [1:10 -> 2:20]
put(3, 30)  -> evicts key 2; [3:30 -> 1:10]
get(2)      -> returns -1 (not found)
```

The example uses `-1` as the cache-miss result. Choose a nullable or Optional-based API if `-1` can be a valid stored value in your application.
