public class maxele2darray {
  public static void main(String[] args) {
    int arr[][] = {{5,1,3},{2,3,2},{1,5,7}};
    int maxvalue = arr[0][0];
    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        if (arr[i][j]>maxvalue){
          maxvalue = arr[i][j];
        }
          
      }
        
    }

    System.out.println(maxvalue);
  }
}
