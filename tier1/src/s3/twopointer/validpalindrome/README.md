# Valid Palindrome

Kiểm tra string có phải palindrome không, bỏ qua ký tự không phải chữ/số và không phân biệt hoa/thường.

Ví dụ: `A man, a plan, a canal: Panama` → `true`.

## 1. Naive — normalize, reverse, compare

Tạo normalized string chỉ gồm alphanumeric lowercase characters, reverse nó, rồi so sánh hai string.

- Time: `O(n)`
- Space: `O(n)`
- Hạn chế: tạo một bản sao chỉ để kiểm tra symmetry.

[Code: ValidPalindromeNaiveApproach.java](ValidPalindromeNaiveApproach.java)

## 2. Better insight — chỉ cần so sánh vị trí đối xứng

Không cần reverse để biết một string có palindrome không. Chỉ cần kiểm tra ký tự đầu với cuối và tiến dần vào trong. Vì đề bỏ qua punctuation/space, mỗi pointer cần skip non-alphanumeric character trước.

## 3. Optimal — opposite-direction pointers

- `left` bắt đầu ở đầu string.
- `right` bắt đầu ở cuối string.
- Skip non-alphanumeric characters ở cả hai phía.
- So sánh lowercase của hai ký tự; mismatch thì trả `false`.

- Time: `O(n)`
- Space: `O(1)`

[Code: ValidPalindromeTwoPointers.java](ValidPalindromeTwoPointers.java)

## Interview explanation

> “Instead of creating a normalized reversed copy, I compare characters from both ends. I skip non-alphanumeric characters and compare case-insensitively. A mismatch proves it is not a palindrome, so this uses O(n) time and O(1) extra space.”

Chạy `isPalindromeWithTrace(...)` để thấy ký tự bị skip và các cặp đối xứng được so sánh.
