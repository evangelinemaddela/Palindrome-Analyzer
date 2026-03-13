import java.util.*;

public class PalindromeAnalyzer{

    public static void analyzeText(Scanner scanner){

        System.out.println("\nEnter a word or sentence:");
        String input = scanner.nextLine();

        //Reverse original input
        String reversed = new StringBuilder(input).reverse().toString();

        //Clean text(remove spaces and punctuation, make lowercase)
        String cleanInput = input.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String cleanReversed = new StringBuilder(cleanInput).reverse().toString();

        //Palindrome check
        boolean isPalindrome = cleanInput.equals(cleanReversed);

        //Character count (without spaces)
        int charCount = cleanInput.length();

        //Word count
        String[] words = input.trim().split("\\s+");
        int wordCount = words.length;

        System.out.println("\nReversedd Text: " + reversed);

        if(isPalindrome){
            System.out.println("Palindrome: Yes");
        }else{
            System.out.println("Palindrome: No");
        }

        System.out.println("Character Count (letters only): "+ charCount);
        System.out.println("Word count: "+ wordCount);
    }

    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        int choice;

        do { 
            System.out.println("\nPALINDROME ANALYZER");
            System.out.println("1 Analyze Text");
            System.out.println("2 Exit");
            System.out.println("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch(choice){

                case 1:
                    analyzeText(scanner);
                    break;
                case 2:
                    System.out.println("Exiting program....");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice !=2);

        scanner.close();
    }




}