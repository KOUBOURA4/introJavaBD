import java.util.Scanner;

import static java.lang.Math.sqrt;

public class Exercice1 {
    public static void main(String[] args){
        double a;
        double b;
        double c;
        double x1,x2;
        double delta;
        Scanner Sc = new Scanner (System.in);
       System.out.println("Tapez la valeur de a");
       a = Sc.nextDouble();
        System.out.println("Tapez la valeur de b");
        b = Sc.nextDouble();
        System.out.println("Tapez la valeur de c");
        c = Sc.nextDouble();
        if(a==0 && b==0){
            System.out.println("pas de Solution");
        }else if(a==0 && b!=0){
            x1 = -c / b;
            System.out.println("la solution est x=" +x1);
        }
        else {
            delta = b*b-4*a*c;
            System.out.println("delta=" +delta);
            if(delta > 0){
                x1 = -b -sqrt (delta) / (2 *a);
                x2 =b+ sqrt(delta) / (2 * a);
                System.out.println("x1="+x1+"x2"+x2);
            }
        }
    }
}
