import java.util.*;

public class Initilization_List {
    public static void main(String[] args) {

        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
        int node;
        int check;
        System.out.print("enter the nodes:");
        Scanner sc =new Scanner(System.in);
        node=sc.nextInt();

        for(int i=0;i<node;i++){
            arr.add(new ArrayList<>());
        }

        for(int i=0;i<node;i++){
            for(int j=0;j<node;j++){

                System.out.printf("if %d is connceted to %d the press 1 other wise press any:",i,j);
                check=sc.nextInt();

                if(check==1){
                     arr.get(i).add(j);
                     check=0;
                }
            }
        }

        for(int i=0;i<node;i++){
            for(int it:arr.get(i)){
                System.out.printf("%d conneted to %d",i,it);
                System.out.println();
            }
        }

    }

}