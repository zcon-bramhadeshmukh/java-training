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