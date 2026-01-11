// sum of n numbers
// for example lets say n = 3 , so 1+2+3 =6 which is called sum of n numbers.
//  now lets using recursion
//  there are two ways
// 1. parameter 2. functional

// here lets see parameter way




public class SumOfN_UsingParameter {

    static void sumOfN(int i,int sum){

        if(i<1){
            System.out.println(sum);
            return;
        }
        else{
            sumOfN(i-1,sum+i);
        }

    }
    

    public static void main(String[] args) {

        int sum = 0;
        int n = 3;


        sumOfN(n,sum);


    }
}

