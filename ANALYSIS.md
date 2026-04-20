# Task 2 Analysis

1. Cause of ConcurrentModificationException:
It occurs when a collection is modified (add/remove) while it is being iterated using an iterator or enhanced for-loop.

2. Likely issue:
Removing elements directly from a list inside a for-each loop.

3. Fix:
Use an iterator and call iterator.remove() instead of modifying the list directly.
