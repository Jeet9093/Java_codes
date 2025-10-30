
public class arrays {
     public static void change_update(int marks[]){
      for(int i= 0; i<marks.length; i++){
        marks[i]= marks[i]+1;
      }
   }
   
   public static int largest_No(int number[]){
      int largest = Integer.MIN_VALUE; // -infinity
      int smallest = Integer.MAX_VALUE; // +infinity
      for(int i=1; i<number.length; i++){
        if(largest<number[i]){
            largest= number[i];
        }
        if(smallest>number[i]){
            smallest= number[i];
        }
      }
      System.out.println("smallest no is: " +smallest);
      return largest;
   }
   public static int linear_search(int number[], int key){
      for(int i=0; i<number.length; i++){
        if(number[i]== key){
            return i;
        }
      }
      return -1;
   }

    public static int binary_search(int number[], int key){
        int start = 0; int end = number.length-1;
        while(start <=end){
            int mid = (start+end)/2;
            // comparison
            if(number[mid]==key){
                return mid;
            }
            if(number[mid]<key){  //right side
               start =mid+1;
            }else{  // left side
                end= mid-1;
            }
        }
        return -1;
    }
    public static void reverse_array(int number[]){
        int first =0;
        int last= number.length-1;

        while(first<last){
            int temp= number[last];
            number[last]= number[first];
            number[first]= temp;

            first++;
            last--;
        }
    }

    public static void pairof_array(int number[]){
        for(int i= 0; i<number.length; i++){
            int current = number[i]; //6,8,18....
            for(int j=i+1; j<number.length;j++){
                System.out.print("(" + current+ "," +number[j] + ") ");
            }
            System.out.println();
        }
    }

    public static void subarray(int number[]){
        int ts= 0;
        for(int i=0; i<number.length; i++){
           int start = i;
           for(int j=i; j<number.length; j++){
            int end= j;
            for(int k=start; k<=end; k++){
                System.out.print(number[k]+" ");
            }
            ts++;
            System.out.println(" ");
           }
            System.out.println(" "); 
        }
        System.out.println("total no. of subarray: "+ ts); 
    }
// Max subarray by brute force method
    public static void maxSubarray(int number[]){
        int currSum;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<number.length; i++){
            int start= i;
            for(int j=i; j<number.length; j++){
                int end= j;
                currSum= 0;
            for(int k=start; k<=end; k++){
                currSum+= number[k];
            }   
            System.out.print( currSum);
            if(maxSum < currSum){
                maxSum = currSum;
            }
            }
        }
       System.out.println("MaxSum is:" + maxSum);
    }

    // Max subarray by prefix method

    public static void mAXSubarray(int number[]){
        int currSum;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[number.length];
        prefix[0] = number[0];
        for(int i=1; i<prefix.length; i++){
            prefix[i] = prefix[i-1] + number[i];
        }
        for(int i=0; i<number.length;i++){
            int start = i;
            for(int j=i; j<number.length; j++){
            int end =j;

            currSum = start==0 ? prefix[end]:prefix[end] - prefix[start-1];

            if(maxSum < currSum){
              maxSum = currSum;
        }
        
          }
        }
        System.out.print("MaxSum is:" +maxSum);
    }
// kadanes algorithm method
    public static void kadanes( int number[]){
        int cs = 0;
        int ms= Integer.MIN_VALUE;
        
        for(int i=0; i<number.length; i++){
            cs = cs+number[i];
 
            if(cs<0){
                cs = 0;
            }
            ms = Math.max(ms,cs);
        }
        System.out.println("our max subarray sum is : "+ ms);
    }
    //Tap water Problem

    // public static int trapRainWater(int height[]){

    //    int n = height.length;
    //     //calculate left max boundary - array
    //      int leftMax[] = new int[n]; 
    //      leftMax[0] = height[0];
    //      for(int i= 1; i<n; i++){
    //         leftMax[i] = Math.max(height[i], leftMax[i-1]);
    //      }
    //     //calculate right max boundary - array
    //     int rightMax[] = new int[n];
    //     rightMax[n-1] = height[n-1];
    //      for(int i=n-2; i>=0; i--){
    //         rightMax[i] = Math.max(height[i], rightMax[i+1]);
    //      }
    //     //loop
    //     int trapwater = 0;
    //     for(int i=0; i<n; i++){
    //          //Waterlevel = min(left boundary, right boundary)
    //         int Waterlevel = Math.min(leftMax[i], rightMax[i]);
    //         //trap water = water level - height[i]
    //         trapwater += Waterlevel - height[i];
    //     }
    //     return trapwater;   
    // }

    public static int trapRainWater( int height[]){
        int n = height.length;
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i = 1; i<n; i++){
           leftMax[i] = Math.max(height[i], leftMax[i-1]);
        } 
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i = n-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }
        int trapwater = 0;
        for(int i=0; i<n;i++){
            int Waterlevel = Math.min(leftMax[i], rightMax[i]);
            trapwater += Waterlevel - height[i];
        }
        return trapwater;  
    }

    // sell & buy stocls
    public static int sellStocks(int price[]){
    int buyPrice = Integer.MAX_VALUE;
    int maxProfit = 0;

    for(int i=0; i<price.length; i++){
        if(buyPrice < price[i]){
            int profit = price[i] - buyPrice;
            maxProfit = Math.max(maxProfit, profit);
        }else{
            buyPrice = price[i];
        }
    }
    return maxProfit;
    }

    // bubble sort: sorting algorithm that repeatedly steps through the list,
    // compares adjacent elements, and swaps them if they are in the wrong order
    public static void bubbleSort(int arr[]){
        int n = arr.length;
        for(int turn=0; turn<n-1; turn++){
            int swap =0;
            for(int j=0; j<n-1-turn;j++){ 
                if(arr[j] > arr[j+1]){
                    //swap
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                swap = 1;
                }
            }
            // if(swap == 0){
            //        break; 
            //     }
        //     for(int i=0; i<arr.length;i++){
        //     System.out.print(arr[i]+ " ");
        // }
        // System.out.println("");
        }
    }

    public static void printArray(int arr[]){
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println("");
    }
