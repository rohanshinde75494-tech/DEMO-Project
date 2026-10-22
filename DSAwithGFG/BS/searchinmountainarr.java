public class searchinmountainarr {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,8,9,15,7,4,3,2,1};
        int h=arr.length-1;
        int l=0;
        while(h>=l)
        {
            int mid=(h+l)/2;
            if(arr[mid]>arr[mid-1]&&arr[mid]>arr[mid+1])
            {
                System.out.println("peak is : "+arr[mid]);
                return;
            }
            else if(arr[mid]<arr[mid+1])
            {
                l=l+1;
            }
            else{
                h=h-1;
            }
        }
    }
}
