public class multiply2darray {
  public static void main(String[] args) {
    int arr[][]= {{1,2,3},{1,2,3}};
    int multiply = 1 ; 
  for (int i = 0; i<=arr.length-1; i++) {
    for (int j = 0; j<=arr[i].length-1; j++) {
      int value = arr[i][j];
      multiply *= value;
        
    }

  }
  System.out.println(multiply);
  
  
  
  }
}
