//package .vscode.Greedy;

import java.util.Arrays;

public class FractionalKnapsack {
    public static void main(String[] args){
      
        int[] values = {60, 100, 120};
        int[] weight = {10, 20, 30};
        int capacity = 50;

        int n = values.length;

        double ratio[][] = new double[n][2];

        for(int i = 0; i < n; i++)
        {
              ratio[i][0] = (double) values[i]/weight[i];

              ratio[i][1] = i;
        }
        Arrays.sort(ratio, (a , b) -> Double.compare(b[0], a[0]));
        double totalValues = 0;
        for(int i = 0; i < n; i++)
        {
             int index = (int) ratio[i][1];

            if(capacity >= weight[index])
            {
               totalValues = totalValues + values[index];
               capacity = capacity - weight[index];
            }else{
                totalValues = totalValues + ratio[i][0] * capacity;
                break;
            }
        }
        System.out.println(totalValues);
    }
}
