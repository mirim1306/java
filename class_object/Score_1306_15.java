package class_object;

import java.util.Scanner;
class Stu_Score{
	String num;
	String name;
	int[] score;
	double rp;
	String emd;
	int fod;
	void print(int subj_num){
		System.out.println(num+"\t"+name+"\t");
		for(int i=0; i<=subj_num; i++)
		System.out.println(score[i]+"\t");
		System.out.println(rp+"\t"+emd+"\t"+fod);
	}
    double method_Ave(int subj_num){
        return (double)score[subj_num]/subj_num;
    }
}
public class Score_1306_15{
    public static void main(String args[]){
        try (Scanner sc = new Scanner(System.in)) {
			System.out.print("인원 수 입력 : ");
        	int in=sc.nextInt();
        	
        	System.out.print("과목 수 입력(1~8) : ");
        	int subj_num=sc.nextInt();
        	
        	String[] subj={"국어", "영어", "수학", "자바", "일본어", "과학", "사회", "한국사"};
        	Stu_Score[] Stu_S=new Stu_Score[in+1];

        	for(int i=0; i<in; i++){
        		Stu_S[i]=new Stu_Score();

            	System.out.print("학번 : ");
            	Stu_S[i].num=sc.next();

            	System.out.print("이름 : ");
            	Stu_S[i].name=sc.next();
            	Stu_S[i].score=new int[subj_num];

            	for(int j=0; j<subj_num; j++)
            		do{
            			System.out.print(subj[j]+" 점수 : ");
            			Stu_S[i].score[j]=sc.nextInt();
            		} while(!(Stu_S[i].score[j]>=0 && Stu_S[i].score[j]<=100));

            	for(int j=0; j<subj_num; j++)
            		Stu_S[i].score[j]+=Stu_S[i].score[j];

            	for(int j=0; j<subj_num; j++)
            		Stu_S[i].rp=(double)Stu_S[i].score[j]/subj_num;

            	switch((int)Stu_S[i].rp/10){
                	case 10 :
                	case 9 : Stu_S[i].emd=" A"; break;
                	case 8 : Stu_S[i].emd=" B"; break;
                	case 7 : Stu_S[i].emd=" C"; break;
                	case 6 : Stu_S[i].emd=" D"; break;
                	default : Stu_S[i].emd=" E";
            	}
            	
            	
            System.out.println("ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ");
        	}
        	for(int i=0; i<in; i++) Stu_S[i].fod=1;
        	for(int i=0; i<in-1; i++){
            	for(int j=i+1; j<in; j++){
            		for(int l=0; l<subj_num; l++) {
            			if(Stu_S[i].score[l]>Stu_S[j].score[l]) 
            				Stu_S[j].fod++;
            			else if(Stu_S[i].score[l]<Stu_S[j].score[l])
            				Stu_S[i].fod++;
            		}
            	}
        	}
        do {
        	System.out.println("===출력 Menu===");
        	System.out.println("1. 입력순 출력");
        	System.out.println("2. 학번순 출력");
        	System.out.println("3. 석차순 출력");
        	System.out.println("0. 종료");
        	System.out.print("==>");
        	int menu=sc.nextInt();

            	if(menu==0) {
            		System.out.println("정말로 종료하시겠습니까?");
            		char yn=sc.next().toUpperCase().charAt(0);
            		if(yn=='y') {
            			System.out.println("종료히였습니다.");
            			break;
            		}
            		else continue;
            	}
            	else if(menu==1){
            		for(int i=0; i<in; i++) 
            			for(int j=0; j<subj_num; j++)
            				Stu_S[i].print(j);
            	}else if(menu==2){
                	
                	for(int i=0; i<in-1; i++){
                    	for(int j=i+1; j<in; j++){
                        	if(Stu_S[i].num.compareTo(Stu_S[j].num)>0){
                        		Stu_S[in]=Stu_S[i];
                        		Stu_S[i]=Stu_S[j];
                        		Stu_S[j]=Stu_S[in];
                        	}
                    	}
                	}
                	for(int i=0; i<in; i++) 
            			for(int j=0; j<subj_num; j++)
            				Stu_S[i].print(j);
            	}else if(menu==3){
                	
                	for(int i=0; i<in-1; i++){
                    	for(int j=i+1; j<in; j++){
                        	if(Stu_S[i].fod>Stu_S[j].fod){
                        		Stu_S[in]=Stu_S[i];
                        		Stu_S[i]=Stu_S[j];
                        		Stu_S[j]=Stu_S[in];
                        	}
                    	}
                	}
            		for(int i=0; i<in; i++) 
            			for(int j=0; j<subj_num; j++)
            				Stu_S[i].print(j);
            	}
        }while(true);
		}
    }
}
