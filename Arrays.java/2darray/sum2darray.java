public class sum2darray {
  public static void main(String[] args) {
    int arr[][]={{1,2,3},{1,2,3}};
    int sum = 0;
    for (int i = 0; i <= arr.length-1; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        int value = arr[i][j];
          sum += value;

      }
    }
  System.out.println(sum)
}
}
