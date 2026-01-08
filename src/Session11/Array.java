package Session11;

public class Array {
    public static void main(String[] args){
        double [] max_salary = {80000, 6000, 190000, 35000, 75000};
        double [] marks = {80, 12, 5, 78, 34, 56, 77};
        double max = max_salary[0];
        for(int i=0; i<max_salary.length; i++){

            if(max<max_salary[i]){

               max=max_salary[i];
            }
          //  system.out.println(max_salary[i]);

        }
        System.out.println("maximum number in array :   " + max);
    }
}
