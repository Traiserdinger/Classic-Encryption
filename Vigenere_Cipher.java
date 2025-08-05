//Vấn đề 1: làm sao để tao key lặp lại bằng độ dài plain text (Done)
//Vấn đề 2: Làm sao để sinh ra bảng so sánh hay tọa độ giao nhau dựa trên plain text và key (Done)
public class Vigenere_Cipher extends Encryption{
    protected String keyED;
    public Vigenere_Cipher(){}
    public Vigenere_Cipher(String key, String plainText){
        super(key, plainText);
        this.keyED = key;
    }
    public String getKeyED() {
        return keyED;
    }
    public void setKeyED(String keyED) {
        this.keyED = keyED;
    }
    //Note 1: M chưa xử lý dấu cách đâu Trung(Done)
    //Note 2: Key hay Plain Text null thì sao (Done)
    //Note 3: Key phải toàn là chữ (Done)
    //Backlog: 1.Tại sao nó lại hiểu là Plain Text ko out index đc khỏi Key vậy, bug ở đâu??? (BUG ở chỗ temp.append(key.charAt(i)), sao nó biết charAt(i) có rỗng hay ko đc :v)
    //         2.Có vẻ key đang lấy theo chiều dài bao gồm cả "/,." và cả dấu cách của plain text (Tạo biến count chắc xử lí đc) (Bỏ đi, cái này mà làm thì mã hóa nó dễ tách đoạn ra lắm) (Đ, kết quả là m lọc cái là xong à :v)
    //         3.Chưa lọc dấu cách ở key (18/10/2024)
    public String keyEnDecrypt(String key,String plainText){
        if(key == null || plainText == null){
            throw new RuntimeException("Key va van ban goc ko duoc rong");
        }
        for(int i = 0; i < key.length(); i++){
            if(Character.isDigit(key.charAt(i))){
                throw new RuntimeException("Key phai la chu cai");
            }
        }
        StringBuilder temp = new StringBuilder();
        String filterPlaintext = plainText.replaceAll("[^a-zA-Z]", "");
        String filterKey = key.replaceAll("[^a-zA-Z]", "");
        for(int i = 0; i < filterPlaintext.length(); i++){
            char keyChar = filterKey.charAt(i % filterKey.length());
            if (Character.isUpperCase(filterPlaintext.charAt(i))) {
                temp.append(Character.toUpperCase(keyChar));
            } else {
                temp.append(Character.toLowerCase(keyChar));
            }
        }
        return temp.toString();
    }

    // Backlog: 1.Khi nhập các dấu ", . /" thì khi decrypt nó sẽ bị lỗi, chắc đoạn này tạo 2 vòng lặp i j rồi để j làm nhiệm vụ lọc chữ (Không cần, dùng hàm có replace có sẵn là đc)
    //          2.Nó vẫn nhận dấu cách là kí tự, do ASCII dấu cách mang giá trị là 32 (Dùng bộ lọc, biết thế mình học cách dùng stream, mỗi tội ko thạo :v)
    //          3.Vấn đề về nó mã hóa ra các kí tự ngoài bảng chữ cái, vấn đề nằm đâu đó trong phần toán tử (Done) (Vấn đề nằm ở việc key khi mã hóa với chữ thì nó ko cùng dạng, phải là cùng thường hoặc cùng hoa)
    public String encrypt(String key,String plainText){
        StringBuilder encryption = new StringBuilder();
        String filterPlaintext = plainText.replaceAll("[^a-zA-Z]", "");
        keyED = keyEnDecrypt(key,filterPlaintext);
        for(int i=0; i<filterPlaintext.length(); i++){
            char plainChar = filterPlaintext.charAt(i);
            char keyChar = keyED.charAt(i);
            char base = Character.isUpperCase(plainChar) ? 'A' : 'a';
            char result = (char)((plainChar - base + (keyChar - base)) % 26 + base);
            encryption.append(result);
        }
        return encryption.toString();
    }

    //Backlog: 1.M ko truyền keyED từ phương thức encrypt đc đâu Trung, phải gọi phương thức đấy để tạo keyED lần nữa
    public String decrypt(String key, String cipherText) {
        String filterCipherText = cipherText.replaceAll("[^a-zA-Z]", "");
        StringBuilder decryptedText = new StringBuilder();
        String filteredKey = keyEnDecrypt(key, filterCipherText);
        for (int i = 0; i < filterCipherText.length(); i++) {
            char cipherChar = filterCipherText.charAt(i);
            char keyChar = filteredKey.charAt(i);
            char base = Character.isUpperCase(cipherChar) ? 'A' : 'a';
            char decryptedChar = (char) ((cipherChar - keyChar + 26) % 26 + base);
            decryptedText.append(decryptedChar);
        }
        return decryptedText.toString();
    }
}
