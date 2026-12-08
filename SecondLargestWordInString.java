public class SecondLargestWordInString {
    


    public static void main(String[] args) {
        

         String str = "Hello Hi How are you";

        
         String [] word=str.split(" ");
          String large="";
          String secondLarge="";
        for (int i = 0; i < word.length; i++) {
            //System.out.println(word[i]);
            if(word[i].length() > large.length()){

               
                secondLarge=large;
                large=word[i];
                //System.out.println(large);
            }
            else if(word[i].length() > secondLarge.length()  && word[i].length() <   large.length())
            {

                secondLarge=word[i];

            }
        }

        System.out.println(secondLarge);
    }
}
