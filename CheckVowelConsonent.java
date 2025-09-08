public class CheckVowelConsonent {
  public static void main(String[] args) {
      int Vowel=0;
      int Consonent=0;
      String str="hi tharun what are doingeoiea";
      String str1=str.toLowerCase();
        for ( int i=0;i<str.length();i++) {
          if(str1.charAt(i)=='a' ||str1.charAt(i)=='i'||str1.charAt(i)=='e'||str1.charAt(i)=='o'||str1.charAt(i)=='u'){
            Vowel++;
            
          }
            else if (str1.charAt(i)>='a'&& str1.charAt(i)<='z') {
              Consonent++;
                
            }
          }
            System.out.println("vowel are = "+Vowel);
            System.out.println("consonent are = "+Consonent);
            
          }
        }
        
  
