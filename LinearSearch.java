public class LinearSearch{
    static int linearSearch(int[]arr,int target){
        if (arr==null||arr.length==0){
                return -1;
        }
            for(int i=0; i<arr.length;i++){
                if (arr[i]==target){
                    return i;
                }
            }
    
    
    return -1;

}
public static void main(String[] args) {
    int[]arr ={10,20,30,40,50};
    int target=40;
    int index =linearSearch(arr, target);
    if(index!=-1){
        System.err.println("Number found at "+index);
    }
    else{
        System.err.println("Number not found");
    }
}
}