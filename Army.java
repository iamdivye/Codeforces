import java.util.Scanner;

public class Army {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int a[]= new int[n];
        for(int i=1;i<n;i++){
            a[i]=in.nextInt();
        }
        int x=in.nextInt();
        int y=in.nextInt(),s=0;
        for(int i=x;i<y;i++)
            s+=a[i];
        System.out.println(s);
    }
    
}
