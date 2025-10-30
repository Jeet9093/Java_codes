public class demo {
    public static int factorial(int n){
        int fact = 1;

        for(int i =1; i<=n; i++){
            fact = fact*i;
        }
        return fact;
    }
    public static int biocoffi(int n, int r){
       int fact_n = factorial(n);
       int fact_r = factorial(r);
       int fact_nmr = factorial(n-r);
       
       int biocoffi = fact_n/(fact_r * fact_nmr);
       return biocoffi;
    }

    public static boolean isPrime(int n){
        boolean isPrime = true;
        for(int i= 2; i<=Math.sqrt(n); i++){
            if(n%i == 0){
                isPrime= false;
                break;
            } }
        return isPrime;
    }

    public static void primeInRange(int n){
        for(int i=2; i<=n; i++){
            if(isPrime(i)){
                System.out.print(i+ " ");
            } }
        System.out.println();
    }
    
    public static void binToDec(int num){
        int mynum = num;
        int pow = 0;
        int dec = 0;

        while(num>0){
            int lastdigit = num %10;
            dec = dec + (lastdigit * (int)Math.pow(2, pow));

            pow++;
            num = num/10;
        }
        System.out.println("decimal of "+ mynum+ " = " + dec);
    }

    public static void decToBin(int num){
        int mynum = num;
        int pow = 0;
        int binNum = 0;

        while(num>0){
            int rem = num %2;
            binNum = binNum + (rem * (int)Math.pow(10, pow));

            pow++;
            num = num/2;
        }
        System.out.println("decimal of "+ mynum+ " = " + binNum);
    }

    public static boolean isPalindrome( int num){
        int palindrome = num;
        int rev = 0;

        while(palindrome>0){
            int remainder = palindrome%10;
            rev = rev*10 + remainder;
            palindrome = palindrome/10;
        }
        if(num ==rev ){
            return true;
        }
        return false;
    }
//HOLLOW RECTANGLE

    public static void hollow_rectangle(int row, int col){
        // outer shell means no. of rows or no. of lines
        for(int i= 1; i<=row; i++){
            // no. of columns
            for(int j=1; j<=col; j++){
                // boundary conditions for star 
                if(i==1 || i==row || j==1 || j==col){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }  

    }

    // INVERTED & ROTATED HALF-PYRAMID
    public static void Half_Pyramid(int n){
        // outer shell means no. of lines
        for(int i= 1; i<=n; i++){
            // for spaces
            for(int j=1; j<=n-i; j++){
                 System.out.print(" ");
            }
                //  conditions for star 
                for(int j=1; j<=i; j++){
                     System.out.print("*");
                }  
            System.out.println();
        } 
    }
    
    //INVERTED HALF-PYRAMID WITH NUMBERS
     public static void InvHalf_Pyramid(int n){
        // outer shell means no. of lines
        for(int i= 1; i<=n; i++){
            //  conditions for star 
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j+" ");
            } 
            System.out.println();
        }  
    }

//FLOYD'S TRIANGLE 

   public static void flyod_Tri(int n){
    int counter = 1;
        // outer shell means no. of lines
        for(int i= 1; i<=n; i++){
            //  conditions for star 
            for(int j=1; j<=i; j++){
                System.out.print(counter+" ");
                counter++;
            } 
            System.out.println();
        }  
    }
//HALF TRIANGLE

    public static void TRIANGLE(int n){
        for(int i= 1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if((i+j) % 2 == 0){
                    System.err.print(" 1 ");
                }else{
                    System.err.print(" 0 ");
                }
            }
            System.err.println(" ");
        }
    }
//BUTTERFLY PATTERN

    public static void butterfly_pattern(int n){
       for(int i=1; i<=n; i++){
         //stars --i
        for(int j=1; j<=i; j++){
           System.out.print("*");
        }
        // spaces -2*(n-i)
        for(int j=1; j<=2*(n-i); j++){
           System.out.print(" ");
        }
        //stars
        for(int j=1; j<=i; j++){
           System.out.print("*");
        }
        System.out.println();
       }
       //2nd half

        for(int i=n; i>=1; i--){
         //stars --i
        for(int j=1; j<=i; j++){
           System.out.print("*");
        }
        // spaces -2*(n-i)
        for(int j=1; j<=2*(n-i); j++){
           System.out.print(" ");
        }
        //stars
        for(int j=1; j<=i; j++){
           System.out.print("*");
        }
         System.out.println();
       }    
    }
    //SOLID RHOMBUS
    public static void rhombus(int n){
        for(int i=1; i<=n; i++){
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // HOLLOW RHOMBUS 
     public static void HOLLOW_rhombus(int n){
        for(int i=1; i<=n; i++){
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=n; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // DIAMOND PATTERN

    public static void diamond_pattern(int n) {
        for(int i=1; i<=n; i++){
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print("  ");
            }
            //stars
            for(int j=1; j<= (2*i-1); j++){
                System.out.print(" *");
            }
            System.out.println();
        }
        //2nd half
        for(int i=n; i>=1; i--){
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print("  ");
            }
            //stars
            for(int j=1; j<= (2*i-1); j++){
                System.out.print(" *");
            }
            System.out.println();
        }  
    }

    public static void main(String[] args) {
     diamond_pattern(5);
     

        // System.out.println("Enter a Number");
        // Scanner scn = new Scanner(System.in);
        // int palindrome = scn.nextInt();
         
        // if(isPalindrome(palindrome)){
        //     System.out.println("Number "+ palindrome+ " is a palidrome");
        // }else{
        //     System.out.println("Number "+ palindrome+ " is not a palidrome");
        // }

        }
}
    // public static int multiply(int a, int b){
    //  int product = a*b;
    //  return product;
    // }
    // int a = 5;
        // int b = 78;
        // int prod = multiply(a, b);
        // System.out.println("product is = " + prod);
        // prod = multiply(290, 785);
        // System.out.println("product is = " + prod);

 // Scanner scn = new Scanner(System.in);
        // int age = scn.nextInt();
        // System.out.println(age);
        // if(age>=18){
        //    System.out.println("can vote"); 
        // }else if(age>13 && age>18){
        //     System.out.println("go school");
        // }else{
        //      System.out.println("can not vote");
        // }

        // int counter = 1;
        // int range = scn.nextInt();
        // while(counter<=range){
        //     System.out.println(counter);
        //     counter++;
        // int num = 10899;
        // int rev = 0;
        // while(num>0){
        //     int lastdigit = num%10;
        //     rev = (rev*10 + lastdigit);   
        //     num = num/10; // }
        // System.out.println(rev);

        // int n =7;
        // for (int line=1; line<=4; line++ ){
        //     for( int num=1; num<=line; num++){ 
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // int n=7;
        // char ch= 'A';

        // for(int line=1; line<=n; line++){
        //     for(int chars=1; chars<=line; chars++){
        //         System.out.print(ch);
        //         ch++;
        //     }
        //     System.out.println();
        // }
