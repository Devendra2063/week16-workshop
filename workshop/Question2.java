package workshop;
import java.util.*;

public class Question2
{
    public static void main(String[] args)
    {
        System.out.println("Enter first string ");
        Scanner str1=new Scanner (System.in);
        String st1=str1.nextLine();
        String str2=st1.trim();
        System.out.println("String after Trim : " + str2);
        
        System.out.println(str2.substring(0,10));
        String[] splitArray=str2.split("");
        for (String s:splitArray)
        {
            System.out.println(s);
        }
    }
}