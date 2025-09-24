# Caesar-Cipher

Caesar Cipher in Java

A simple Java program to encrypt and decrypt text using the classic Caesar Cipher technique. Shift your letters, hide your messages, and reveal them only to those who know the key! 🔑

📌 Features

Encrypts both uppercase and lowercase letters.

Keeps non-alphabet characters (numbers, symbols, spaces) unchanged.

Supports custom shift keys from 1–25.

Easy decryption using negative shifts.

💻 How It Works

The Caesar Cipher works by shifting letters in the alphabet by a fixed number of positions (the key).

Example:

Text: Hello, World!

Shift: 3

Encrypted: Khoor, Zruog!

Decrypted: Hello, World!

🚀 Usage

Clone or download this repository.

Compile the Java program:

javac CaesarCipher.java


Run the program:

java CaesarCipher


Follow prompts:

Enter the text: Hello World
Enter the shift (key from 1-25): 3
Encrypted text: Khoor Zruog
Decrypted text: Hello World

🛠️ Code Snippet
public static String encrypt(String text, int shift) {
    StringBuilder result = new StringBuilder();
    shift = shift % 26;
    for (char character : text.toCharArray()) {
        if (Character.isUpperCase(character)) {
            char ch = (char)(((character - 'A' + shift + 26) % 26) + 'A');
            result.append(ch);
        } else if (Character.isLowerCase(character)) {
            char ch = (char)(((character - 'a' + shift + 26) % 26) + 'a');
            result.append(ch);
        } else {
            result.append(character);
        }
    }
    return result.toString();
}

🔑 Decryption Trick

Decrypting is just reversing the shift:

public static String decrypt(String text, int shift) {
    return encrypt(text, 26 - (shift % 26));
}

⚡ Quick Tips

Always keep your shift key between 1–25.

Non-alphabetic characters (like !, ?, 1) remain unchanged.

