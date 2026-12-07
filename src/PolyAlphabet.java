

public class PolyAlphabet {
    public String encrypt(String plaintext) {
        char[] letters = plaintext.toCharArray();
        int[] cypherPattern = {5, 19, 19, 5, 19};
        int position = 0;
        
        for (int i=0; i < letters.length; i++){
            char c = letters[i];
            int shift = cypherPattern[position % 5];
            
            if (c >= 'a' && c <= 'z'){
                letters[i] = (char) ('a' + (c - 'a' + shift) % 26);
                position++;
            } else if (c >= 'A' && c <= 'Z') {
                letters[i] = (char) ('A' + (c - 'A' + shift) % 26);
                position++; 
            }
        }
        
        return new String(letters);
    }
}
