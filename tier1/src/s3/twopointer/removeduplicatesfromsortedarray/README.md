# Remove Duplicates from Sorted Array

Với sorted array `nums`, loại duplicate **in-place** và trả về `k`, số unique values. Sau khi chạy, `nums[0..k-1]` là prefix unique.

Ví dụ: `[1, 1, 2, 2, 3]` → `k = 3`, prefix `[1, 2, 3]`.

## 1. Naive / extra-space baseline — HashSet

Duyệt array, dùng `HashSet` để nhớ value đã gặp, rồi ghi value mới vào đầu `nums`.

- Time: `O(n)` average
- Space: `O(n)`
- Hạn chế: không đạt yêu cầu `O(1)` extra space.

[Code: RemoveDuplicatesFromSortedArrayNaiveApproach.java](RemoveDuplicatesFromSortedArrayNaiveApproach.java)

## 2. Better insight — duplicates đứng cạnh nhau

Vì array sorted, không cần hỏi value này có từng xuất hiện ở bất kỳ đâu không. Chỉ cần so sánh với **unique value cuối cùng đã chấp nhận**.

Insight này loại bỏ HashSet. Nếu vẫn tạo result array riêng thì time là `O(n)` nhưng space còn `O(n)`; bước cuối là ghi thẳng vào input.

## 3. Optimal — slow / fast pointers

- `fast`: đọc từng element.
- `slow`: index cuối của unique prefix.
- Invariant: `nums[0..slow]` luôn chứa mọi unique values đã xử lý.

Khi `nums[fast] != nums[slow]`, tăng `slow` và ghi value mới vào `nums[slow]`. Trả về `slow + 1`, vì `slow` là index còn đề bài cần length.

- Time: `O(n)`
- Space: `O(1)`

[Code: RemoveDuplicatesFromSortedArrayTwoPointers.java](RemoveDuplicatesFromSortedArrayTwoPointers.java)

## Interview explanation

> “Because the array is sorted, duplicates are adjacent. The fast pointer scans every value, while the slow pointer marks the end of the unique prefix. When I find a new value, I write it after slow. This is O(n) time and O(1) extra space.”

Chạy `removeDuplicatesWithTrace(...)` để quan sát invariant.
