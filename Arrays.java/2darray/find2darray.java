public class find2darray{
  public static void main(String[] args) {
    int min [0];
    int arr [5]={8,9,6,3,6,8,102,10,201,1,3,0,2};
    for(int i = 0;i<arr.length;i++){
      if(arr[i] > min[0]){
        min[0] = arr [i];
      }
      System.out.println(min[i]);
      System.out.println(arr[i]);
    }
  }
}