// selection sort: identifying the smallest element in the unsorted portion of the array and
//  swapping it with the first unsorted element,effectively moving it to the front. 

    public static void selectionSort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            int minElement = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[minElement] > arr[j]){
                    minElement = j;
                }
            }
            int temp = arr[minElement];
            arr[minElement] = arr[i];
            arr[i] = temp;
        }
    } 
    // insertion sort: Insertion sort is a simple sorting algorithm that works by iteratively 
    // inserting each element of an unsorted list into its correct position in a sorted portion 
    // of the list. It is like sorting playing cards in your hands.

    public static void insertionSort(int arr[]){
       for(int i=1; i<arr.length; i++){
        int curr = arr[i];
        int prev = i-1;
        // finding out correct positions
        while(prev>=0 && arr[prev] < curr){
           arr[prev+1] = arr[prev];
           prev--;
        }
        // insertion 
        arr[prev+1] = curr;

       }
    }
    // Count sort: is a non-comparison-based integer sorting algorithm that sorts elements
    //  by counting the number of occurrences of each distinct element in an array.

    public static void countSort( int arr[]){
        // find largest no. in the array 
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }
        //counting the value and position them correctly
        int count[] = new int[largest+1];
        for(int i=0; i<count.length;i++){
            count[arr[i]]++;
        } 
        // sorting
        int j = 0;
        // i=0;i<count.length;i++;d
        for(int i=count.length-1; i>=0;i--){
            while(count[i]>0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }
    public static boolean search(int matrix[][], int key){
       for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j] == key){
                    System.out.print("cell ("+ i + ","+ j + ")");
                    return true;
                }
            }
        }
        return false;
    }
// print elements of 2D array into spiral form......

   public static void spiralArray(int matrix[][]){
    int startRow = 0;
    int startCol = 0;
    int endRow = matrix.length-1;
    int endCol = matrix.length-1;

    while(startRow <= endRow && startCol <= endCol){
        //top
        for(int i=startCol; i<=endCol; i++){
            System.out.print(matrix[startRow][i]+" ");
        }
        //right 
        for(int j=startRow+1; j<=endRow;j++){
           System.out.print(matrix[j][endCol]+ " ");  
        } 
        //bottom
        for(int k=endCol-1; k>=startCol; k--){
            if(startRow == endRow){
                break;
            }
           System.out.print(matrix[endRow][k]+" ");
        }
        //left
        for(int z=endRow-1; z>=startRow+1; z--){
            if(startCol == endCol){
                break;
            }
             System.out.print(matrix[z][startCol]+" ");
        }
        startRow++;
        startCol++;
        endRow--;
        endCol--;

    }
    System.out.println();

   }
   //sum of diagonal of 2D arrays
   public static int diagonalSum(int matrix[][]){ //O(n^2)
    int sum = 0;

    // for(int i=0; i<matrix.length; i++){
    //    for(int j=0; j<matrix[0].length; j++){
    //      if(i==j){
    //         sum += matrix[i][j]; 
    //      }
    //      else if(i+j == matrix.length-1){
    //         sum += matrix[i][j];
    //      }
    //    }
    // }

    for(int i=0; i<matrix.length; i++){ //O(n)
        //pd
        sum+= matrix[i][i];
        //sd
        sum += matrix[i][matrix.length-i-1];  
    }

    return sum;
   }
// brute force method ................O(n)..........
   public static boolean sortedSearch(int matrix[][], int key){
    for(int i=0; i<matrix.length; i++){
      for(int j=0; j<matrix[0].length; j++){
        if(key == matrix[i][j]){
            System.out.print("key is found (" + i + "," + j + ")");
        }
       
      }
   }
   return false;
   }
