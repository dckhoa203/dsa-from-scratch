# Tier 1 · Step 2: Hashing Pattern

Step 1 cho thấy Hashing giúp thay repeated search bằng lookup trung bình `O(1)`. Step này trả lời câu hỏi quan trọng hơn: **sau khi duyệt qua một phần tử, ta cần giữ lại thông tin gì?**

| Requirement | Structure | Ví dụ |
| --- | --- | --- |
| Chỉ cần biết đã tồn tại / đã thấy | `HashSet<T>` | Contains Duplicate |
| Cần lấy thông tin theo key | `HashMap<K, V>` | Two Sum: value → index |
| Cần đếm số lần xuất hiện | `HashMap<T, Integer>` | Valid Anagram |

## Cách chọn structure

```text
Question
  ↓
What information must survive after this element?
  ├─ Exists?              → Set
  ├─ Index/value/detail?  → Map
  └─ Count?               → Frequency Map
```

Không phải `HashSet` dễ hơn `HashMap`; mỗi cấu trúc chỉ giữ đúng lượng thông tin bài toán cần.

## Bài thực hành

### 1. HashSet — Contains Duplicate

Với `[1, 2, 3, 1]`, cần biết một số có từng xuất hiện hay chưa.

`Nested scan O(n²)` → `Sort + adjacent check O(n log n)` → `HashSet O(n)` average, `O(n)` space.

- [Ghi chú và code Set](set/README.md)
- `ContainsDuplicateNaiveApproach`, `ContainsDuplicateSortSolution`, `ContainsDuplicateHashSet`

### 2. Frequency Map — Valid Anagram

Với `"anagram"` và `"nagaram"`, sự tồn tại là chưa đủ: mỗi ký tự phải có **cùng tần suất**.

`Repeated matching O(n²)` → `Sort O(n log n)` → `HashMap<Character, Integer> O(n)` → `int[26] O(n)` khi input chỉ là lowercase English letters.

- [Ghi chú và code Frequency Map](frequencymap/README.md)
- `ValidAnagramNaiveApproach`, `ValidAnagramSortSolution`, `ValidAnagramFrequencyMap`, `ValidAnagramArrayFrequency`

### 3. HashMap — Two Sum

Two Sum hỏi không chỉ “complement có tồn tại không?” mà còn “nó ở index nào?”. Vì vậy cần `value → index`.

- [Ghi chú và code Map](map/README.md)
- `TwoSumHashMap`

## Checklist trước khi code

1. Bài toán hỏi existence, index/value hay frequency?
2. Brute force có đang scan lại để trả lời câu hỏi đó không?
3. Key domain có nhỏ, cố định không? Nếu có, array frequency có thể đơn giản hơn HashMap.
4. Time giảm đổi lấy bao nhiêu memory?
5. Chạy bản `WithTrace` trước, rồi đọc lại bản method sạch như khi interview.
