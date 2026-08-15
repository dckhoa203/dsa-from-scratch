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

## Interview explanation · Luyện diễn đạt tiếng Anh

Mục tiêu không phải học thuộc nguyên câu. Hãy giữ cấu trúc: **baseline → what I need → chosen structure → complexity/trade-off**.

### Contains Duplicate

> “The brute-force approach compares every pair, which takes O(n²). But I only need to know whether the current value has appeared before, so I can keep a HashSet of previously seen values. This gives O(n) average time and O(n) extra space.”

- **brute-force approach**: cách làm thử tất cả khả năng.
- **compares every pair**: so sánh mọi cặp.
- **has appeared before / previously seen**: đã xuất hiện trước đó.
- **keep a HashSet**: duy trì một HashSet trong lúc duyệt.
- **extra space**: bộ nhớ phụ dùng thêm ngoài input.

Ý chính: bài toán chỉ hỏi *“Have I seen this value before?”*, nên Set đủ thông tin. Không cần Map vì không cần index hay count.

### Frequency problem

> “A set isn't enough because I also need the number of occurrences. So I'll use a hash map where the key is the value and the value is its frequency.”

- **isn't enough**: không đủ đáp ứng requirement.
- **number of occurrences**: số lần xuất hiện / tần suất.
- **where the key is … and the value is …**: mẫu câu mô tả mapping.
- **frequency**: số lần một value/character xuất hiện.

Ví dụ `"aab"` và `"abb"` có cùng Set `{a, b}`, nhưng frequency khác nhau. Vì vậy Valid Anagram cần `character → count`, không chỉ Set.

### Small, fixed constraints

> “Since the input only contains lowercase English letters, I can replace the hash map with a fixed-size array of 26 counters. This still takes O(n) time, but the auxiliary space is O(1).”

- **since**: bởi vì; dùng để nêu lý do dựa trên constraint.
- **only contains**: chỉ chứa.
- **fixed-size array**: mảng có kích thước cố định.
- **counter**: biến/ô đếm.
- **auxiliary space**: bộ nhớ phụ trợ; `int[26]` là constant nên là `O(1)` theo Big-O.

Đừng kết luận “frequency luôn dùng HashMap”. Hãy đọc constraint trước: key domain nhỏ và cố định có thể cho phép dùng array đơn giản hơn.

## Approach evolution summary

### Contains Duplicate

```text
Compare every pair             O(n²)
        ↓
Sort, then check adjacent      O(n log n)
        ↓
Remember seen values: HashSet  O(n) average
```

### Valid Anagram

```text
Repeated matching              O(n²)
        ↓
Sort and compare               O(n log n)
        ↓
Count with Frequency Map       O(n), O(k) space
        ↓
Small fixed key domain?
        ↓ yes
int[26]                        O(n), O(1) auxiliary space
```

### Two Sum

```text
Try every pair                 O(n²)
        ↓
Repeated complement search
        ↓
Remember previous numbers and indexes
        ↓
HashMap<number, index>         O(n) average
```

## Rule mang sang bài tiếp theo

Trước khi code một bài mới, tự hỏi bằng tiếng Anh:

> “Do I repeatedly need information about elements I've already processed?”

Nghĩa là: “Mình có liên tục cần thông tin về những phần tử đã xử lý không?” Nếu có, xác định đúng thông tin cần nhớ:

| Information needed | Structure |
| --- | --- |
| Existence | `Set` |
| Mapping: index, value hoặc detail | `Map` |
| Number of occurrences | `Frequency Map` |

Đây là **Hashing Pattern**, không chỉ là học API của `HashMap`.

## Cầu nối sang Step 3 — Two Pointers

Trong Two Sum ở Step 2, input không có thứ tự nên `HashMap` giúp đạt `O(n)` time nhưng cần `O(n)` space để nhớ các value đã thấy.

Step 3 bắt đầu với **Two Sum II / Pair Sum in Sorted Array**. Vẫn là tìm pair có tổng bằng `target`, nhưng input đã **sorted**. Đây là property mới: nếu tổng của hai đầu quá nhỏ, tăng con trỏ trái; nếu quá lớn, giảm con trỏ phải.

| Input | Algorithm | Time | Space |
| --- | --- | --- | --- |
| Unsorted pair sum | HashMap | `O(n)` | `O(n)` |
| Sorted pair sum | Two Pointers | `O(n)` | `O(1)` |

Đây là điểm then chốt: **input property quyết định algorithm**. Trước khi chọn data structure, luôn hỏi input có sorted, contiguous hay một structure đặc biệt nào có thể khai thác không.
