public class classroom {

    public static int factorial(int n){
        if(n < 0){
            return 0;
        }
        else if(n==0 || n==1){
   return 1;
        }
        else {
        return n * factorial(n-1);
        }
    }
    public static void main(String[] args) {
        int n = 5;
      System.out.println("fact of 5: " + factorial(n));
    }
}

// public class Classroom {

//     public static int factorial(int n) {
//         if (n < 0) {
//             return 0;  // factorial of negative numbers not defined
//         } else if (n == 0 || n == 1) {
//             return 1;  // base case
//         } else {
//             return n * factorial(n - 1); // recursive call
//         }
//     }

//     public static void main(String[] args) {
//         int n = 5;
//         System.out.println("Factorial of " + n + " is: " + factorial(n));
//     }
// }
