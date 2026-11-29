public class arrayRelated {
    public static void main(String[] args) {
        int[] nums = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int counter = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            counter++;
            for (int j = 0; j < nums.length - i - 1; j++) {
              counter++;
            }
            if (nums[i] > nums[i + 1]) {
                int temp = nums[i];
                nums[i] = nums[i + 1];
                nums[i + 1] = temp;
                counter++;
            }
        }
        System.out.println("Number of iterations: " + counter);
        System.out.print("Sorted array: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
