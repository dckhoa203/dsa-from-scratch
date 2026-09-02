# Tier 1 · Step 4: Sliding Window

Sliding Window dùng khi bài toán làm việc với vùng dữ liệu **liên tiếp**: subarray, substring, k ngày liên tiếp hoặc k giao dịch gần nhất. Thay vì tính lại cả vùng sau mỗi lần dịch chuyển, ta duy trì một `windowState` và chỉ cập nhật phần tử đi vào, đi ra.

## Nhận diện pattern

| Signal | Pattern phù hợp |
| --- | --- |
| Cần xét mọi vùng liên tiếp có đúng `k` phần tử | Fixed-size window |
| Cần tìm vùng ngắn nhất/dài nhất thỏa điều kiện | Variable-size window |

```text
Contiguous data
       ↓
Window size fixed? ── yes → add incoming, remove outgoing
       ↓ no
Expand right; once valid, shrink left as far as possible
```

## 1. Fixed-size window

Ví dụ: maximum sum của mọi subarray có đúng `k` phần tử.

- [MaxSumBruteForce.java](fixedsizewindow/MaxSumBruteForce.java): tính lại tổng cho mỗi window, `O(n × k)` time, `O(1)` space.
- [MaxSumSlidingWindow.java](fixedsizewindow/MaxSumSlidingWindow.java): cập nhật `sum + incoming - outgoing`, `O(n)` time, `O(1)` space.
- [FixedWindowTemplate.java](fixedsizewindow/FixedWindowTemplate.java): template tổng quát; state có thể là sum, frequency map hoặc count.

## 2. Variable-size window

Ví dụ: tìm subarray ngắn nhất có tổng ít nhất `target`.

- [MinSubArrayLenBruteForce.java](variableslidingwindow/MinSubArrayLenBruteForce.java): thử từng điểm bắt đầu, `O(n²)` time, `O(1)` space.
- [MinSubArrayLenVariableSlidingWindow.java](variableslidingwindow/MinSubArrayLenVariableSlidingWindow.java): mỗi phần tử chỉ được thêm và bỏ tối đa một lần, `O(n)` time, `O(1)` space.

Variable-size window trong bài này yêu cầu `target > 0` và mọi phần tử của `nums` đều dương. Nhờ đó khi mở rộng window thì tổng chỉ tăng, còn khi co window thì tổng chỉ giảm; đây là điều kiện làm cho việc dịch `left` là an toàn. Nếu có số âm, cần một thuật toán khác.

## Learning trace

Mỗi class có method sạch để luyện interview và một method `WithTrace(...)` để quan sát window thay đổi. Chạy trace trước, sau đó tự trả lời:

1. Window hiện đại diện cho đoạn nào?
2. Invariant nào luôn đúng?
3. Tại sao phần tử hoặc pointer vừa bỏ đi không cần xét lại?

## Interview explanation

> “Because the input is contiguous, I maintain a running state for the current window instead of recomputing it. For a fixed-size window, each slide adds one incoming element and removes one outgoing element. For a variable-size window with positive numbers, I expand the right boundary and shrink the left boundary whenever the condition is satisfied.”
