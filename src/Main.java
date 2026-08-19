import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Question 1
        String[] words = {"cat", "dog", "red", "is", "am"};
        longestWords(words);

        //Question 2
        int[] numbers2 = {1, 1, 1, 3, 3, 5};
        System.out.println(countoccurrences(numbers2 , 1));
        System.out.println(countoccurrences(numbers2 , 3));
        System.out.println(countoccurrences(numbers2 , 5));
        System.out.println(countoccurrences(numbers2 , 6));

        //Question 3
        int[] numbers = {1, 4, 17, 7, 25, 3, 100};
        findKLargestele(numbers, 3);

        //Question 4
        int[] numbers4 = {5, 4, 3, 2, 1};
        reverseArray(numbers4);

        System.out.println("Reversed Array:");

        for (int i = 0; i < numbers4.length; i++) {
            System.out.print(numbers4[i]);
        }

        //Question 5
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        int choice;
        do {
            System.out.println("1.Accept elements");
            System.out.println("2. Display elements");
            System.out.println("3.Search element");
            System.out.println("4. Sort array");
            System.out.println("5.Stop");
            System.out.print("Enter your chooice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    acceptArray(array, scanner);
                    break;
                case 2:
                    displayArray(array);
                    break;
                case 3:
                    System.out.print("Enter element to search: ");
                    int number = scanner.nextInt();
                    searchArray(array, number);
                    break;
                case 4:
                    sortArray(array);
                    System.out.println("Array is sorted");
                    break;
                case 5:
                    System.out.println("stop!!");
                    break;
                default:
                    System.out.println("Invalid choice!!!");
            }
        } while (choice != 5);


        //Question 6
        System.out.print("Enter the minimum value of the range: ");
        int min = scanner.nextInt();
        System.out.print("Enter the maximum value of the range: ");
        int max = scanner.nextInt();
        System.out.print("Enter the number of random numbers to generate: ");
        int count = scanner.nextInt();
        System.out.println("Random numbers within the specified range are:");
        for (int i = 0; i < count; i++) {
            System.out.print(randomNumber(min, max) );
        }

        //Question 7
        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        int totalScore = checkLength(password)
                + checkSpecialCharacters(password)
                + checkUpperCaseLowerCase(password);

        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }

        //Question 8
        System.out.print("Enter the number of terms: ");
        int num = scanner.nextInt();

        fibonacci(num);


    }

    //Question 1
    public static void longestWords(String[] words) {
        int longest = 0;
        for (int i = 0; i < words.length; i++) { // this for finding the longest length of the entered words
            if (words[i].length() > longest) {
                longest = words[i].length();
            }
        }
        for (int i = 0; i < words.length; i++) { // this for to print the longest words
            if (words[i].length() == longest) {
                System.out.print("-" + words[i] + "-" );
            }
        }
    }

    //Question 2
    public static int countoccurrences(int[] array, int number) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                count++;
            }
        } return count;
    }

    //Question 3
    //Question 3
    public static void findKLargestele(int[] array, int k) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {// here we did sort the arr from largest to smallest
                if (array[i] < array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        System.out.println(k + " largest elements of the said array are:");
        for (int i = 0; i < k; i++) { //we did print the k largest number
            System.out.print(array[i] + " ");
        }
    }


    //Question 4
    public static void reverseArray(int[] array) {
        int start = 0;
        int end = array.length - 1;
        while (start < end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            // the start and the end will keep swapping untile they meet each other
            start++;
            end--;
        }
    }

    //Question 5
    public static void acceptArray(int[] array, Scanner input) {
        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter element " + i + ": ");
            array[i] = input.nextInt();
        }
    }
    public static void displayArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] );
        }
        System.out.println();
    }
    public static void searchArray(int[] array, int number) {
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                found = true;
                break;
            }
        }if (found) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }

    public static void sortArray(int[] array) {
        int i = 0;
        while (i < array.length - 1) {
            if (array[i] > array[i + 1]) {
                int temp = array[i];
                array[i] = array[i + 1];
                array[i + 1] = temp;
                i = 0;
            } else {
                i++;
            }
        }
    }

    //Question 6
    public static int randomNumber(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    //Question 7
    public static int checkLength(String password) {
        if (password.length() <= 5) {
            return 0;
        } else if (password.length() <= 7) {
            return 2;
        } else {
            return 3;
        }
    }
    public static int checkSpecialCharacters(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!Character.isLetterOrDigit(ch)) { // if not char or digit it will be a special char
                return 2;
            }
        }
        return 0;
    }
    public static int checkUpperCaseLowerCase(String password) {
        boolean upper = false;
        boolean lower = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            }
            if (Character.isLowerCase(ch)) {
                lower = true;
            }
        }
        if (upper && lower) {
            return 3;
        }
        return 0;
    }
    //Question 8
    public static void fibonacci(int num) {
        int first = 0;
        int second = 1;
        for (int i = 0; i < num; i++) {
            System.out.print(first );
            int next = first + second;
            first = second;
            second = next;
        }
    }

    }