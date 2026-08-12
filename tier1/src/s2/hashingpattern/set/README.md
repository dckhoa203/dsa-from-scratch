# HashSet · Contains Duplicate

Bài toán: `[1, 2, 3, 1]` có phần tử lặp nên trả về `true`.

## Evolution

| Approach | Ý tưởng | Time | Space |
| --- | --- | --- | --- |
| Naive | So sánh mọi cặp | `O(n²)` | `O(1)` |
| Sort | Sort rồi so sánh hai phần tử kề nhau | `O(n log n)` | phụ thuộc sort |
| HashSet | Nếu `seen` đã chứa số hiện tại thì duplicate | `O(n)` average | `O(n)` |

Điểm nghẽn của brute force là repeated existence lookup. Bài chỉ cần câu trả lời yes/no, không cần index hay count, nên `HashSet` là vừa đủ.

Các class đều có method sạch và `containsDuplicateWithTrace(...)` để xem từng bước:

- [Naive](ContainsDuplicateNaiveApproach.java)
- [Sort](ContainsDuplicateSortSolution.java)
- [HashSet](ContainsDuplicateHashSet.java)

Interview version: “I only need to know whether the current value was seen before, so I store seen values in a HashSet. This reduces repeated searches from O(n²) to O(n) average time, using O(n) extra space.”

