public class Multiplyeachelementby10 {
  static int[] multiply(int arr[]){
    int size = arr.length;
    int newarray[] = new int[size];

    for(int i = 0; i<arr.length; i++){
      int element = arr[i];
      int newelement = element *10 ;
      newarray[i] = newelement;
    }
    return newarray;
  }

  static void main() {
    int gives[] = {8,9,6,3,6};
    int ans [] = multiply(gives);
    for(int i: ans){
      System.out.println(i);
    }

  }
}
