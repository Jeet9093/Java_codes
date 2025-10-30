import java.util.*;
public class Main{                              // ArrayList , Recurssion, Merge & Quick sort, BackTracking

    //pair sum-II by 2-pointer
    public static boolean pairsum2(ArrayList<Integer>list, int target){
        int bp = -1;
        int n = list.size();
        for(int i=0; i<n; i++){
            if(list.get(i) > list.get( i+1) ){ // break point
                bp = i;
                break;
            }
        }
        int lp = bp+1; // smallest(left pointer) 
        int rp = bp; // largest(right pointer)
        while(lp != rp){
            //case1
            if(list.get(rp) + list.get(lp) == target){
                System.out.println(list.get(rp)+ ","+ list.get(lp));
                return true;
            }else if(list.get(rp) + list.get(lp) > target){
                rp = (rp+n-1)%n; // move rp left:⬅️(goes to the previous element, wrapping around)
            }else{
                lp = (lp+1)%n; // move lp right:➡️(goes to the next element, wrapping around))
            }
        }
        return false;
    }

    // pair sum-I by 2-pointer
    public static boolean pairSum( ArrayList<Integer> list, int target){
        int start = 0; int last = list.size()-1;
        while(start != last){
            if(list.get(start) + list.get(last) == target){
                System.out.println(list.get(start)+ ","+ list.get(last));
                return true;
            }else if(list.get(start) + list.get(last) > target){
                last--;
            }else{
                start++;
            }
            
        }
        return false;
    }
    // swap two number by 2-pointers method
    public static void swapNo(ArrayList<Integer> list, int indx1, int indx2 ){
        int temp = list.get(indx1);
        list.set(indx1, list.get(indx2));
        list.set(indx2, temp);
    }
    // recursive fun for print number in decreasing order.
    public static void decFun(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        System.out.print(n +" ");
        decFun(n-1);
    }
     // recursive fun for print number in increasing order.
    public static void incFun(int n){
        if(n == 1){
            System.out.print(1+" ");
            return;
        }
        incFun(n-1);
        System.out.print(n +" ");  
    }
// factorial by recursion
public static int factNo(int n){
    if(n == 0){
        return 1;
    }
    int fnm = factNo(n-1);
    int fact = n*fnm;
    return fact;
}

// fibonacci series by recursion
public static int fiboSeries(int n){
    if(n == 1 || n == 0){
        return n;
    }
    int fn1 = fiboSeries(n-1);
    int fn2 = fiboSeries(n-2);
    int fibo = fn1 + fn2;
    return fibo;
}

//is Array is Sorted by recursive method
public static boolean isSorted(int arr[], int i){
    if(i == arr.length-1){
        return true;
    }
    if(arr[i] > arr[i+1]){
        return false;
    }
   return isSorted(arr, i+1);
}

// return index of first occurence of element  in the array
public static int firstOccur(int arr[], int key, int i){
    if(i == arr.length-1){
        return -1;
    }
    if(arr[i] == key){
        return i;
    }
    return firstOccur(arr, key, i+1);
}  
// last occurence element index return
public static int lastOccur(int arr[], int key, int i){
    if(i == arr.length){
        return -1;
    }
    int isFound = lastOccur(arr, key, i+1);
    if(isFound == -1 && arr[i] == key){
        return i;
    }
    return isFound;
}
// power(X^n) by recursion
public static int power(int x, int n){        //O(n)
    if(n == 0){
        return 1;
    }
    // int xn1 = power(x, n-1);
    // int powN = x * xn1;
    // return powN;
    return x*power(x, n-1);
}
// optimized version power(X^n) by recursion
public static int pow(int x, int n){  //O(logn)
    if(n == 0){
        return 1;
    }
    int halfPower = pow(x, n/2);
    int halfPowSquare = halfPower * halfPower;

    // if n is odd
    if( n%2 != 0){
        halfPowSquare = x * halfPowSquare;
    }
    return halfPowSquare;
}
// tiling problem 
public static int tilingProblem(int n){
    if(n == 0 || n == 1){
        return 1;
    }
    int fnm1 = tilingProblem(n-1);
    int fnm2 = tilingProblem(n-2);
    int totalWays = fnm1 + fnm2;
    return totalWays;
}
//remove duplicates from string
public static void removeDuplicate(int i,String str, StringBuilder newStr, boolean map[]){
   if(i == str.length()){
    System.out.println(newStr);
    return;
   }
   char currChar = str.charAt(i);
   if(map[currChar - 'a'] == true){
    //duplicates skip---
    removeDuplicate(i+1, str, newStr, map);
   }
    else{
        // store in stringBuilder
    map[currChar - 'a'] = true;
    removeDuplicate(i+1, str, newStr.append(currChar), map);
    
   }
}
// friend pairing problem 
public static int pairProblem(int n){
    if (n==1 || n==2){
        return n;
    }
    int fnm1 = pairProblem(n-1); // single friend
    int fnm2 = pairProblem(n-2); // pair 
    int totalWays = fnm1 + fnm2*(n-1);
    return totalWays;
}
// binay string problem -- in which we can't put consecutive one's(1) here.
public static void stringProblem(int n, String str, int lastPlace){
    if(n==0){
        System.out.println(str);
        return;
    }
    stringProblem(n-1, str+"0", 0);  // 0 is always at the last place condition
    if(lastPlace == 0){
        stringProblem(n-1, str+"1", 1); // if 0 is at last place then we can put 1 
    }
}    

