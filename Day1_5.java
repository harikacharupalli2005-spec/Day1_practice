import java.util.Scanner;

public class Day1_5 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String t1=sc.nextLine();
        String t2=sc.nextLine();


        String [] time1=t1.split(":");
        String [] time2=t2.split(":");

        int h1=Integer.parseInt(time1[0]);
        int m1=Integer.parseInt(time1[1]);
        int s1=Integer.parseInt(time1[2]);
        
        int total=h1*3600+m1*60+s1;


        int h2=Integer.parseInt(time2[0]);
        int m2=Integer.parseInt(time2[1]);
        int s2=Integer.parseInt(time2[2]);

           
        int tota2=h2*3600+m2*60+s2;


        int diff=Math.abs(total-tota2);
        System.out.println(diff);
        sc.close();
    }
}

/*
Sample Input 1:
12:30:15
10:15:10
Sample Output 1:
8105

Sample Input 2:
00:00:10
00:00:20
Sample Output 2:
10
 */