// search in sorted 2D array

   public static boolean sortSearch(int matrix[][], int key){
    // int row =0; int col = matrix[0].length-1;

    // when (0,m-1) starting from last colum of the first row....
    // while(row < matrix.length && col >= 0){
    //     if(key == matrix[row][col]){
    //         System.out.print("key is found (" + row + "," + col + ")");
    //         return true;
    //     }
    //     else if(key < matrix[row][col]){ // left side move
    //         col--;
    //     }
    //     else{  // move bottom
    //         row++;
    //     }
    // }
    // System.out.print("key is not found ");
    // return false;

    // when (n-1,0) starting from last row of the first col....
    int row = matrix.length-1; int col = 0;

    while(row >= 0 && col < matrix[0].length){
        if(key == matrix[row][col]){
            System.out.print("key is found (" + row + "," + col + ")");
            return true;
        }
        else if(key < matrix[row][col]){  // move up
            row--;
        }
        else{ // move right side
            col++;
        }
    }
    System.out.print("key is not found ");
    return false;
   }


    public static void main(String[] args) {
    //   int matrix[][] = {{1, 2, 3, 4},
    //                    {5, 6, 7, 8},
    //                    {9, 10, 11, 12},
    //                    {13, 14, 15, 16},
    //                    {17, 18, 19, 20} };
    //  int key = 11; 
    //  sortSearch(matrix, key) ;
     
        // sortedSearch(matrix, key) ;
        
        // System.out.print(diagonalSum(matrix));    

    //   spiralArray(matrix);                 

        // int key = 4;
        // int matrix[][] = new int [3][3];
        // int n = matrix.length,  m = matrix[0].length;

        // Scanner scn = new Scanner(System.in);
        // for(int i=0; i<n; i++){
        //     for(int j=0; j<m; j++){
        //         matrix[i][j] = scn.nextInt();
        //     }
        // }
        //  for(int i=0; i<n; i++){
        //     for(int j=0; j<m; j++){
        //         System.out.print(matrix[i][j] +  " ");
        //     }
        //     System.out.println();
        // }
        // search(matrix, key);

        //   int arr[] = {1,4,1,3,2,4,3,7};
        //   countSort(arr);
        //     printArray(arr);
        // int arr[] = {5,4,1,3,2};
        // Arrays.sort(arr);
        // Arrays.sort(arr,1,4);
        // selectionSort(arr);
        // insertionSort(arr);

        // bubbleSort(arr);

        // int price[] = {7,1,5,3,6,4};
        // System.out.println(sellStocks(price));

        // int height[] = {4,2,0,6,3,2,5}; 
        // System.out.print("Trapped water: "+ trapRainWater(height) + "units");

        // int number[]= {6,8,18,28,35,67,78,98};
        // int number[] = {-2,-3,4,-1,-2,1,5,-3}; 
        // kadanes(number);

         int number[]= {1,-2,6,-1,3};
         maxSubarray(number);
        //  mAXSubarray(number);

        //  subarray(number);
        // System.out.println(number.length);
        // System.out.println("largest no. is: "+largest_No(number));
        // pairof_array(number);

        // reverse_array(number);
        //  for(int i= 0; i<number.length; i++){
        //     System.out.print(number[i]+" ");
        //  }

        // int key = 97;
        // System.out.println("index for key is: " + binary_search(number, key));

    //    int number[]= {6,8,18,28,35,67,78,98};
    //    int key = 6;
    //    int index = linear_search(number, key);
    //     if(index== -1){
    //         System.out.println("NOT FOUND");
    //     }else{
    //        System.out.println("key is at index: " +index); 
    //     }

        // int marks[]= {98,97,90};
        // change_update(marks);

        //  for(int i= 0; i<marks.length; i++){
        //     System.out.println(marks[i]+" ");
        //  }
        //  System.out.println();
        // System.out.println(marks[0]+" ");
        // System.out.println(marks[1]+" ");
        // System.out.println(marks[2]+" ");

        // Scanner scn = new Scanner(System.in);
        // int marks[]= new int[69];
        // System.out.println("Enter the marks:");

        // marks[0]= scn.nextInt();
        // marks[1]= scn.nextInt();
        // marks[2]= scn.nextInt();
        // marks[3]= scn.nextInt();
        // marks[4]= scn.nextInt();
        //  System.out.println("phy marks: " + marks[0]);
        //  System.out.println("hindi marks: " + marks[1]);
        //  System.out.println("math marks: " + marks[2]);
        //  System.out.println("bio marks: " + marks[3]);
        //  System.out.println("chem marks: " + marks[4]);
        
        // int percentage = ( marks[0]+ marks[1]+marks[2]+marks[3]+marks[4])/5;
        //   System.out.println("percentage is: "+ percentage);
    }

}



