import java.util.Scanner ;
public class CaesarCipher {

    
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        shift = shift % 26;  //shift within 1-26
        for (char character : text.toCharArray()) {
            if (Character.isUpperCase(character)) {
                char ch = (char)(((character - 'A' + shift + 26) % 26) + 'A');
                result.append(ch);
            } else if (Character.isLowerCase(character)) {
                char ch = (char)(((character - 'a' + shift + 26) % 26) + 'a');
                result.append(ch);
            } else {
                //for non-alphabet characters unchanged
                result.append(character);
            }
        }
        return result.toString();
    }

    // negative shift thing ...like reverse thing 
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(Sysbtem.in);

        System.out.print("Enter the text : ");
        String input = scanner.nextLine();

        System.out.print("Enter the  shift (key from 1-25) : ");
        int shift = scanner.nextInt();

        String encrypted = encrypt(input, shift);
        System.out.println("Encrypted text : " + encrypted);

        String decrypted = decrypt(encrypted, shift);
        System.out.println("Decrypted text : " + decrypted);

        scanner.close();
    }
}
