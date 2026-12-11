import java.util.Scanner;

public class keysandlockers {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        for(int i=0;i<t;i++){
            int n=in.nextInt();
            int a;
            int min=Integer.MAX_VALUE;
            for(int j=0;j<n;j++){
                a=in.nextInt();
                if(a%3!=2){
                    if(a<min)
                        min=a;
                }
            }
            if(min==Integer.MAX_VALUE)
                System.out.println("-1");
            else
                System.out.println(min);

        }
    }
}
