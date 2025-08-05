//Cái này sẽ khó vl đây
//Vấn đề 1: Tạo mảng 2 chiều, cái này ko tránh được rồi, m bắt buộc tạo mảng hai chiều rồi mới sắp xếp phần tử đc, vì số phần tử biến thiên
//Vấn đề 2: Làm sao để nhét x vào cac chữ cái liên tục (Cái này phải chuyển sang char rồi so sánh cho dễ)
//Vấn đề 3: Làm sao để biết mà xuống dòng (Cái này dùng 1 biến để so sánh từng phần tử rồi đánh dấu trong mảng 2 chiều)
//Backlog: 1. Nó loại luôn cả số khi lọc rồi (Cái này mình chịu, việc lọc số và để số vào sau khi mã hóa và giải mã xảy ra lỗi trùng số)
public class Play_Fair_Cipher extends Encryption {
    private static final int SIZE = 5;
    private char[][] keySquare = new char[5][5];
    private String key;

    public Play_Fair_Cipher(String key, String plainText) {
        super(key, plainText);
        this.key = formatKey(key);
        this.keySquare = createKeySquare(this.key);
    }

    private String formatKey(String key) {
        StringBuilder formattedKey = new StringBuilder();
        for (char check : key.toUpperCase().toCharArray()) {
            if (check >= 65 && check <= 90 && formattedKey.indexOf(String.valueOf(check)) == -1) {
                formattedKey.append(check);
            }
        }
        return formattedKey.toString();
    }
    private char[][] createKeySquare(String key) {
        boolean[] used = new boolean[26];
        int row = 0, column = 0;
        for (char check : key.toCharArray()) {
            if (!used[check - 65]) {
                used[check - 65] = true;
                keySquare[row][column++] = check;
                if (column == SIZE) {
                    column = 0;
                    row++;
                }
            }
        }
        for (char check = 65; check <= 90; check++) {
            if (check == 'J') continue;
            if (!used[check - 65]) {
                keySquare[row][column++] = check;
                if (column == SIZE) {
                    column = 0;
                    row++;
                }
            }
        }
        return keySquare;
    }

    public String encrypt() {
        StringBuilder encryptedText = new StringBuilder();
        String processedText = prepareText(plainText);

        for (int i = 0; i < processedText.length(); i += 2) {
            char a = processedText.charAt(i);
            char b = (i + 1 < processedText.length()) ? processedText.charAt(i + 1) : 'X';
            encryptedText.append(encryptPair(a, b));
        }
        return encryptedText.toString();
    }

    private String prepareText(String text) {
        StringBuilder preparedText = new StringBuilder();
        for (char check : text.toUpperCase().toCharArray()) {
            if (check >= 65 && check <= 90) {
                preparedText.append(check);
            }
        }
        for (int i = 0; i < preparedText.length() - 1; i++) {
            if (preparedText.charAt(i) == preparedText.charAt(i + 1)) {
                preparedText.insert(i + 1, 'X');
            }
        }

        return preparedText.toString();
    }

    private String encryptPair(char a, char b) {
        int[] posA = findPosition(a);
        int[] posB = findPosition(b);
        if (posA == null || posB == null) {
            throw new RuntimeException("Không tìm thấy cặp kí tự");
        }
        if (posA[0] == posB[0]) {
            return "" + keySquare[posA[0]][(posA[1] + 1) % SIZE] + keySquare[posB[0]][(posB[1] + 1) % SIZE];
        } else if (posA[1] == posB[1]) {
            return "" + keySquare[(posA[0] + 1) % SIZE][posA[1]] + keySquare[(posB[0] + 1) % SIZE][posB[1]];
        } else {
            return "" + keySquare[posA[0]][posB[1]] + keySquare[posB[0]][posA[1]];
        }
    }
    public String decrypt(String cipherText) {
        StringBuilder decryptedText = new StringBuilder();
        cipherText = cipherText.toUpperCase().replaceAll("[^A-Z]", "");
        for (int i = 0; i < cipherText.length(); i += 2) {
            char a = cipherText.charAt(i);
            char b = (i + 1 < cipherText.length()) ? cipherText.charAt(i + 1) : 'X';
            int[] posA = findPosition(a);
            int[] posB = findPosition(b);
            if (posA == null || posB == null) {
                throw new RuntimeException("Không tìm thấy cặp kí tự");
            }
            if (posA[0] == posB[0]) {
                //Note 1: Cùng hàng thì lùi về trái
                decryptedText.append(keySquare[posA[0]][(posA[1] + 4) % SIZE]);
                decryptedText.append(keySquare[posB[0]][(posB[1] + 4) % SIZE]);
            } else if (posA[1] == posB[1]) {
                //Note 2: Cùng cột thì lên phía trên
                decryptedText.append(keySquare[(posA[0] + 4) % SIZE][posA[1]]);
                decryptedText.append(keySquare[(posB[0] + 4) % SIZE][posB[1]]);
            } else {
                //Note 3: TH tạo thành hình chữ nhật thì hoán đổi cột
                decryptedText.append(keySquare[posA[0]][posB[1]]);
                decryptedText.append(keySquare[posB[0]][posA[1]]);
            }
        }

        return decryptedText.toString();
    }
    private int[] findPosition(char ch) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (keySquare[i][j] == ch) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
}
