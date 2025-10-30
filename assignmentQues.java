
import java.util.Arrays;
import java.util.Scanner;

public class assignmentQues {
    static String words[] = {"zero", "one", "two", "three", "four", 
                             "five", "six", "seven", "eight", "nine"};
    static char[][] L = {
        {},                 // 0 has no mapping
        {},                 // 1 has no mapping
        {'a','b','c'},      // 2
        {'d','e','f'},      // 3
        {'g','h','i'},      // 4
        {'j','k','l'},      // 5
        {'m','n','o'},      // 6
        {'p','q','r','s'},  // 7
        {'t','u','v'},      // 8
        {'w','x','y','z'}
    };

    public static void main(String [] args){
        int arr[] = {2,1,2,2};
        int ans = mergeSort(arr, 0, arr.length-1);
        System.out.print(ans);
       
        // keyCombination("34");
      
    //    int maze[][] = {{ 1, 0, 0, 0 },
    //                    { 1, 1, 0, 1 },
    //                    { 0, 1, 0, 0 },
    //                    { 1, 1, 1, 1 } };
    //     int n = maze.length;
    //     int sol[][] = new int[n][n];
    //     if(ratInMaze(maze, 0, 0, sol)){
    //         System.out.println("Path Found:");
    //         printMaze(sol);
    //     }else{
    //         System.out.print("Path Not Found:");
    //     }


        // String planets[] = {"sun", "earth", "mars", "mercury"};
        // mergeSort(planets, 0, planets.length-1);
        // printStr(planets);

        // int n = 4;
        // towerOfHanoi(n,"A","B","C");
    // System.out.print(stringLength("jeetender"));

        // convertNumber(2019);

    // int arr[] = {3,2,4,5,6,2,7,2,2};
    // int key = 2;
    // indexOccur(0, key, arr);

        // add1ToIntger();

    // swapNum();

    // String st0 = "silent";
    // String st1 = "listen";
    // if(checkAnagrams(st0, st1)){
    //      System.out.println("String is Anagrams");
    // }else{
    //      System.out.println("String is not Anagrams");
    // }

        // checkResult();

        // vowelsRepeated();

    //     int row =2; int col = 3;
    //     int matrix[][] = { {1,4,9},
    //                   {11,4,3} };
    //  System.out.println("Original Matrix:");
    // printTranspose(matrix); 
    
    // int transpose[][] = new int[col][row]; // Note: rows and cols are flipped
    // for(int i=0; i<row; i++){
    //     for(int j=0; j<col; j++){
    //         transpose[j][i] = matrix[i][j];
    //     }
    // }
    // System.out.println("\nTranspose Matrix:");
    // printTranspose(transpose);

    // int[][] nums = { {1,4,9},
    //                  {11,4,3},
    //                  {2,2,3} };

    //    sum2row(nums);
                     
    // int key = 7;
    // int[][] array = { {4,7,8},
    //                   {8,8,7},
    //                 {8,8,7} };
    // countNum(array, key);                  
   
    //     int matrix[][] = new int[3][3];
    //     int n = 3,  m = 3;

    //     Scanner scn = new Scanner(System.in);
    //     for(int i=0; i<n; i++){
    //         for(int j=0; j<m; j++){
    //             matrix[i][j] = scn.nextInt();
    //         }
    //     }
    //      for(int i=0; i<n; i++){
    //         for(int j=0; j<m; j++){
    //             System.out.print(matrix[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
        // int arr[] = {3,6,2,1,8,7,4,5,3,1};
        // countSort(arr);
        // insertionSort(arr);
        // selectionSort(arr);
        // bubbleSort(arr);
        // printArr(arr);
    //  int nums[] = {1,2,3,1};
    //   int nums[] = {1,2,3,4};
    //    int nums[] = {1,1,1,3,3,4,3,2,4,2};
    //  System.out.print(arrayNums(nums));
     
    //  int number[] = {4,5,6,7,0,1,2};
    //  int key = 3;
    //  System.out.println(binaryAlgo(number, key));

    // int prices[] = {7, 6, 4,  3, 1} ;
    // System.out.println(stocksell(prices));

    // int height[] = {4, 2, 0, 3, 2, 5};
    //   System.out.println(trappedWater(height));

    }

// Uppercase 'A' → 65 → 0100 0001  , Lowercase 'a' → 97 → 0110 0001
// 👉 Difference is only one bit (the 5th bit = 32 / 0x20 / 0010 0000).
//   So:To convert uppercase → lowercase, just set the 5th bit to 1

