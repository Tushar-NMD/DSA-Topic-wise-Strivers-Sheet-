public class Arraypartion {
    public static void main (String args[]){
       double salary [] = {1000,2000,3000,4000};

       System.out.println(partion(salary));
    }

    public static double partion(double salary[]){
        double max = salary[salary.length -1];
        double min = salary[salary.length - salary.length];
          
       double sum = 0.0;
       for(int i=0; i<salary.length; i++)
       {
        if(salary[i]!= max && salary[i]!=min)
          sum = sum + salary[i];
       }
       sum = sum / (salary.length -2);
       return sum;

    }
    
}
