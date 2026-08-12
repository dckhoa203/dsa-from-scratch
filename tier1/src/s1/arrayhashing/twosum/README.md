# Tier 1 · Step 1: Array + Hashing — Two Sum

Mục tiêu của bài đầu tiên không phải nhớ “Two Sum dùng HashMap”, mà là xây phản xạ: **khi brute force scan lại dữ liệu để tìm thông tin đã gặp, hãy nghĩ đến HashMap / HashSet.**

## Bài toán

Với `nums = [2, 7, 11, 15]` và `target = 9`, trả về hai index sao cho `nums[i] + nums[j] = target`: `[0, 1]`.

## Approach evolution

### 1. Naive: kiểm tra mọi cặp

Với mỗi `nums[i]`, thử mọi phần tử phía sau. Cách này đúng và là baseline tốt để reasoning tiếp.

```java
for (int i = 0; i < nums.length; i++) {
    for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] + nums[j] == target) {
            return new int[]{i, j};
        }
    }
}
return new int[]{-1, -1};
```

- Time: `O(n²)` do nested search.
- Space: `O(1)`.

Brute force không phải lời giải tệ; nó chỉ cho thấy rõ bottleneck là loop tìm kiếm thứ hai.

### 2. Observation: ta thực sự tìm complement

Với `current = 2`, ta không cần “tìm mọi cặp”; ta chỉ cần biết `target - current = 7` có tồn tại hay không.

Việc scan array (`O(n)`) cho mỗi phần tử tạo ra `O(n²)`. Vậy câu hỏi tối ưu là: **có thể lookup complement gần `O(1)` không?**

### 3. Optimization: nhớ value và index

`HashSet` đủ để kiểm tra sự tồn tại, nhưng bài toán cần index. Vì vậy dùng `Map<Integer, Integer>` với mapping `value → index`.

```text
[2, 7, 11, 15], target = 9

i = 0: need 7; map chưa có → lưu 2 → 0
i = 1: need 2; map có 2 → 0       → trả về [0, 1]
```

Xem implementation:

- [Naive approach](TwoSumNaiveApproach.java)
- [Optimal solution](TwoSumOptimalSolution.java)

### 4. Complexity và trade-off

| Approach | Time | Space | Đánh đổi |
| --- | --- | --- | --- |
| Brute force | `O(n²)` | `O(1)` | Không dùng thêm bộ nhớ nhưng search lặp lại. |
| HashMap | `O(n)` average | `O(n)` | Dùng bộ nhớ để loại bỏ repeated lookup. |

`HashMap` biến search từ array scan `O(n)` thành hash lookup trung bình `O(1)`. Đây là một trade-off xuất hiện rất nhiều trong coding interview.

## Recognition pattern

Đừng chỉ ghi nhớ `Two Sum = HashMap`. Hãy nghĩ Hashing khi gặp các tín hiệu:

- “Đã thấy `X` trước đây chưa?” / “`X` có tồn tại không?” → `HashSet`.
- Cần đếm số lần xuất hiện → `Map<Value, Count>`.
- Cần vị trí xuất hiện → `Map<Value, Index>`.
- Cần ánh xạ key sang value → `HashMap<Key, Value>`.

Mental model:

```text
Repeated scanning/searching?
        ↓
Can previous information be remembered?
        ↓
HashSet / HashMap
        ↓
Trade space for time
```

## Cách nói trong interview

> “The straightforward approach checks every pair in O(n²). For each number, I only need to know whether its complement has appeared before, so I store previous values and indexes in a hash map. This reduces the time to O(n), with O(n) extra space.”

Interviewer quan tâm đến khả năng bạn xác định bottleneck, tìm observation, chọn data structure và phân tích trade-off — không chỉ biết `HashMap.containsKey()`.

Tiếp theo: Hashing pattern — phân biệt `Set`, `Map` và frequency map trước khi sang Two Pointers.
