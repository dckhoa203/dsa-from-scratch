# HashMap · Two Sum

Contains Duplicate chỉ hỏi: “đã thấy `x` chưa?” → `HashSet`.

Two Sum hỏi: “đã thấy `target - current` chưa, và nó ở index nào?” → `Map<Integer, Integer>` với mapping `value → index`.

```text
current = 7, target = 9
need = 2
seen = {2 → 0}
→ answer = [0, 1]
```

Time: `O(n)` average. Space: `O(n)`.

[TwoSumHashMap.java](TwoSumHashMap.java) có `twoSum(...)` cho interview và `twoSumWithTrace(...)` cho lúc học.
