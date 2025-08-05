public class Caesar_Cipher extends Encryption {
    protected char c, p;

    public Caesar_Cipher(String key, String plainText) {
        super(key, plainText);
    }

    public Caesar_Cipher() {}

    public String encrypt(String plainText) {
        int keyNumber = Integer.parseInt(getKey());
        StringBuilder encryption = new StringBuilder();

        for (int i = 0; i < plainText.length(); i++) {
            char currentChar = plainText.charAt(i);
            if (Character.isLetter(currentChar)) {
                //Có vẻ char index ko cho phép m so sánh thuần đâu Trung, phải qua phương thức
                char base = Character.isLowerCase(currentChar) ? 'a' : 'A';
                //Note 1: Dùng mảng để đánh số cho bảng chữ cái thì dài lắm
                //Note 2: Hmmmm, phải đánh số từ currentChar trước đã (Tách chữ hoa với thường theo ASCII)
                c = (char) ((currentChar - base + keyNumber) % 26 + base);
                encryption.append(c);
            }
            else {
                encryption.append(currentChar);
            }
        }
        return encryption.toString();
    }

    public String decrypt(String cipherText) {
        int keyNumber = Integer.parseInt(getKey());
        StringBuilder decryption = new StringBuilder();
        for (int i = 0; i < cipherText.length(); i++) {
            char currentChar = cipherText.charAt(i);
            if (Character.isLetter(currentChar)) {
                char base = Character.isLowerCase(currentChar) ? 'a' : 'A';
                p = (char) ((currentChar - base - keyNumber + 26) % 26 + base);
                decryption.append(p);
            } else {
                decryption.append(currentChar);
            }
        }
        return decryption.toString();
    }

    public String decryptionByInput(String cipherText,String keyDecryption){
        StringBuilder decryption = new StringBuilder();
        for (int i = 0; i < cipherText.length(); i++) {
            char currentChar = cipherText.charAt(i);
            if (Character.isLetter(currentChar)) {
                char base = Character.isLowerCase(currentChar) ? 'a' : 'A';
                p = (char) ((currentChar - base - Integer.parseInt(keyDecryption) + 26) % 26 + base);
                decryption.append(p);
            }
            else {
                decryption.append(currentChar);
            }
        }
        return decryption.toString();
    }
}
