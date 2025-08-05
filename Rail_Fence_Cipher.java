//Note 1: Code này chưa nhập key vào được đâu, chỉ có thể nhập độ sâu của bảng vào để hoán vị
public class Rail_Fence_Cipher extends Encryption {
    private final String plainText;
    private final int keyLength;
    public Rail_Fence_Cipher(String key, String plainText) {
        super(key, plainText);
        this.key = key;
        this.plainText = plainText;
        this.keyLength = Integer.parseInt(key);
    }


    //Note 1: Cái này để đánh dấu tất cả các ô trong bảng 2 chiều để dễ xác định vị trí hiện tại, xác định xem ô đấy có lấy hay ko khi tập hợp kết quả
    public String encrypt() {
        char[][] rail = new char[keyLength][plainText.length()];
        for (int i = 0; i < keyLength; i++) {
            for (int j = 0; j < plainText.length(); j++) {
                rail[i][j] = '\n';
            }
        }
        //Note 2: Chỗ này để đi Zic-Zac, xem bến dir có false ko
        boolean dirDown = false;
        int row = 0, col = 0;
        for (int i = 0; i < plainText.length(); i++) {
            if (row == 0 || row == keyLength - 1)
                dirDown = !dirDown;
            rail[row][col++] = plainText.charAt(i);
            if (dirDown) {
                row++;
            } else {
                row--;
            }
        }
        //Note 3: Trả kết quả
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < keyLength; i++) {
            for (int j = 0; j < plainText.length(); j++) {
                if (rail[i][j] != '\n') {
                    result.append(rail[i][j]);
                }
            }
        }
        return result.toString();
    }
    public String doubleEncrypt() {
        String firstEncryption = encrypt();
        Rail_Fence_Cipher secondCipher = new Rail_Fence_Cipher(String.valueOf(keyLength), firstEncryption);
        return secondCipher.encrypt();
    }
    public String decrypt(String cipherText) {
        char[][] rail = new char[keyLength][cipherText.length()];

        for (int i = 0; i < keyLength; i++) {
            for (int j = 0; j < cipherText.length(); j++) {
                rail[i][j] = '\n';
            }
        }
        boolean dirDown = true;
        int row = 0, col = 0;

        for (int i = 0; i < cipherText.length(); i++) {
            if (row == 0)
                dirDown = true;
            if (row == keyLength - 1)
                dirDown = false;
            rail[row][col++] = '*';
            if (dirDown)
                row++;
            else
                row--;
        }

        int index = 0;
        for (int i = 0; i < keyLength; i++) {
            for (int j = 0; j < cipherText.length(); j++) {
                if (rail[i][j] == '*' && index < cipherText.length()) {
                    rail[i][j] = cipherText.charAt(index++);
                }
            }
        }
        StringBuilder result = new StringBuilder();
        row = 0;
        col = 0;
        for (int i = 0; i < cipherText.length(); i++) {
            if (row == 0) dirDown = true;
            if (row == keyLength - 1) dirDown = false;
            if (rail[row][col] != '*') {
                result.append(rail[row][col++]);
            }
            if (dirDown) row++;
            else row--;
        }
        return result.toString();
    }
}
