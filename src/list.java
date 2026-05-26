import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
public class list {
    int[]t1 = new int[1000];
    String[]t2 = new String[10];
    Scanner scan = new Scanner(System.in);
    void random(){
        for(int i=0;i<1000;i++){
            t1[i]=ThreadLocalRandom.current().nextInt(100);
        }
    }
    void input(){
        for(int i=0;i<10;i++){
            System.out.println("Введите значение");
            t2[i]= scan.nextLine();
        }
    }
}
