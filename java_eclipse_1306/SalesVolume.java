package java_eclipse_1306;
import java.util.Scanner;
public class SalesVolume {
   public static void main(String[] args) {
	   try (Scanner sc = new Scanner(System.in)) {
		int[][] volume=new int[3][14];
		   for(int i=0; i<volume.length; i++) {
			   System.out.print((2018+i)+"년도 : ");
			   for(int j=0; j<volume[i].length-2; j++)
				   volume[i][j]=sc.nextInt();
		   }
		   for(int i=0; i<volume.length; i++) {
			   for(int j=0; j<volume[i].length-2; j++)
				   volume[i][12]+=volume[i][j];
			   if(i!=0) volume[i][13]=volume[i-1][13]+volume[i][12];
			   else volume[i][13]=volume[i][12];
		   }
		   for(int i=1; i<=12; i++) System.out.printf("%7s",(i+"월"));
		   System.out.printf("%7s","년간판매량");
		   System.out.printf("%7s\n","누적판매량");
		   for(int i=0; i<volume.length; i++) {
			   for(int j=0; j<volume[i].length; j++)
				   System.out.printf("%7d", volume[i][j]);
			   System.out.println();
		   }
	}
   }
}