 // Merge Sort

public static void printArr(int arr[]){
    for(int i=0; i<arr.length; i++){
       System.out.print(arr[i]+ " ");
    }
    System.out.println();
 }
 public static void mergeSort(int arr[], int si, int ei){
    // base condition
    if(si >= ei){
        return;
    }
    int mid = si+(ei-si)/2;
    mergeSort(arr, si, mid);
    mergeSort(arr, mid+1, ei);
    mergeFun(arr, si, mid, ei);

 }
 public static void mergeFun(int arr[], int si, int mid, int ei){
    //left(0,3)= 3 [4 element] , right(4,6)= 2 (3 element)
    int temp[] = new int[ei-si+1];
    int i = si; // iteration of left side
    int j = mid+1; // iteration of right side
    int k = 0;  // iteration of temp arr

    while(i<=mid && j<=ei){
        if(arr[i] < arr[j]){
            temp[k] = arr[i];
            i++;
        }else{
            temp[k] = arr[j];
            j++; 
        }
        k++;
    }
    // left side element still remaining
    while(i<=mid){
        temp[k] = arr[i];
        k++; i++;
    }
     // right side element still remaining
    while(j<=ei){
        temp[k] = arr[j];
        k++; j++;
    }
    // copy to original array
    for(k=0, i=si; k<temp.length; k++, i++){
        arr[i] = temp[k];

    }
}
// Quick sort
public static void quickSort(int arr[], int si, int ei){
    if(si>=ei){
      return;
    }
    int pIdx = partition(arr, si, ei);
    quickSort(arr, si, pIdx-1); // left part
    quickSort(arr, pIdx+1, ei); // right part
   
}

public static int partition(int arr[], int si, int ei){
    int pivot = arr[ei]; // last element
    int i = si-1; // make place for elements smaller than pivot

    for(int j=si; j<ei; j++){
        if(arr[j] <= pivot){
            i++;
            //swap
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;    

        }
    }
    i++;
    int temp = pivot;
    arr[ei] = arr[i];
    arr[i] = temp; 
    return i; // return index of pivot element
}
// search the element in sorted and rotated array
public static int search(int arr[], int tar, int si, int ei){
    if(si>ei){
        return -1;
    }
    // kaam
    int mid = si+(ei-si)/2;
    // System.out.println(mid);
    // case found
    if(arr[mid] == tar){
        return mid;
    }
    // mid on line L1
    if(arr[si] <= arr[mid]){
       if(tar >= arr[si] && tar<= arr[mid]){
        return search(arr, tar, si, mid-1);
       }else{
        return search(arr, tar, mid+1, ei);
       }
    }else{          // mid on line L2
         if(tar >= arr[mid] && tar<= arr[ei]){
            return search(arr, tar, mid+1, ei);
         }else{
            return search(arr, tar, si, mid-1);
         }
    }
}
// Find subsets of String(abc) by backtracking
public static void findSubsets(String str, int i, String ans){
    if(i == str.length()){
      if(ans.length() == 0){
        System.out.println("null");
      }else{
          System.out.println(ans);
      }
      return;
    }
    // when choice is yes
    findSubsets(str, i+1, ans+str.charAt(i));
    // when choice is No
    findSubsets(str, i+1, ans);
}
// find permutation and print String(abc)
public static void findPermutation(String str, String ans){
    if(str.length()==0){
        System.out.println(ans);
        return;
    }
    for(int i=0; i<str.length(); i++){
        char curr = str.charAt(i);
        String newStr = str.substring(0,i) + str.substring(i+1);
        findPermutation(newStr, ans+curr);
    }
}
// N-Queen problem
public static boolean isSafe(char board[][], int row, int col){
    // vertical dir
    for(int i = row-1; i>=0; i--){
       if (board[i][col] == 'Q') {
          return false;  
       } 
       
    }
    // diagonal left
    for(int i = row-1, j=col-1; i>=0 && j>=0; i--,j--){
         if (board[i][j] == 'Q') {
          return false;  
       } 
    }
    // diagonal right
    for(int i = row-1, j=col+1; i>=0 && j<board.length; i-- ,j++){
        if (board[i][j] == 'Q') {
          return false;  
       } 
    }
    return true;

}
public static void nQueen(char board[][], int row){
    // base
    if(row == board.length){
        printBoard(board);
        return;
    }
    // column loop
    for(int j=0; j<board.length; j++){
        if(isSafe(board, row, j)){
            board[row][j] = 'Q';
            nQueen(board, row+1); // reucsive call
            board[row][j] = 'x'; // during backtracking    
        }
        
    }

}
public static void printBoard(char board[][]){
    System.out.println("-----------chess board-------------");
     for(int i=0; i<board.length; i++){
            for(int j=0; j<board.length; j++){
                System.out.print(board[i][j]+" ");
            }
             System.out.println();
        }
}

// find the no of ways to rech end cell of n*m grid
public static int gridWays(int n, int m, int i, int j){
    // base cond
    if(i==n-1 && j==m-1){
        return 1;
    }
    else if(i==n || j==m){
        return 0;
    }
    int w1= gridWays(n, m, i+1, j);
    int w2 = gridWays(n, m, i, j+1);
    return w1+w2;
} 

// sudoku solver code only one possible soln
public static boolean isSafe(int sudoku[][], int row, int col, int digit){
    // when row are same
    for(int i=0; i<=8; i++){
        if(sudoku[i][col] == digit){
            return false;
        }
    }
    // when col are same
    for(int j=0; j<=8; j++){
        if(sudoku[row][j] == digit){
            return false;
        }
    }
    int sr = (row/3)*3;
    int sc = (col/3)*3;
    // 3*3 grid
    for(int i=sr; i<sr+3; i++){
        for(int j = sc; j<sc+3; j++){
            if(sudoku[i][j] == digit){
                return false;
            }
        }
    }
    return true;
}

public static boolean sudokuSolver(int sudoku[][], int row , int col){
     //base condition
     if(row == 9){
        return true;
     }
     // recursion
     int nextRow = row, nextCol = col+1;
     if(col+1 == 9){
        nextRow = row+1;
        nextCol = 0;
     }
     if(sudoku[row][col] !=0 ){
        return sudokuSolver(sudoku, nextRow, nextCol);
     }
     for(int digit=1; digit<=9; digit++){
        if(isSafe(sudoku, row, col, digit)){
            sudoku[row][col] = digit;
            if(sudokuSolver(sudoku, nextRow, nextCol)){
            return true;     // soln exist
        }
        }
        sudoku[row][col] = 0; 
     }
     return false;
}
public static void printSudoku(int sudoku[][]){
    for(int i=0; i<9; i++){
        for(int j=0; j<9; j++){
            System.out.print(sudoku[i][j]+" ");
        }
        System.out.println();
    }
}

