package s4.slidingwindow.fixedsizewindow;

public class FixedWindowTemplate {

    public static int fixedWindow(int[] nums, int k) {
        validateInput(nums, k);

        int windowState = 0;

        // Build first window
        for (int i = 0; i < k; i++) {
            windowState += nums[i];
        }

        int answer = windowState;

        // Slide window
        for (int right = k; right < nums.length; right++) {
            windowState += nums[right]; // add incoming
            windowState -= nums[right - k]; // remove outgoing

            answer = Math.max(answer, windowState);
        }

        return answer;
    }

    public static int fixedWindowWithTrace(int[] nums, int k) {
        validateInput(nums, k);

        int windowState = 0;
        for (int i = 0; i < k; i++) {
            windowState += nums[i];
        }

        int answer = windowState;
        System.out.println("Build first window [0, " + (k - 1) + "]: state = " + windowState);

        for (int right = k; right < nums.length; right++) {
            int incoming = nums[right];
            int outgoing = nums[right - k];
            windowState = windowState + incoming - outgoing;
            answer = Math.max(answer, windowState);

            System.out.println("Slide to window [" + (right - k + 1) + ", " + right + "]: +"
                    + incoming + ", -" + outgoing + ", state = " + windowState);
        }

        System.out.println("Best state = " + answer);
        return answer;
    }

    private static void validateInput(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("nums must be non-empty and k must be in [1, nums.length]");
        }
    }

    // windowState không nhất thiết phải là tổng. Nó có thể là:
    // Số lượng phần tử
    // Frequency map
    // Số lượng ký tự khác nhau
    // Số lượng số chẵn/lẻ
    // Số lượng ký tự thoả điều kiện
    // Maximum/minimum với cấu trúc dữ liệu phù hợp

    // Khi nào nhận ra Fixed Sliding Window?

    // Dấu hiệu 1: Dữ liệu liên tiếp như
    // subarray
    // substring
    // contiguous
    // consecutive
    // VD:
    // Subarray liên tiếp
    // Chuỗi con liên tiếp
    // k ngày liên tiếp
    // k giao dịch gần nhất

    // Dấu hiệu 2: Window có kích thước cố định
    // exactly k elements
    // k consecutive days
    // substring of length k

    // Dấu hiệu 3: Cần tính giá trị cho mọi window
    // VD:
    // Tổng lớn nhất
    // Trung bình lớn nhất
    // Số lượng phần tử thỏa điều kiện
    // Kiểm tra permutation/anagram
    // Tần suất ký tự

}
