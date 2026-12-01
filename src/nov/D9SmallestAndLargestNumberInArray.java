package nov;

public class D9SmallestAndLargestNumberInArray {
	public static void main(String[] args) {
		int[] arr = { 5, 6, 4, 3, 2, 7, 1 };
		findSmallestAndLargestNumberInArray(arr);

	}

	public static void findSmallestAndLargestNumberInArray(int[] arr) {
		int smallest = arr[0];
		int largest = arr[0];
		for(int i =0;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}else if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		System.out.println("Smallest  number in array : "+smallest);
		System.out.println("Largest number in array : "+largest);
	}
}
