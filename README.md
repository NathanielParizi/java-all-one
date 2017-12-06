# All O(1) Data Structure in Java

AllOne counts occurrences of nonempty string keys. Incrementing a new key starts its count at one. Decrementing a key at one removes it. Decrementing an absent key has no effect. Minimum and maximum queries return any key tied at the requested extreme, or the empty string when there are no keys.

A hash map locates the current frequency bucket for each key. A doubly linked list keeps the nonempty buckets in increasing count order. Since an update changes a count by exactly one, its destination bucket either already sits next to the old bucket or can be inserted there. Remove the old bucket if its last key leaves.

The first bucket holds the least frequent keys and the last holds the most frequent. Each bucket uses a LinkedHashSet so a query can read its first key directly.

## Big O complexity

| Operation | Time |
| --- | --- |
| inc, dec | O(1) expected amortized |
| getMinKey, getMaxKey | O(1) worst case |

The update bounds assume bounded-length keys and standard hash-table behavior. With n distinct live keys, the structure stores O(n + 1) logical entries and buckets. Java hash tables can retain capacity after removals.

## Run

```sh
javac AllOne.java
java AllOne
```

The example increments apple twice and pear once. Decrementing pear removes it and leaves apple as the only key.

```text
pear
apple
apple
```