    public static void main(String[] args){
        // int sudoku[][] = {{0,0,8,0,0,0,0,0,0},
        //                  {4,9,0,1,5,7,0,0,2},
        //                  {0,0,3,0,0,4,1,9,0},
        //                  {1,8,5,0,6,0,0,2,0},
        //                  {0,0,0,0,2,0,0,6,0},
        //                  {9,6,0,4,0,5,3,0,0},
        //                  {0,3,0,0,7,2,0,0,4},
        //                  {0,4,9,0,3,0,0,5,7},
        //                  {8,2,7,0,0,9,0,1,3},
        // };
        // if(sudokuSolver(sudoku, 0, 0)){
        //     System.out.print("Solution Exist\n");
        //     printSudoku(sudoku);
        // }else{
        //    System.out.print("Solution Not Exist"); 
        // }

    //  int n=4, m=3;
    //  System.out.println(gridWays(n,m,0,0));

        // int n = 4;
        // char board[][] = new char[n][n];
        // //intialize
        // for(int i=0; i<n; i++){
        //     for(int j=0; j<n; j++){
        //         board[i][j] = 'x';
        //     }
        // }
        // nQueen(board, 0);

        // findPermutation("abc", "");

        // findSubsets("abc", 0, "");

        // int tar = 1;
        // int arr[] = {4,5,6,7,1,2};
        // int tarIdx = search(arr, tar, 0, arr.length-1);
        // System.out.println(tarIdx);


    // int arr[] = {6,3,9,5,2,8};
    // quickSort(arr, 0, arr.length-1);
    //  mergeSort(arr, 0, arr.length-1);
    //  printArr(arr);

    //   stringProblem(3, " ", 0);  // 000 001 010 100 101

    // System.out.println(pairProblem(3));

        // String str = "jeetendersingh";
        // removeDuplicate(0, str, new StringBuilder(""), new boolean[26]);

    // System.out.println(tilingProblem(5));

    //  System.out.println(pow(2 , 9));

    //    System.out.println(power(2, 5));

        // int arr[] = {5,2,2,5};
    //   System.out.println(lastOccur(arr, 5, 0));

    //    System.out.println(firstOccur(arr, 5, 0)) ;

    //  int arr[] = {1,2,3,7,4,5};
    //  System.out.println(isSorted(arr, 0));

        // int n = 10;
    //     System.out.println(fiboSeries(23));
    //     System.out.println(fiboSeries(24));
    //  System.out.println(fiboSeries(25));

        // System.out.println(factNo(n));
       
        // incFun(n);
    //    decFun(n);


    //  ArrayList<Integer> list = new ArrayList<> ();
    //     list.add(11);
    //     list.add(15);
    //     list.add(6);
    //     list.add(8);
    //     list.add(9); 
    //     list.add(10); 
    //      int target = 16;
    //     System.out.println(pairsum2(list, target));

        //  int target = 10;
        // System.out.println(pairSum(list, target));
        
//     ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//     ArrayList<Integer> list1 = new ArrayList<> ();
//     ArrayList<Integer> list2 = new ArrayList<> ();
//     ArrayList<Integer> list3 = new ArrayList<> ();

//     for(int i=1; i<=5; i++){
//         list1.add(i*1); // 1 2 3 4 5
//         list2.add(i*2); // 2 4 6 8 10
//         list3.add(i*3); // 3 6 9 12 15
//     }
//     mainList.add(list1);
//     mainList.add(list2);
//     mainList.add(list3);
//     System.out.println(mainList);
// // Nested loops
// for(int i=0; i<mainList.size();i++){
//     ArrayList<Integer> currList = mainList.get(i);
//     for(int j=0; j<currList.size(); j++){
//         System.out.print(currList.get(j) + " ");
//     }
//     System.out.println();
// }

        // ArrayList<Integer> list = new ArrayList<> ();
        // list.add(1);
        // list.add(2);
        // list.add(3);
        // list.add(4);
        // list.add(5); 
        //  int indx1 = 1; int indx2 = 3;
        //  System.out.println(list);
        //  swapNo(list, indx1, indx2);
        //  System.out.println(list);

    //     int no = list.get(2);
    //     System.out.println(no);

    //     list.remove(4);
    //     System.out.println(list);

    //     list.set(3, 21);
    //     System.out.println(list);

    //   System.out.println(list.contains(21));
    //    System.out.println(list.contains(1));

    //     list.set(0, 20);
    //      System.out.println(list);


    }

}