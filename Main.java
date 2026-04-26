//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // დავალება 1
    public static void main(String[] args) {

        System.out.println ("---დავალება 1") ;

        int i=0;
         while (i<=10){
             System.out.println ("3 * " + i + " = " + (3 * i));
             i++;
         }
        System.out.println ("---დავალება 2") ;
        //დავალება 2
        String s = "JAVA ჩვენი ტკივილია";
         if (s.length() % 2==0){
             System.out.println("ლუწი");
         } else {System.out.println ("კენტი");;
         }
        System.out.println ("---დავალება 3") ;
         //დავალება 3
        int[] numbers = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
          for (int j = 0; j < numbers.length; j++) {
              if (j == 4) {
                  continue;
              }
              System.out.println("ელემენტი: " + numbers[j]);
          }
        System.out.println ("---დავალება 4") ;
// დავალება 4

        String f = "რამდენი ხმოვანია ამ წინადადებაში";
        int count = 0;
        for (int k = 0; k < f.length(); k++) {
            char ch = f.charAt(k);
            if (ch == 'ა' || ch == 'ე' || ch == 'ი' || ch == 'ო' || ch == 'უ') {
                count++;
            }
        }
        System.out.println("ხმოვნების რაოდენობა: " + count);

        System.out.println ("---დავალება 5") ;
        //დავალება 5
        String h = "რამდენი თანხმოვანი ამ წინადადებაში";
        int countConsonants = 0;
        int m = 0;
        while (m < h.length()) {
            char ch = h.charAt(m);
            if (ch != ' ' && ch != 'ა' && ch != 'ე' && ch != 'ი' && ch != 'ო' && ch != 'უ') {
                countConsonants++;
            }
            m++;
        }
        System.out.println("თანხმოვნების რაოდენობა: " + countConsonants);


          }
    }
