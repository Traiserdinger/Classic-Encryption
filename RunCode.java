import java.util.Scanner;

public class RunCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Caesar Cipher ");
            System.out.println("2. Vigenerè Cipher ");
            System.out.println("3. Play Fair Cipher ");
            System.out.println("4. Rail Fence Cipher");
            System.out.println("0. End ");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.println("Enter key: ");
                    String key = sc.nextLine();
                    System.out.println("Enter Plain Text: ");
                    String plainText = sc.nextLine();
                    Caesar_Cipher code1 = new Caesar_Cipher(key,plainText);
                    int choice2;
                    do{
                        System.out.println("1. Encrypt ");
                        System.out.println("2. Decrypt ");
                        System.out.println("0. Back ");
                        System.out.print("Enter your choice: ");
                        choice2 = sc.nextInt();
                        sc.nextLine();
                        switch (choice2) {
                            case 1 -> System.out.println("Encrypted: "+code1.encrypt(plainText));
                            case 2 -> {
                                String temp;
                                int choice3;
                                do{
                                    System.out.println("1. Giai ma truoc do ");
                                    System.out.println("2. Giai ma tu nhap vao ");
                                    System.out.println("0. Back ");
                                    System.out.print("Enter your choice: ");
                                    choice3 = sc.nextInt();
                                    sc.nextLine();
                                    switch (choice3) {
                                        case 1 -> {
                                            if (code1.encrypt(plainText) != null) {
                                                temp = code1.encrypt(plainText);
                                                System.out.println("Decrypted: " + code1.decrypt(temp));
                                            }
                                        }
                                        case 2 -> {
                                            System.out.print("Nhap ma hoa muon giai ma: ");
                                            String cipherText = sc.nextLine();
                                            System.out.print("Nhap key cua ma: ");
                                            String keyDecryption = sc.nextLine();
                                            Caesar_Cipher code2 = new Caesar_Cipher(keyDecryption, cipherText);
                                            System.out.println("Decrypted: " +code2.decryptionByInput(cipherText,keyDecryption));
                                        }
                                    }
                                }while(choice3 != 0);
                            }
                        }
                    }while(choice2 != 0);
                }
                case 2 -> {
                    System.out.println("You could skip this if you want to decrypt from input");
                    System.out.print("Enter key: ");
                    String key = sc.nextLine();
                    System.out.print("Enter Plain Text: ");
                    String plainText = sc.nextLine();
                    Vigenere_Cipher code2 = new Vigenere_Cipher(key,plainText);
                    int choice4;
                    do{
                        System.out.println("1. Encrypt ");
                        System.out.println("2. Decrypt ");
                        System.out.println("0. Back ");
                        System.out.print("Enter your choice: ");
                        choice4 = sc.nextInt();
                        sc.nextLine();
                        switch (choice4) {
                            case 1 -> System.out.println("Encrypted: " + code2.encrypt(key,plainText));
                            case 2 ->{
                                int choice5;
                                do{
                                    System.out.println("1. Giai ma truoc do ");
                                    System.out.println("2. Giai ma tu nhap vao ");
                                    System.out.println("0. Back ");
                                    System.out.print("Enter your choice: ");
                                    choice5 = sc.nextInt();
                                    sc.nextLine();
                                    switch (choice5) {
                                        case 1 -> System.out.println("Decrypted: " + code2.decrypt(key,code2.encrypt(key, plainText)));

                                        case 2 -> {
                                            Scanner scanner = new Scanner(System.in);
                                            System.out.print("Cipher Text: ");
                                            String cipherText = scanner.nextLine();
                                            System.out.print("Key to Decrypt: ");
                                            String key2 = scanner.nextLine();
                                            Vigenere_Cipher code3 = new Vigenere_Cipher(key2,cipherText);
                                            System.out.print("Decrypted: " + code3.decrypt(key2,cipherText) + "\n");
                                        }
                                    }
                                } while(choice5 != 0);
                            }
                        }
                    }while(choice4 != 0);
                }
                case 3 -> {
                    System.out.print("Enter key: ");
                    String key = sc.nextLine();
                    System.out.print("Enter Plain Text: ");
                    String plainText = sc.nextLine();
                    Play_Fair_Cipher code4 = new Play_Fair_Cipher(key,plainText);
                    int choice5;
                    do{
                        System.out.println("1. Encrypt ");
                        System.out.println("2. Decrypt ");
                        System.out.println("0. Back ");
                        System.out.print("Enter your choice: ");
                        choice5 = sc.nextInt();
                        sc.nextLine();
                        switch (choice5) {
                            case 1 -> System.out.println("Encrypted: " + code4.encrypt());
                            case 2 -> System.out.println("Decrypted: " + code4.decrypt(code4.encrypt()));
                        }
                    }while (choice5!=0);
                }
                case 4 -> {
                    System.out.print("Enter the depth of column: ");
                    String key = sc.nextLine();
                    System.out.print("Enter Plain Text: ");
                    String plainText = sc.nextLine();
                    Rail_Fence_Cipher code5 = new Rail_Fence_Cipher(key,plainText);
                    int choice6;
                    do{
                        System.out.println("1. Encrypt ");
                        System.out.println("2. Decrypt ");
                        System.out.println("3. Double Encrypt ");
                        System.out.println("0. Back ");
                        System.out.print("Enter your choice: ");
                        choice6 = sc.nextInt();
                        sc.nextLine();
                        switch (choice6) {
                            case 1 -> System.out.println("Encrypted: " + code5.encrypt());
                            case 2 -> System.out.println("Decrypted: " + code5.decrypt(code5.encrypt()));
                            case 3 -> System.out.println("Double Encrypted: "+code5.doubleEncrypt());
                        }
                    }while (choice6!=0);
                }
            }
        }while (choice!=0);
    }
}
