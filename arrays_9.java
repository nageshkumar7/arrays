public class arrays_9 {
    

  public static void main(String[] args) {
    int arr[]={10,20,30,40,50};
    int minValue=arr[0];
    for(int i=0;i<arr.length;i++){
      if (arr[i]<minValue) {
        minValue=arr[i];
      }
    }
    System.out.println("Maximum="+minValue);
  }
}


