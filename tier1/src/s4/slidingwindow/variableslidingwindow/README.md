# Variable-Size Sliding Window · Minimum Size Subarray Sum

Tìm độ dài nhỏ nhất của subarray liên tiếp có tổng ít nhất `target`.

Ví dụ: `nums = [2, 3, 1, 2, 4, 3]`, `target = 7` → `2`, từ `[4, 3]`.

## Ý tưởng

`right` luôn mở rộng window. Ngay khi `windowSum >= target`, window đã hợp lệ; dịch `left` sang phải liên tục để giữ lại window hợp lệ ngắn nhất cho `right` hiện tại.

```text
expand right → window hợp lệ → record length → shrink left
```

Vì các số đều dương:

- mở rộng window chỉ làm tổng tăng;
- co window chỉ làm tổng giảm;
- khi một window đã hợp lệ, mọi window dài hơn với cùng `right` không thể tốt hơn.

## Complexity

| Approach | Time | Space |
| --- | --- | --- |
| Brute force | `O(n²)` | `O(1)` |
| Variable sliding window | `O(n)` | `O(1)` |

`left` và `right` đều chỉ tiến về trước, nên mỗi phần tử được thêm vào và loại khỏi tổng nhiều nhất một lần.

## Contract

`target` phải dương và tất cả phần tử của `nums` phải dương. Vi phạm contract ném `IllegalArgumentException`; `nums` rỗng hợp lệ và trả về `0`. Không áp dụng solution này nếu có số âm.

Code minh họa dùng `int`. Nếu constraints cho phép tổng subarray vượt phạm vi `int`, hãy dùng `long` cho biến `sum`/`windowSum` trong code production.

- [Brute force](MinSubArrayLenBruteForce.java)
- [Variable sliding window](MinSubArrayLenVariableSlidingWindow.java)

Chạy `minSubArrayLenWithTrace(...)` để xem từng lần expand, đạt target và shrink.
