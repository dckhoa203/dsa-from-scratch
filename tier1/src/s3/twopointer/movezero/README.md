# Move Zeroes

Di chuyển tất cả số `0` về cuối array **in-place**, vẫn giữ relative order của non-zero values.

Ví dụ: `[0, 1, 0, 3, 12]` → `[1, 3, 12, 0, 0]`.

## 1. Naive — extra array

Tạo result array, copy non-zero values theo thứ tự; phần còn lại mặc định là `0`, sau đó copy result về input.

- Time: `O(n)`
- Space: `O(n)`

[Code: MoveZerosNaiveApproach.java](MoveZerosNaiveApproach.java)

## 2. Better attempt — shift when gặp zero

Mỗi lần gặp zero, shift tất cả phần tử phía sau sang trái và đặt zero ở cuối.

- Time: `O(n²)` worst case
- Space: `O(1)`

Cách này tiết kiệm memory nhưng repeated shifting làm time xấu hơn. Đây là bài học trade-off, không phải solution nên chọn.

[Code: MoveZeroShiftRight.java](MoveZeroShiftRight.java)

## 3. Optimal — read/write pointers

- `fast` duyệt toàn bộ array.
- `slow` là vị trí tiếp theo cho một non-zero value.
- Ghi mọi non-zero vào `nums[slow]`, rồi fill phần còn lại bằng zero.

**Invariant:** `nums[0..slow-1]` luôn là các non-zero values đã gặp, theo đúng thứ tự.

- Time: `O(n)`
- Space: `O(1)`

[Code: MoveZeroCollectNonZeroThenFillZero.java](MoveZeroCollectNonZeroThenFillZero.java)

## Alternative optimal — swap

Khi `fast` gặp non-zero, swap nó với `nums[slow]`, rồi tăng `slow`. Complexity vẫn là `O(n)` time và `O(1)` space.

[Code: MoveZeroSwapBySlowFastPointer.java](MoveZeroSwapBySlowFastPointer.java)

## Interview explanation

> “I use fast to scan the array and slow to track the next non-zero position. Every non-zero is written or swapped into the slow position, so the prefix stays stable. After the scan, the remaining positions are zeros. This is O(n) time and O(1) extra space.”

Chạy các method `moveZerosWithTrace(...)` để so sánh từng approach.
