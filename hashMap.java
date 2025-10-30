import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class hashMap{                     // String & HASHING
   public static void main(String[] args) {
   HashMap<String, Integer> hm = new HashMap<>();
   //put o(1);
   hm.put("jeet",104);
   hm.put("amit", 345);
   hm.put("aryan", 111);

//    Set<String> keys = hm.keySet();
   Set<Entry<String, Integer>>keys = hm.entrySet();

   System.out.println(keys);
//    for (String k : keys) {
//     System.out.println("key:" +k+ ", value=" + hm.get(k));
//    }
//    System.out.println(hm);
// //    hm.clear();
//     System.out.println(hm.size());
// // Get o(1);
//    int pop = hm.get("aryan");
//    System.out.println(pop);
// // ContainsKey o(1)
// System.out.println(hm.containsKey("chirag"));   
// // remove o(1)
// System.out.println(hm.remove("jeet"));
// System.out.println(hm);
// hm.clear();


    // System.out.println(fastExpo(4, 3));  

    //  System.out.println(countSetBits(15));
        
        //   System.out.println(updateBit(10, 2, 1));
        
        // System.out.println( clearIntBit(10, 1));

        // System.out.println( setIntBit(5, 1)); // 10,2

    //    System.out.println( getIth(13, 1));

    //    evenOrOdd(12);
    //    evenOrOdd(9);
    //    evenOrOdd(26);

    //     String fruits[] = {"aaple", "litchi","pineapple"};
    //     String largest = fruits[0];
    //    for(int i=0; i<fruits.length; i++){
    //     if(largest.compareTo(fruits[i]) < 0 ){
    //         largest = fruits[i];
    //     }

//    String str1 = "abbbcccdeeef";
//    System.out.println(compressString(str1));
//    System.out.println(compressString1(str1));

    // String str = "Hello i am jeetender singh";

    // System.out.println(upperCase(str));
       
    // System.out.println(largest);

    //    String path = "WNEENESENNN";
    //    System.out.println(path.substring(0, 5));

    //    System.out.println(getShortPath(path));

        // String str = "racingcar";
        // System.out.print(palidrome(str));

        // Scanner scn = new Scanner(System.in);
        // // String str1 = scn.nextLine();
        // // String str2 = scn.nextLine();
        // String firstName = "jeet";
        // String lastName = "Singh";
        // String fullName = firstName+ " "+lastName;

        // System.out.println(fullName);
        // System.out.println(fullName.length());
        // System.out.println(fullName.charAt(5));
    }
    // HashMap Implemantation
    


    // fast exponentiation a^n
    public static int fastExpo(int a, int n){
        int ans = 1;

        while(n>0){
            if((n & 1) !=0 ){
                ans = ans*a;
            }
            a = a*a;
            n = n>>1;
        }
        return ans;
    }

    // count no of set bits(1's) present in binary number
    public static int countSetBits(int n){
        int count = 0;
        while(n>0){
            if((n&1) != 0){
                count++;
            }
            n = n>>1; // right side shift till n=0
        }
        return count;// no of 1's in binary number
    }

    //update ith bit in which we check if new bit is 0,1 then use clearbit or setbit method
    public static int updateBit(int n, int i, int newBit){
        // if(newBit == 0){
        //     return clearIntBit(n, i);
        // }else{
        //     return setIntBit(n, i);
        // }

        n = clearIntBit(n, i);// first clear the ith bit
        int bitMask = newBit<<i; // it says if newbit = 0 then update remain same if newbit = 1 the it update using setbit method
        return n | bitMask;

    }

    //clear ith bit in which AND operation perform bw original and inverted bitmask.
    public static int clearIntBit(int n, int i ){
        int bitMask = ~(1<<i); // invert of ->(1101)-> 0010. 
        return n & bitMask;
    }

    // set ith bit in which OR operation perform bw original and bitmask.
    public static int setIntBit(int n, int i){
        int bitMask = 1<<i; // left shift
        return n|bitMask;
    }

// get ith bit means determine the ith value of number  
    public static int getIth(int n , int i){
        int bitMask = 1<<i;
         if((n & bitMask) == 0){
            return 0;
        }else{
            return 1;
        }
    }

//check if number even or odd by bit manipulation
    public static void evenOrOdd(int n){
        int bitMask = 1;
        if((n & bitMask) == 1){
            System.out.println("odd number");
        }else{
            System.out.println("even number");
        }
    } 

// change to upper case each element of string

   public static String upperCase( String str){
    StringBuilder sb = new StringBuilder("");
     char ch = Character.toUpperCase(str.charAt(0));
     sb.append(ch);

     for(int i=1; i<str.length(); i++){
        if(str.charAt(i) == ' ' &&  i<str.length()-1){
            sb.append(str.charAt(i));
            i++;
            sb.append(Character.toUpperCase(str.charAt(i)));
        }
        else{
            sb.append(str.charAt(i));
        }
     }
     return sb.toString();
    
   }

   // string compression without stringbuilder
    public static String compressString1(String str1){
    String newstr = "";

    for(int i = 0; i<str1.length(); i++){
        Integer count = 1;
        while(i< str1.length()-1 && str1.charAt(i) == str1.charAt(i+1)){
            count++;
            i++;
           
        }
        newstr += str1.charAt(i);
        if(count>1){
        newstr += count.toString();
        }
    }
    return newstr;
   }

//    string compression  with stringbuilder
   public static String compressString(String str1){
    StringBuilder sb = new StringBuilder("");

    for(int i = 0; i<str1.length(); i++){
        Integer count = 1;
        while(i< str1.length()-1 && str1.charAt(i) == str1.charAt(i+1)){
            count++;
            i++;
           
        }
        sb.append(str1.charAt(i));
        if(count>1){
        sb.append(count);
        }
    }
    return sb.toString();
   }

    public static boolean palidrome(String str){
        int n = str.length();
        for(int i = 0; i<n/2; i++){
            if(str.charAt(i) != str.charAt(n-1-i)){
              return false;
            }
        }
        return true;
    }

    public static float getShortPath(String path){
        int x=0; int y=0;
        for(int i=0; i<path.length();i++){
            int dir = path.charAt(i);

            if(dir == 'E'){
            x++;
        }
        //for west
           else if(dir == 'W'){
            x--;
        }
        //for north
         else if(dir == 'N'){
            y++;
        }
        // for south
           else if(dir == 'S'){
            y--;
        }
        }
        int X1 = x*x;
        int Y1 = y*y;
        return (float) Math.sqrt(X1 + Y1);
        
    } 
}