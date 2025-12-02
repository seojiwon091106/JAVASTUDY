
import java.util.Scanner;
public class Avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print( "국어 점수: ");
        int korean = sc.nextInt();
        System.out.print( "수학 점수: ");
        int math = sc.nextInt();    
        System.out.print( "영어 점수: ");
        int english = sc.nextInt();

        int result = 0;
        
      result = (korean + math + english) / 3;

      System.out.print("점수의 평균: " + result);
   }
}                                                           