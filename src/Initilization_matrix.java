import java.util.*;

public class Initilization_matrix{
    public static void main(String[] args){

        int check;
        System.out.print("enter the no of nodes:");
        int vert;
        Scanner sc=new Scanner(System.in);
        vert=sc.nextInt();

        boolean[][] arr = new boolean[vert][vert];

        for(int i=0;i<vert;i++){
            for(int j=0;j<vert;j++){
                System.out.printf("If is %d node connect to %d the press 1 if not 0:",i,j);
                check=sc.nextInt();
                if(check==1){
                    arr[i][j]=true;
                }
                else{
                    arr[i][j]=false;
                }
            }
        }

        for(int i=0;i<vert;i++){
            for(int j=0;j<vert;j++){
                if(arr[i][j]==true){
                    System.out.printf("%d is connected to %d",i,j);
                    System.out.println();
                }
            }
        }

    }
}
