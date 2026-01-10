import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Bfs {
    public static void main(String[] args){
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

        ArrayList<Integer> bfs=new ArrayList<>();
        boolean[] vis =new boolean[node];
        Queue<Integer> seq=new LinkedList<>();

        seq.add(0);
        vis[0]=true;

        while(!seq.isEmpty()){
            int temp=seq.poll();
            bfs.add(temp);
            for(int it:arr.get(temp)){
                if(!vis[it]){
                    vis[it]=true;
                    seq.add(it);
                }
            }

        }
        System.out.println("bfs");
        for(int x:bfs){
            System.out.println(x);
        }




    }
}
