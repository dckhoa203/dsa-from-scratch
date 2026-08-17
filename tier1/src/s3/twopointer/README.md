# Tier 1 · Step 3: Two Pointers

Two Pointers không phải luôn là “đặt hai index”. Đây là kỹ thuật dùng pointer để khai thác **property của input** và giữ một **invariant** rõ ràng, nhờ đó tránh repeated work hoặc extra memory.

## Khi nào nên nghĩ đến Two Pointers?

| Signal | Pointer pattern | Ví dụ |
| --- | --- | --- |
| Array đã sorted, cần pair/target | Opposite direction: `left`, `right` | Two Sum II |
| So sánh phần tử đối xứng | Opposite direction | Valid Palindrome |
| Duyệt và ghi kết quả in-place | Same direction: `slow`, `fast` | Remove Duplicates, Move Zeroes |

Trước khi chọn HashMap, hãy hỏi: **Does the input have an order or structure I can exploit?**

## 1. Opposite direction — Two Sum II

Input đã sorted. Bắt đầu tại hai đầu:

- `sum < target`: tăng `left`, vì giá trị bên trái chỉ có thể tăng.
- `sum > target`: giảm `right`, vì giá trị bên phải chỉ có thể giảm.
- `sum == target`: tìm được đáp án.

```text
[2, 7, 11, 15], target = 9
 L           R     2 + 15 > 9 → R--
 L       R         2 + 11 > 9 → R--
 L   R             2 + 7 = 9  → found
```

Vì array sorted, việc di chuyển một đầu loại bỏ được một nhóm pair không thể là đáp án. Đó là lý do thuật toán không bỏ sót cặp hợp lệ.

| Approach | Time | Space |
| --- | --- | --- |
| Check every pair | `O(n²)` | `O(1)` |
| HashMap trên unsorted input | `O(n)` average | `O(n)` |
| Two Pointers trên sorted input | `O(n)` | `O(1)` |

> Two Sum II yêu cầu **1-based indexes**. Các class của bài này tuân theo contract đó.

- [Bài học và code Two Sum II](twosum/README.md)

## 2. Same direction — Read/Write pointers

Ở các bài in-place, hai pointer không đại diện cho hai candidate cần ghép. Chúng có vai trò khác nhau:

- `fast` / `read`: khám phá từng phần tử.
- `slow` / `write`: vị trí tiếp theo để ghi dữ liệu hợp lệ, hoặc ranh giới của vùng hợp lệ.

### Remove Duplicates from Sorted Array

Invariant: `nums[0..slow]` luôn là prefix gồm các giá trị unique đã xử lý.

Khi `nums[fast] != nums[slow]`, ta tìm được unique value mới: tăng `slow` rồi copy value đó vào `nums[slow]`. Kết quả phải trả về là **độ dài**, tức `slow + 1`, không phải index `slow`.

- [Bài học và code Remove Duplicates](removeduplicatesfromsortedarray/README.md)

### Move Zeroes

Invariant: trước `slow` là các non-zero đã giữ đúng thứ tự. `fast` duyệt toàn bộ array.

| Approach | Time | Space |
| --- | --- | --- |
| Extra array | `O(n)` | `O(n)` |
| Shift on every zero | `O(n²)` | `O(1)` |
| In-place write hoặc swap | `O(n)` | `O(1)` |

- [Bài học và code Move Zeroes](movezero/README.md)

## 3. Symmetric pointers — Valid Palindrome

So sánh hai đầu string. Với contract của bài Valid Palindrome, bỏ qua non-alphanumeric characters và không phân biệt hoa/thường.

- [Bài học và code Valid Palindrome](validpalindrome/README.md)

## Learning trace

Mỗi class có hai method:

- Method chính: solution gọn, phù hợp khi luyện interview.
- `WithTrace(...)`: in `System.out.println` để thấy pointer, invariant và quyết định di chuyển.

Hãy chạy trace trước, rồi tự trả lời: **What does each pointer mean, and why is it safe to move it?**

## Interview explanation · English practice

### Sorted pair sum

> “Because the array is sorted, moving the left pointer increases the sum and moving the right pointer decreases it. Each move discards pairs that cannot reach the target, so the scan is linear and uses constant extra space.”

### In-place read/write

> “The fast pointer reads every element, while the slow pointer marks the next position for valid data. The invariant is that the prefix before slow contains the accepted result.”

### Palindrome

> “I compare symmetric characters from both ends. After skipping non-alphanumeric characters, a mismatch means the string cannot be a palindrome.”

Key phrases:

- **discard pairs**: loại bỏ các cặp không thể là đáp án.
- **constant extra space**: bộ nhớ phụ `O(1)`.
- **marks the next position**: đánh dấu vị trí ghi tiếp theo.
- **accepted result / valid prefix**: phần kết quả hợp lệ đã được xây dựng.
- **mismatch**: không khớp.

## Rule mang sang bài tiếp theo

1. Input có sorted, symmetric, contiguous hay structure nào có thể khai thác không?
2. Hai pointer đang có vai trò gì: hai đầu, read/write hay window boundary?
3. Invariant nào phải đúng sau mỗi vòng lặp?
4. Khi di chuyển pointer, mình đang loại bỏ candidate nào — và tại sao điều đó an toàn?
