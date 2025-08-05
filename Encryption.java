public abstract class Encryption {
    protected String key;
    protected String plainText;
    public Encryption(){}
    public Encryption(String key, String rawData) {
        this.key = key;
        this.plainText = rawData;
    }
    public String getKey() {
        return key;
    }
    public void setKey(String key) {
        if(key == null || key.isEmpty()){
            throw new RuntimeException("Key cannot be null or empty");
        }
        this.key = key;
    }
    public String getRawData() {
        return plainText;
    }
    public void setRawData(String rawData) {
        if(rawData == null || rawData.isEmpty()){
            throw new RuntimeException("Raw data cannot be null or empty");
        }
        this.plainText = rawData;
    }
    @Override
    public String toString() {
        return String.format("Key: %s, Plain Text: %s", key, plainText);
    }
}
