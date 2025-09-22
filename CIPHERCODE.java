import java.util.*;

public class CIPHERCODE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        char choice;
        do {
            System.out.print("Enter plaintext (letters only): ");
            String text = sc.nextLine().replaceAll("[^A-Za-z]", "").toUpperCase();

            System.out.print("Enter number of columns: ");
            int cols = sc.nextInt();
            sc.nextLine();

            int rows = (int)Math.ceil((double)text.length() / cols);
            char[][] table = new char[rows][cols];
            String cipher = "";

            for (int i = 0; i < rows * cols; i++) {
                int r = i / cols, c = i % cols;
                table[r][c] = i < text.length() ? text.charAt(i) : (char)('A' + rand.nextInt(26));
            }

            System.out.println("\nEncrypt Table:");
            for (char[] row : table) {
                for (char ch : row) System.out.print(ch + " ");
                System.out.println();
            }

            for (int c = 0; c < cols; c++)
                for (int r = 0; r < rows; r++)
                    cipher += table[r][c];

            System.out.println("\nCiphertext: " + cipher);

            char[][] decryptTable = new char[rows][cols];
            int k = 0;
            for (int c = 0; c < cols; c++)
                for (int r = 0; r < rows; r++)
                    decryptTable[r][c] = cipher.charAt(k++);

            String plain = "";
            for (int r = 0; r < rows; r++)
                for (int c = 0; c < cols; c++)
                    plain += decryptTable[r][c];

            System.out.println("\nDecrypt Table:");
            for (char[] row : decryptTable) {
                for (char ch : row) System.out.print(ch + " ");
                System.out.println();
            }

            System.out.println("\nDecrypted Plaintext: " + plain);

            System.out.print("\nDo you want to try again? (Y/N): ");
            choice = sc.nextLine().toUpperCase().charAt(0);

        } while (choice == 'Y');

        System.out.println("\nProgram Ended.");
    }
}
