package workshop;
import java.util.*;

public class Quesrtion1
{
    public static void main(String[] args)
    {
        System.out.println("Enter first string ");
        Scanner str1=new Scanner (System.in);
        String st1=str1.nextLine();
        System.out.println("Enter second string ");
        Scanner str2=new Scanner (System.in);
        String st2=str2.nextLine();
        String st3=st1.concat(st2);
        System.out.println("Your string is :" +st3);
        System.out.println("Enter third string ");
        Scanner str3=new Scanner (System.in);
        String st4=str3.nextLine();
        boolean st5=st4.equals(st3);
        System.out.println(st5);
    }
}