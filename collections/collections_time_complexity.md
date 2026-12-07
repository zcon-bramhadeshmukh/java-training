# Java Collections Time Complexity Reference

A quick reference guide for **10 core Java data structures** across four primary operations (**Put / Add**, **Get**, **Remove**, and **Contains**), detailing **Best**, **Average**, and **Worst** time complexities.

## Time Complexity Matrix

| Data Structure | Put / Add (`put`, `add`, `offer`) | Get (`get`, `peek`) | Remove (`remove`, `poll`) | Contains (`contains`, `containsKey`) |
| :--- | :--- | :--- | :--- | :--- |
| **LinkedList** | **Best:** $O(1)$ *(ends/iterator)*<br>**Avg:** $O(n)$ *(by index)* / $O(1)$ *(ends)*<br>**Worst:** $O(n)$ | **Best:** $O(1)$ *(ends)*<br>**Avg:** $O(n)$ *(by index)*<br>**Worst:** $O(n)$ | **Best:** $O(1)$ *(ends/iterator)*<br>**Avg:** $O(n)$ *(by index/value)*<br>**Worst:** $O(n)$ | **Best:** $O(1)$ *(at head/tail)*<br>**Avg:** $O(n)$<br>**Worst:** $O(n)$ |
| **ArrayList** | **Best:** $O(1)$ *(at end)*<br>**Avg:** $O(1)$ *(amortized end)* / $O(n)$ *(index)*<br>**Worst:** $O(n)$ *(resize or middle shift)* | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(1)$ | **Best:** $O(1)$ *(at end)*<br>**Avg:** $O(n)$ *(by index/value)*<br>**Worst:** $O(n)$ | **Best:** $O(1)$ *(at index 0)*<br>**Avg:** $O(n)$<br>**Worst:** $O(n)$ |
| **HashSet** | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(Java 8+ tree bin)* / $O(n)$ *(resize/uncomparable)* | *N/A* (no index/key `get`; iterate or `contains`) | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ |
| **LinkedHashSet** | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ *(resize/uncomparable)* | *N/A* (no index/key `get`; iterate or `contains`) | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ |
| **TreeSet** | **Best:** $O(1)$ *(root match)* / $O(\log n)$<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ | **Best:** $O(\log n)$ *(min/max/nav)*<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ | **Best:** $O(\log n)$<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ | **Best:** $O(1)$ *(at root)*<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ |
| **HashMap** | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(Java 8+ tree bin)* / $O(n)$ *(resize/uncomparable)* | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ |
| **LinkedHashMap** | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(Java 8+ tree bin)* / $O(n)$ *(resize/uncomparable)* | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ | **Best:** $O(1)$<br>**Avg:** $O(1)$<br>**Worst:** $O(\log n)$ *(tree bin)* / $O(n)$ |
| **TreeMap** | **Best:** $O(1)$ *(root match)* / $O(\log n)$<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ | **Best:** $O(1)$ *(at root)*<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ | **Best:** $O(\log n)$<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ | **Best:** $O(1)$ *(at root)*<br>**Avg:** $O(\log n)$<br>**Worst:** $O(\log n)$ |
| **ArrayDeque** | **Best:** $O(1)$ *(front/back)*<br>**Avg:** $O(1)$ *(amortized)*<br>**Worst:** $O(n)$ *(internal array resize)* | **Best:** $O(1)$ *(front/back)*<br>**Avg:** $O(1)$<br>**Worst:** $O(1)$ | **Best:** $O(1)$ *(front/back)*<br>**Avg:** $O(1)$<br>**Worst:** $O(1)$ | **Best:** $O(1)$ *(at head/tail)*<br>**Avg:** $O(n)$<br>**Worst:** $O(n)$ |
| **PriorityQueue** | **Best:** $O(1)$ *(no sift-up needed)*<br>**Avg:** $O(\log n)$<br>**Worst:** $O(n)$ *(array resize)* / $O(\log n)$ *(heapify)* | **Best:** $O(1)$ *(head `peek`)*<br>**Avg:** $O(1)$<br>**Worst:** $O(1)$ | **Best:** $O(\log n)$ *(head `poll`)*<br>**Avg:** $O(\log n)$ *(head)* / $O(n)$ *(arbitrary)*<br>**Worst:** $O(n)$ | **Best:** $O(1)$ *(at head)*<br>**Avg:** $O(n)$<br>**Worst:** $O(n)$ |

