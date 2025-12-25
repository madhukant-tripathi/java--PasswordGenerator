import java.util.*;
class PasswordGenerator
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Password Generator");
        System.out.print("Enter password length (minimum 6): ");
        int l=sc.nextInt();
        if(l<6)
        {
            System.out.println("Length should be atleast 6");
            return;
        }
        String a="QWERTYUIOPASDFGHJKLZXCVBNMqwertyuiopasdfghjklzxcvbnm0123456789!@#$%^&*_";
        String p="";
        for(int i=0;i<l;i++)
        {
            int r=(int)(Math.random()*a.length());
            p=p+a.charAt(r);
        }
        System.out.println("\nGenerated Password : "+p);
    }
}