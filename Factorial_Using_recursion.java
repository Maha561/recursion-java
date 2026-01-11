public class Factorial_Using_recursion {

    static void factorial(int i, int product){

         if(i == 0){
             System.out.println(product);
             return;
         }
         else{

             factorial( i-1, product * i);



         }
     }

    public static void main(String[] args) {
        int n = 3;

        int product = 1;

        factorial( n,product);



    }
    
}

