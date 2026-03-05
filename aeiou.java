public class aeiou {
    public static void main(String[] args) {
        // Example array of characters
        char[] arr = {'a', 'b', 'e', 'o', 'u', 'x', 'y', 'z'};
        System.out.println("Original array: ");
        for (char c : arr) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.println("Vowels found in the array:");
        for (char c : arr) {
            if (isVowel(c)) {
                System.out.print(c + " ");
            }
        }
        System.out.println();
    }

    private static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
}
