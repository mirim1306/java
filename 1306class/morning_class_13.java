import java.util.*;
public class morning_class_13{
    public static void main(String args[]){

        System.out.print("데이트 코스 : ");
        String[] date={"피씨방","헬스장","스크린 야구장","당구장","전쟁박물관"};
        int[] date1=new int[5];

        for(int i=0; i<date1.length; i++){
            int random=(int)(Math.random()*4+1);
            date1[i]=random;
        }

        int[] datehour={1,1,1,1,1};
        int randomminute=0;

        for(int i=0; i<date.length; i++){
            int random=(int)(Math.random()*59+1);
            datehour[i]+=randomminute;
            randomminute+=datehour[i];

            System.out.print(date[i]+" 1시간 "+datehour[i]+"분");
            if(i<date.length-1){
                System.out.print(" -> ");
            }
        }

        int hour=5+randomminute/60;
        int minute=randomminute%60;

        System.out.println();
        System.out.print("철수와 영희의 데이트 코스는 총 "+hour+"시간 "+minute+"분이다.");
    }
}