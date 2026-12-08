
class Reverse {

    public static void main(String[] args) {

        String str = "hello# hi @are";

        char[] ch = str.toCharArray();

        // Store special characters in original order
        String special = "";

        for (int i = 0; i < ch.length; i++) {
            if (!Character.isLetterOrDigit(ch[i])
                    && !Character.isWhitespace(ch[i])) {
                special += ch[i];
            }
        }
 
        System.out.println(special);
        //Reverse entire character array
        int left = 0;
        int right = ch.length - 1;

        while (left < right) {
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;

            left++;
            right--;
        }

        System.out.println(ch);

        // // Restore special characters in original order
        int k = 0;

        for (int i = 0; i < ch.length; i++) {
            if (!Character.isLetterOrDigit(ch[i])
                    && !Character.isWhitespace(ch[i])) {
                ch[i] = special.charAt(k);
                k++;
            }
        }

        System.out.println(new String(ch));
    }
}