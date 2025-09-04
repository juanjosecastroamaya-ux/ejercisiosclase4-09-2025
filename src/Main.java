import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random ale = new Random();
        int w = 0;
        int par = 0;
        int impar = 0;
        for (int i = 1; i <= 100; i++) {
            w = ale.nextInt((200 - 1) + 1) + 1;
            System.out.println(w);
            par = w + par;
            if (par % 2 == 0){
                par = w + par;
            } else {
                impar = w + impar;
            }
        }
        System.out.println("resultado " + par);
        System.out.println("resultado " + impar);
        Random ale = new Random();
        int w=0;
        int suma=0;
        for (int i = 1; i <= 100; i++) {
            w = ale.nextInt((200 - 1) + 1) + 1;
            System.out.println(w);
            suma = w + suma;
        }
        System.out.println("resultado"+suma);

    }
}