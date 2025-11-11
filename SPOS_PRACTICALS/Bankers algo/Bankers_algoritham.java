import java.util.*;

public class Bankers_algoritham {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter no of processes");
        int n =sc.nextInt();
        System.out.println("enter no of recources");
        int m=sc.nextInt();

        int[][] max=new int[n][m];
        int[][] allocation=new int[n][m];
        int[][] need=new int[n][m];
        int[] available = new int[m]; 

        System.out.println("Enter max matrix");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                max[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter allocation matrix");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                allocation[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter available resources");
        for(int i=0;i<m;i++){
                available[i]=sc.nextInt();
            }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                need[i][j]=max[i][j]-allocation[i][j];
            }
        }
        int count=0;
        boolean[] finish=new boolean[n]; 
        int safeseq[]=new int[n];
        while(count<n){ 
            for(int i=0;i<n;i++){
                if(finish[i]){
                    finish[i]=false;
                    break;
                }
                for(int j=0;j<m;j++){
                    if(need[i][j]<available[j]){
                        available[j]+=allocation[i][j];
                        safeseq[count++]=i;
                        finish[i]=true;
                    }
                }
            }
        } 
        System.out.println("need is:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(need[i][j]+", ");
            }
            System.out.println("\n");
        } 
        if(count==n){
        System.out.println("safe sequence is");
        for(int i=0;i<n;i++){
        System.out.println(safeseq[i]);     
            }
        }
        else{
            System.out.println("deadlock occur");
        }

    }
}
