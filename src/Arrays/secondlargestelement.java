package Arrays;

public class secondlargestelement {

    static Integer secondlargest(int[] arr) {

        int max = arr[0];
        int secmax = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {
            int nums = arr[i];
            if (nums > max) {
                secmax = max; // fix: update secmax before max
                max = nums;
            } else if (nums > secmax && nums != max) {
                secmax = nums;
            }
        }

        return (secmax == Integer.MIN_VALUE) ? null : secmax;
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 18};
        Integer result = secondlargest(arr);

        if (result != null) {
            System.out.println("Second largest element is: " + result);
        } else {
            System.out.println("No second largest found.");
        }
    }
}