    public static void UperToLower() {
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            char lower = (char)(ch | (1 << 5));  // OR with 32
            System.out.println(ch + " -> " + lower);
        }
    }

    // Add 1 to an integer using Bit Manipulation.(Hint: try using Bitwise NOT Operator)
    //    -x = ~x + 1;         -~x = x + 1 (by replacing x by ~x)
    public static void add1ToIntger(){
        int x = 13;
        System.out.println( +x+ " + " + 1 + " is " + -~x);

        int y = -13;
        System.out.println( +y+ " + " + 1 + " is " + -~y);
    }

    //swap two number without using 3rd variable --XOR operation
    public static void swapNum(){
        int a = 5; int b = 10;
        System.out.println("Before swaping a is: " + a + " and b is " +b);

        a = a^b; // (5^10) = 0101^1010 = 1111(15)
        b = a^b; // (5^10)^10 = 0101(5) = a
        a = a^b; // (5^10)^5 = 1010(10) = b
         System.out.println("After swaping a is: " + a + " and b is " +b);
    }

    // check two strings are anagram or not
    public static boolean checkAnagrams(String st0, String st1){
        st0 = st0.toLowerCase();
        st1 = st1.toLowerCase();

        if(st0.length() != st1.length()){
          return false;
        }
        // convert string to character arrays for check if they are equal or not
        char[] arr1 = st0.toCharArray();
        char[] arr2 = st1.toCharArray();
        if(arr1.length != arr2.length){
            System.out.println("NOT ANAGRAMS");
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
        
    }
    
    public static void bubbleSort(int arr[]){
        for(int turn=0; turn<arr.length-1; turn++){
            for(int j = 0; j<arr.length-1-turn; j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int arr[]){
        for(int i=0; i<arr.length-1;i++){
            int minElement = i;
            for(int j=i+1; j<arr.length;j++){
                while(arr[minElement]>arr[j]){
                    minElement = j;
                }
            }
            int temp = arr[minElement];
            arr[minElement] = arr[i];
            arr[i] = temp;
        }
    }
    public static void insertionSort(int arr[]){
        for(int i = 1; i<arr.length; i++){
            int curr = arr[i];
            int prev = i-1;
            while(prev>=0 && arr[prev]<curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;
        } 
    }
    public static void countSort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }
        int count[] = new int[largest+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }
        int j = 0;
        for(int i=0; i<count.length;i++){
            while(count[i]>0){
              arr[j] = i;
              j++;
              count[i]--;  
            }
        }
    }
    public static void printArr(int arr[]){
        for(int i = 0; i<arr.length; i++){
          System.out.print(arr[i]+ " ");
        }
        System.err.println("");
    }

    public static boolean arrayNums(int nums[]){
        for(int i=0; i<nums.length; i++){
          for(int j=i+1; j<nums.length; j++){
            if(nums[i]== nums[j]){
                return true;
            }
          }
        }
       return false;
    }

// question 2 ......
// Array: [4,5,6,7,0,1,2], Target: 0
// left = 0, right = 6, mid = 3 → nums[mid] = 7
// Left part [4,5,6,7] is sorted
// Is 0 in that range? No → go right
// left = 4, right = 6, mid = 5 → nums[mid] = 1
// Right part [1,2] is sorted
// Is 0 in left part [0]? Yes → go left
// left = 4, right = 4 → nums[mid] = 0 ✅ Found
 
public static int binaryAlgo( int number[], int key){
   int start = 0; int end = number.length-1;

   while(start<=end){
    // find mid of the array
    int mid = (start+end)/2;
    if(number[mid]==key){
        return mid;
    }
    // check if left half is sorted
    if(number[start]<= number[mid]){
        if(number[start]<= key && key<number[mid]){
            // target in left half [4,5,6]
            end = mid-1; 
        }else{
            // target in right half [0,1,2]
            start = mid+1; 
        }
         // check if right half is sorted
    }else{
         if(key> number[mid] && key <= number[mid]){
            // target in left half 
            start = mid+1;
            // target in right half 
        }else{
            end = mid-1;
        }
    }
   }
   return -1;
} 
// Question 3
 public static int stocksell( int prices[]){
    int buyStock = Integer.MAX_VALUE;
    int maxProfit = 0;

    for(int i=0; i<prices.length; i++){
        if(buyStock< prices[i]){
         int profit = prices[i] - buyStock;
         maxProfit = Math.max(profit, maxProfit);
        }
        else{
            buyStock = prices[i]; 
        }
    }
    return maxProfit;
 }
 // Question 4
 public static int trappedWater(int height[]){
    int n = height.length;
    int leftMax[] = new int[n];
    leftMax[0] = height[0];
    for(int i=1; i<n; i++){
        leftMax[i] = Math.max(height[i], leftMax[i-1]);
    }
    int rightMax[] = new int[n];
    rightMax[n-1] = height[n-1];
    for(int i = n-2; i>=0; i--){
        rightMax[i] = Math.max(height[i], rightMax[i+1]);
    }

    int trappedWater = 0;
    for(int i=0; i<n; i++){
        int waterLevel = Math.min(leftMax[i], rightMax[i]);
        trappedWater += waterLevel - height[i];
    }
    return trappedWater;
 }
//Print the number of 7’s that are inthe 2d array.....

 public static void countNum(int array[][], int key){
    int count = 0;
    // for(int i : array){
    for(int i=0; i<array.length; i++){
        for(int j=0; j<array[0].length; j++){
            if(array[i][j] == key){
                count++;
            }
        }
    }
    System.out.print("count of 7 is: " +count);
}
//Print out the sum of the numbers int he second row of the “nums” array......

public static void sum2row(int nums[][]){
    int sum =0;
    for(int j=0; j<nums[0].length; j++){
        sum += nums[1][j];
    }
     System.out.print("sum of the 2nd row is: " +sum );
}

//Write a program to FindTransposeofa Matrix
public static void printTranspose(int matrix[][]){
    for(int i =0; i<matrix.length; i++){
        for(int j=0; j<matrix[0].length; j++){
            System.out.print( matrix[i][j] +" ");
        }
            System.out.println();
    }

}
// Count how many times lowercase vowels occurred in a String entered by the user

public static void vowelsRepeated(){
    System.out.println("Enter a string:");
    Scanner scn = new Scanner(System.in);
    String str = scn.nextLine();

    int count = 0;
    for(int i =0; i<str.length(); i++){
         char ch = str.charAt(i);
        if(ch == 'a'|| ch == 'e'|| ch == 'i'|| ch=='o'|| ch=='u'){
            count++;
        }
    }
    System.out.println("no.of vowels are:" +count);
}
// Question................

public static void checkResult(){
String str="ShradhaDidi";
String str1="ApnaCollege";
String str2="ShradhaDidi";
    System.out.println(str.equals(str1) +" "+str.equals(str2));
  }


  public static void indexOccur(int i, int key, int arr[]){
   if(i == arr.length){
    return;
   }
   if(arr[i] == key){
    System.out.println("Indices are: "+i);
   }
   indexOccur(i+1, key, arr);
  }

  // convert integers to english word
  public static void convertNumber(int n){
    if(n == 0){
        return;
    }
    convertNumber(n/10);
    int digit = n%10;
    System.out.print(words[digit]+" ");

  }
  // find the length of string by recursive method
  public static int stringLength(String str){
    if(str.length() == 0){
        return 0;
    }
    // Recursive case: 1 + length of substring excluding first character
    return 1+stringLength(str.substring(1));
  }

  // tower of hanoi
    public static void towerOfHanoi(int n, String src, String helper, String dest){
        if(n == 1){
            System.out.println("transfer of disk " + n + " from " + src + " to " + dest);
            return;
        }
        // Transfer of disk from source to helper
         towerOfHanoi(n-1, src, dest, helper);
        System.out.println("transfer of disk " + n + " from " + src + " to " + dest);
        // Transfer of disk from helper to destination disk
        towerOfHanoi(n-1, helper, src, dest);

    }
    // Merge Sort to sort an array of String
    public static void printStr(String planets[]){
        for (String planet : planets) {
            System.out.print(planet + " ");
        }
        System.out.println();
    }
    public static void mergeSort(String planets[], int si, int ei){
        //base condition
        if(si>=ei){
            return;
        }
        //mid
        int mid = si+ (ei-si)/2;
        //kaam
        mergeSort(planets, si, mid);
        mergeSort(planets, mid+1, ei);
        merge(planets,si,mid,ei);

    }
    public static void merge(String planets[], int si, int mid, int ei){
        String temp[] = new String[ei-si+1]; // temp arry
        int i = si;
        int j = mid+1;
        int k = 0;

        while(i<=mid && j <= ei){
            if(planets[i].compareTo(planets[j])<=0){
                temp[k++] = planets[i++];
            }else{
                temp[k++] = planets[j++];
            }
        }
        // if elements still remain in left part
        while(i <= mid){
            temp[k++] = planets[i++];
        }
        // if elements still remain in right part
        while(j <= ei){
            temp[k++] = planets[j++];
        }
        // copy to original array
        for(k=0, i=si; k<temp.length; i++,k++){
            planets[i] = temp[k]; 
        }
    }

    // Rat in Maze BackTracking

    public static boolean ratInMaze(int maze[][], int i, int j, int sol[][]){
        int n = maze.length;
        // base case in which (0,0) is 1
        if(i == n-1 && j== n-1 && maze[i][j] == 1){
            sol[i][j] = 1;
            return true;
        } 
        //recursion cases

        if(isSafe(maze, i, j, sol)){
            sol[i][j] = 1; // choose
            // move right
            if(ratInMaze(maze, i, j+1, sol)){
                return true;
            }
            // move down
            if(ratInMaze(maze, i+1, j, sol)){
                return true;
            }
            // move up
            if(ratInMaze(maze, i-1, j, sol)){
                return true;
            }
            // move left
            if(ratInMaze(maze, i, j-1, sol)){
                return true;
            }
            sol[i][j] = 0;  // backtrack: unchoose this cell
           }
           return false;
        }  
    
    public static boolean isSafe(int maze[][], int i, int j, int sol[][]){
        int n = maze.length;
        return (i >= 0 && i < n && j >= 0 && j < n && maze[i][j] == 1 && sol[i][j] == 0);
    }

    public static void printMaze(int maze[][]){
        for (int[] maze1 : maze) {
            for (int j = 0; j<maze.length; j++) {
                System.out.print(maze1[j] + " ");
            }
            System.out.println();
        }
    }

    // Knight tour using backtracking

    // public static boolean knightTour(int grid[][], int r, int c, int n, int expVal ){
    //     //base condition
    //     if(r<0 || c<0 || r>=n|| c>=n || grid[r][c] != expVal){
    //         return false;
    //     }
    //     // // reached last expected value 
    //     if(expVal == n*n-1){
    //         return true;
    //     }
    //     // recursion & backtracking
    //    return knightTour(grid, r-2, c+1, n, expVal+1)||
    //         knightTour(grid, r-1, c+2, n, expVal+1)||
    //         knightTour(grid, r+1, c+2, n, expVal+1)||
    //         knightTour(grid, r+2, c+1, n, expVal+1)||
    //         knightTour(grid, r+2, c-1, n, expVal+1)||
    //         knightTour(grid, r+1, c-2, n, expVal+1)||
    //         knightTour(grid, r-1, c-2, n, expVal+1)||
    //         knightTour(grid, r-2, c-1, n, expVal+1);
    // } 
    // public static void printKN(int grid[][]){
    //     for (int[] grid1 : grid) {
    //         for (int[] grid2 : grid) {
    //             System.out.print(Arrays.toString(grid2) + " ");
    //         }
    //         System.out.println();
    //     }
    // }

    // key Combination by using backtracking
    public static void keyCombination(String D){
        int len = D.length();
        if(len == 0){
            return;
        }
        bfs(0, len, new StringBuilder(), D);
    }
    public static void bfs(int idx, int len, StringBuilder sb, String D){
        if(idx == len){
            System.out.println(sb.toString());
        }else{
               // Translate a digit character into its keypad letters.
        char letter[] = L[Character.getNumericValue(D.charAt(idx))];
        for(int i=0; i<letter.length; i++){
           bfs(idx+1, len, new StringBuilder(sb).append(letter[i]), D);
        }
        } 
    }

    // inversion count brute force and by merge sort method

    public static int mergeSort(int arr[], int si, int ei){
        if(si<ei){
        int mid = si+(ei-si)/2;

        int leftInverCount = mergeSort(arr, si, mid);
        int rightInverCount = mergeSort(arr, mid+1, ei);
        int inverCount = merge(arr, si, ei, mid);

        return leftInverCount +rightInverCount + inverCount;
        }
        return 0;  
    }
    public static int merge(int arr[], int si, int ei, int mid){
        int temp[] = new int[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;
         int inverCount = 0;

         while(i<=mid && j<=ei){
            if(arr[i]<= arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
                inverCount += (mid-i+1); // count the the inversion
            }
            k++;
         }
         while(i<=mid){
            temp[k++] = arr[i++];            
         }
         while(j<=ei){
            temp[k++] = arr[j++];       
         }
         for(k=0, i=si; k<temp.length; k++, i++){
        arr[i] = temp[k];
         }
        return inverCount;
    }

}