public class array_find_min {
  static double average(int arr[]){
    int sum = 0;
    int size = arr.length ;
    for(int i:arr){
      sum += i ;
    }
   double avg = (double)sum/size ;
    return avg ;

  }
  public static void main(String[] args) {
    int brr[] = {8,9,6,9,7} ;
      System.out.println("average of " + average(brr));
  }

}
