# LRU Cache – Low-Level Design (Java)

A GitHub-ready implementation of a **Least Recently Used (LRU) Cache** using Java, object-oriented design, a HashMap, and a Doubly Linked List.

## 1. What is an LRU Cache?

An LRU Cache stores a limited number of key-value pairs. When the cache is full and a new item is added, it removes the item that has not been used for the longest time.

Example with capacity `2`:

1. `put(1, "A")` → cache contains `1`
2. `put(2, "B")` → cache contains `2, 1` (most recent first)
3. `get(1)` → key `1` becomes most recently used: `1, 2`
4. `put(3, "C")` → key `2` is evicted: `3, 1`

## 2. Project versions

### Basic implementation
Package: `com.example.lru.basic`

- Generic key and value types.
- HashMap for key-to-node lookup.
- Doubly Linked List for usage order.
- `get`, `put`, `size`, `containsKey`, `capacity`, and `clear`.
- Not thread-safe.

### Advanced implementation
Class: `com.example.lru.advanced.AdvancedLRUCache`

Includes the basic LRU behavior plus:
- Thread-safe public operations using `synchronized`.
- Hit, miss, and eviction counters.
- Hit-rate calculation.
- Statistics reset when `clear()` is called.

## 3. LLD / class design

```text
                  +----------------------+
                  |       LRUCache       |
                  |----------------------|
                  | capacity             |
                  | HashMap<K, Node>     |
                  | DoublyLinkedList     |
                  |----------------------|
                  | get(key)             |
                  | put(key, value)      |
                  | size()               |
                  | clear()              |
                  +----------+-----------+
                             |
                 uses        |        uses
             +---------------+----------------+
             |                                |
+------------v-----------+        +-----------v-----------+
|       HashMap           |        |   DoublyLinkedList    |
| key -> Node reference   |        | MRU <-> ... <-> LRU   |
+-------------------------+        +-----------------------+
```

The basic list uses two sentinel nodes (`head` and `tail`). The first real node after `head` is the most recently used (MRU); the last real node before `tail` is the least recently used (LRU).

## 4. Why use both data structures?

- **HashMap:** Finds a node by key in O(1) average time.
- **Doubly Linked List:** Moves a node and removes the least recently used node in O(1) time.
- Together, they allow both `get` and `put` to run in O(1) average time.

## 5. Complexity analysis

| Operation | Average time |
|---|---:|
| `get(key)` | O(1) |
| `put(key, value)` | O(1) |
| `containsKey(key)` | O(1) |
| `size()` | O(1) |
| Eviction | O(1) |

Space complexity: **O(capacity)**.

HashMap operations are O(1) on average, not an absolute worst-case guarantee.

## 6. Requirements

- Java 17 or later
- Maven 3.8 or later

Check your setup:

```bash
java -version
mvn -version
```

## 7. Run the project

From the project root:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.lru.Main"
```

If the Maven exec plugin is not configured locally, run `com.example.lru.Main` directly from IntelliJ or VS Code after importing the Maven project.

## 8. Run unit tests

```bash
mvn test
```

Tests cover:
- Successful lookup and cache miss.
- Least recently used eviction.
- Updating an existing key.
- Invalid capacity and null key validation.
- Clear operation.
- Advanced cache statistics.

## 9. Example output

```text
=== Basic LRU Cache ===
get(1): One
get(2): Not found
get(3): Three

=== Advanced LRU Cache ===
Size: 2
Hits: 2
Misses: 1
Evictions: 1
Hit rate: 66.67%
```

## 10. GitHub upload

Create a new empty GitHub repository named `LRU-Cache-LLD`. Do not initialize it with a README if you already have this local README.

Open a terminal in this project folder and run:

```bash
git init
git add .
git commit -m "Implement LRU Cache using LLD in Java"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/LRU-Cache-LLD.git
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

For later updates:

```bash
git add .
git commit -m "Add tests or improve LRU cache"
git push
```

## 11. Interview explanation

**What is LRU?**  
LRU means Least Recently Used. When the cache reaches its capacity, it removes the entry that has not been accessed for the longest time.

**Why HashMap and Doubly Linked List?**  
The HashMap provides fast lookup, while the Doubly Linked List maintains usage order and supports O(1) removal and movement.

**What happens during get?**  
If the key exists, the node is moved to the front because it has just been used. Otherwise, the cache returns an empty result.

**What happens during put?**  
If the key exists, its value is updated and it becomes most recently used. Otherwise, a new node is added to the front. If capacity is exceeded, the tail node is removed.

**What is the difference between basic and advanced?**  
The advanced implementation synchronizes public operations and exposes cache hit, miss, eviction, and hit-rate statistics.

## 12. Possible future improvements

- Time-based expiration (TTL).
- Configurable eviction policies.
- Maximum memory/weight-based capacity.
- Metrics integration.
- Benchmarking under concurrent workloads.

---

**Learning note:** This project implements the LRU algorithm manually for LLD practice. Java's built-in `LinkedHashMap` can also implement LRU behavior, but it is intentionally not used here so the HashMap + Doubly Linked List design is visible.
