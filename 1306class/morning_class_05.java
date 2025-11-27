import java.util.Scanner;
public class morning_class_05{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("문자 입력 : ");
        String str=sc.nextLine();
        int cnt=0;
        char[] ch=new char[str.length()];
        for(int i=0;i<str.length();i++){
            ch[i]=str.charAt(i);
            switch(ch[i]){
                case 'A' : cnt++; break;
                case 'E' : cnt++; break;
                case 'I' : cnt++; break;
                case 'O' : cnt++; break;
                case 'U' : cnt++; break;
                case 'a' : cnt++; break;
                case 'e' : cnt++; break;
                case 'i' : cnt++; break;
                case 'o' : cnt++; break;
                case 'u' : cnt++;
            }
        }
        System.out.print(str+"의 모음의 갯수 : "+cnt);
    }
}