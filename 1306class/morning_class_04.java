import java.util.Scanner;
public class morning_class_04{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("문자 입력 : ");
        String eng=sc.next();

        char[] ch1=new char[eng.length()];
        char[] ch2=new char[eng.length()];

        for(int i=0;i<eng.length();i++){
            ch1[i]=eng.charAt(i);
            if(ch1[i]>='A'&&ch1[i]<='Z'){
                ch2[i]=(char)(ch1[i]+32);
            } else if(ch1[i]>='a'&&ch1[i]<='z'){
                ch2[i]=(char)(ch1[i]-32);
            }
        }

        for(int i=eng.length()-1;i>=0;i--)
            System.out.print(ch2[i]);
    }
}