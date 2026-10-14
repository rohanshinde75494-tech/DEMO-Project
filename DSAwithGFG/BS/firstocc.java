

public class firstocc {
    public static void main(String[] args) {
        
    
    int arr[]={1,2,2,3,3,4,4,5,5,5,6,6,7,7,8};
    int target =5;
    int h=arr.length-1;
    int l=0;
    int index=-1;
    while(l<=h)
    {
        int mid=(l+h)/2;
        if(arr[mid]==target)
        {
            index=mid;
            h=mid-1;
        }
        else if(arr[mid]>target)
        {
            h=mid-1;
        }
        else{
            l=mid+1;
        }
    }
    System.out.println("First occurance is : "+index);
    
}
}
