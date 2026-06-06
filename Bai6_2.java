import java.util.Scanner;
public class Bai6_2{
    public static void main(String args[]){
Scanner keyboard =new Scanner(System.in);
System.out.println("What's your name ?");
String strname =keyboard.nextLine();
System.out.println("How old are you ?");
int iAge= keyboard.nextInt();
System.out.println("How tall are you (m) ?");
double dHeight =keyboard.nextDouble();
System.out.println("Mrs/Ms. "+strname+", "+iAge+" year old. "+"Your height is "+dHeight+".");
    }
}