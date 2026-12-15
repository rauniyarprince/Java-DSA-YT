public class array_find_min {
  static double average(int arr[]){
    int sum = 0;
    int size = arr.length ;
    for(int i:arr){
      sum += arr[i] ;
    }
   double avg = sum /size ;
    return avg ;

  }

}
