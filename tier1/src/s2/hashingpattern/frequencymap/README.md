# Frequency Map · Valid Anagram

Hai string là anagram khi mỗi ký tự có cùng số lần xuất hiện. Ví dụ: `"anagram"` và `"nagaram"`.

`HashSet` không đủ: `"aab"` và `"abb"` cùng tập ký tự `{a, b}`, nhưng không phải anagram.

## Evolution

| Approach | Ý tưởng | Time | Space |
| --- | --- | --- | --- |
| Naive | Tìm một ký tự chưa dùng trong `t` cho mỗi ký tự của `s` | `O(n²)` | `O(n)` |
| Sort | Sort hai string rồi so sánh | `O(n log n)` | phụ thuộc sort |
| Frequency Map | Đếm `character → count`, rồi trừ bằng string còn lại | `O(n)` | `O(k)` |
| Array frequency | Dùng `int[26]` | `O(n)` | `O(1)` auxiliary |

`k` là số ký tự khác nhau. `int[26]` chỉ phù hợp khi đề bảo đảm lowercase English letters; constraints có thể thay đổi structure tối ưu.

Mỗi class có method sạch và `isAnagramWithTrace(...)`:

- [Naive](ValidAnagramNaiveApproach.java)
- [Sort](ValidAnagramSortSolution.java)
- [HashMap frequency](ValidAnagramFrequencyMap.java)
- [Array frequency](ValidAnagramArrayFrequency.java)
