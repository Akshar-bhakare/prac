import java.security.PublicKey;
import java.util.*;

public class FIFO{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int pointer=0; int pagehit=0; int pagefault=0;
        
        System.out.println("enter no of pages");
        int m=sc.nextInt();
        System.out.println("enter All pages");
        int[] ref_length=new int[m];
        for(int i=0;i<m;i++){
            ref_length[i]=sc.nextInt();
        }
        System.out.println("enter no of frames");
        int n=sc.nextInt();
        int[] buffer=new int[n];
        int[][] memory_layout=new int[m][n];

        for(int i=0;i<n;i++){
            buffer[i]=-1;
        }
        
        for(int i=0;i<m;i++){
            int search=-1;
            for(int j=0;j<n;j++){
                if(buffer[j]==ref_length[i]){
                search=j;
                pagehit++;
                break;
                }
            }
            if(search==-1){
                buffer[pointer]=ref_length[i];
                pagefault++;
                pointer++;
                if(pointer==n){
                    pointer=0;
                }
            }
            for(int j=0;j<n;j++){
                memory_layout[i][j]=buffer[j];
            }
        }
        System.out.println("\nMemory Layout :");
        for(int j=0;j<n;j++){  
         System.out.print("Frame " + (j+1) + ": ");
        for(int i=0;i<m;i++){  
        if(memory_layout[i][j] != -1)
            System.out.print(memory_layout[i][j] + " ");
        else
            System.out.print("  "); 
    }
    System.out.println();
}


        System.out.println("fault="+pagefault);
        System.out.println("hit="+pagehit);

    }
}