## Key Behavioral Notes

* **Hash-Based Worst Cases (`HashMap`, `LinkedHashMap`, `HashSet`, `LinkedHashSet`):** In Java 8+, when a single bucket accumulates too many collisions (threshold = 8, minimum table capacity = 64), the bucket converts from a linked list into a balanced Red-Black Tree (`TreeNode`), improving worst-case lookup/insert/delete from $O(n)$ to $O(\log n)$ (assuming keys are `Comparable`, otherwise $O(n)$). Table resizing itself still takes $O(n)$ when capacity threshold is crossed.
* **Get vs. Contains:** `List` and `Deque` retrieve by index or ends (`get(i)`, `peekFirst()`), `Map` retrieves a value by key (`get(key)`), while `Set` has no `get()` method (you iterate or check `contains()`). Note that `containsValue(val)` on maps is $O(n)$ across best/avg/worst cases (except $O(1)$ best if the first entry checked matches).
* **LinkedList vs. ArrayDeque:** `LinkedList` performs in $O(1)$ at the ends or with an active `ListIterator`, but finding an arbitrary index or element takes $O(n)$. `ArrayDeque` achieves $O(1)$ amortized at both ends with lower memory overhead.
* **PriorityQueue:** `peek()` accesses the highest-priority head in $O(1)$, `add()`/`offer()` and `poll()` (head removal) run in $O(\log n)$, while `contains(x)` and `remove(x)` (arbitrary element) require an $O(n)$ scan.

## Operation Speed Rankings (Fastest to Slowest Typical Case)

Structures in the same asymptotic tier are grouped with `=` or ordered by typical practical/structural advantage (`>`).

* **Put / Add:** `HashMap = LinkedHashMap = HashSet = LinkedHashSet = ArrayDeque > ArrayList > LinkedList > TreeMap = TreeSet = PriorityQueue`

* **Get:** `ArrayList = HashMap = LinkedHashMap = ArrayDeque = PriorityQueue > TreeMap = TreeSet > LinkedList` *(Note: `HashSet` and `LinkedHashSet` do not support index/key `get`)*

* **Remove:** `HashMap = LinkedHashMap = HashSet = LinkedHashSet = ArrayDeque > LinkedList > ArrayList > TreeMap = TreeSet > PriorityQueue`

* **Contains:** `HashMap = LinkedHashMap = HashSet = LinkedHashSet > TreeMap = TreeSet > ArrayList = ArrayDeque = PriorityQueue = LinkedList`

## Internal Working by Collection

### LinkedList

* **`add(element)` / `offer(element)`:** Creates a new `Node` and updates `first`/`last` pointers for end insertion, or rewrites `previous`/`next` pointers for `add(index, element)` after traversing from the nearer end.
* **`get(index)`:** Traverses forward from `first` or backward from `last` until the requested position is reached.
* **`remove(index)` / `remove(element)`:** Traverses to find the index or element, then unlinking means updating the previous and next node pointers. Removing an end element can be $O(1)$; arbitrary removal requires traversal.
* **`contains(element)`:** Performs a linear scan and uses `equals()` to compare nodes until a match is found.

### ArrayList

* **`add(element)` / `add(index, element)`:** Appends to the backing array in $O(1)$ amortized time. If full, a larger array is allocated and existing elements are copied. Adding at an index shifts later elements one position to the right.
* **`get(index)`:** Calculates the backing-array offset and reads `elementData[index]` directly.
* **`remove(index)` / `remove(element)`:** Removes a value or finds it with a linear scan, then shifts later elements left. The last slot is cleared for garbage collection. Removal at the end is fastest.
* **`contains(element)`:** Searches the backing array from left to right and uses `equals()` (or `==` for `null`), so finding the first item is fastest and an absent item is $O(n)$.

### HashSet

* **`add(element)`:** Computes `hashCode()`, spreads the hash, and locates a table bucket. It stores the element in a linked list in that bucket, converting the bucket to a Red-Black Tree after enough collisions when the table conditions are met.
* **Get:** There is no `get()` operation. Elements are read through iteration or obtained with `contains()`.
* **`remove(element)`:** Hashes to the bucket and searches for an equal element to unlink or remove from the tree bin.
* **`contains(element)`:** Hashes first, searches only the target bucket, and uses `equals()` to confirm a match. Hashing therefore avoids a full collection scan under normal conditions.

