public class SumOfN_functional {
       static int  SumOfN( int i ){

         if(i==0){
             return 0;
         }  // we can replace the 0 by 1 , both are correct
         
         else{
             return i + SumOfN( i-1 );
         }
     }
     public static void main(String[] args) {
        int n = 3;
        
        System.out.println("the ans is -- "+ SumOfN(n));
        
    }
}