### LinkedHashSet

* **`add(element)`:** Uses the same hash-bucket storage as `HashSet`, then also links the new element to the previous/next entry to preserve insertion order.
* **Get:** Iteration is the only lookup mechanism; there is no index/key-based `get()` method.
* **`remove(element)`:** Removes the element from its hash bucket and separately unlinks it from the doubly linked iteration chain.
* **`contains(element)`:** Hashes to the corresponding bucket and compares entries with `equals()`.

### TreeSet

* **`add(element)`:** Treats the set as a red-black tree and follows left/right child pointers according to the element's natural or supplied `Comparator`. The tree is rebalanced and recolored after insertion.
* **Get / navigation:** `first()`, `last()`, `lower()`, `higher()`, `floor()`, and `ceiling()` walk the tree. `iterator()` walks nodes in sorted order.
* **`remove(element)`:** Searches by natural/comparator ordering, then replaces and rebalances the red-black tree to remove the node.
* **`contains(element)`:** Starts at the root and chooses the left or right branch using natural/comparator ordering until it finds or misses the key.

### HashMap

* **`put(key, value)`:** Computes the key hash, spreads it, and chooses a table bucket. The entry is inserted in the bucket; if the key is already equal, its value is replaced. A bucket may become a Red-Black Tree after a collision threshold is reached.
* **`get(key)`:** Computes the bucket from the key hash, then compares key references/`equals()` within the bucket (or tree) and returns the associated value.
* **`remove(key)`:** Finds the matching entry in the target bucket and unlinks it, including removal of a node from a tree bin when applicable.
* **`containsKey(key)`:** Hashes and searches the corresponding bucket for an equal key. `containsValue(value)` is unrelated: it may require a linear scan across the table entries.

### LinkedHashMap

* **`put(key, value)`:** Performs the hash-table insertion/replacement operation from `HashMap`, then creates or updates an entry in its insertion or access-order doubly linked list. In access-order mode, `get()` or `put()` may move the entry to the most-recent end.
* **`get(key)`:** Looks up the key in the hash buckets, then optionally updates the access-order link position before returning the value.
* **`remove(key)`:** Removes the entry from the hash structure and also unlinks it from the iteration/doubly linked list.
* **`containsKey(key)`:** Hashes and searches the bucket for an equal key. Iteration order is maintained separately and does not improve hash lookup.

### TreeMap

* **`put(key, value)`:** Creates or finds a key node in a red-black tree and follows left/right branches according to the key's natural or supplied `Comparator`. Existing equal keys replace their values; new nodes trigger rebalancing.
* **`get(key)`:** Starts at the root and compares the key with each node, moving left or right until it finds or misses the key.
* **`remove(key)`:** Finds the key node and removes/replaces it while preserving the red-black tree properties through rotations and recoloring.
* **`containsKey(key)`:** Searches the sorted red-black tree. `firstKey()` / `lastKey()` return the extreme nodes, while navigation methods walk the tree with predecessor/successor logic.

### ArrayDeque

* **`add/offer(element)`, `addFirst` / `addLast`:** Stores the element in a circular backing array immediately before or after `head`/`tail`, updating indexes with modulo-like masking. The array grows and is copied with elements realigned if capacity is insufficient.
* **`peek()` / `peekFirst()` / `peekLast()` / `get`-style access:** Reads the element at the front or rear index without removing or modifying it.
* **`remove()` / `poll()` / `removeFirst()` / `removeLast()`:** Reads the end element and advances or moves the corresponding end index, then clears the removed array slot.
* **`contains(element)`:** Because no index lookup is provided by name, it scans circularly from `head` through the deque length and uses `equals()` for comparison.

### PriorityQueue

* **`add(element)` / `offer(element)`:** Inserts the element in the next backing-array slot, then sifts upward by repeatedly comparing it with its heap parent and swapping to restore heap order.
* **`peek()`:** Returns the array's root at index `0`, because this is the highest-priority/minimum element, and does not change the heap.
* **`poll()` / `remove(element)`:** `poll()` replaces the root with the last element and sifts it downward. Removing an arbitrary element first linearly searches for it, replaces/removes that slot, and then sifts up or down as needed.
* **`contains(element)`:** Performs an unordered linear array scan and uses `equals()`; there is no key, index, or sorted-search shortcut.