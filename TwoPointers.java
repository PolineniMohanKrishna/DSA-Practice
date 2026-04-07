import java.util.*;

public class TwoPointers {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
	   int size = sc.nextInt();
	   int [] arr = new int [size];
	   for (int i=0; i<size; i++){
		   arr[i] = sc.nextInt();
	   }
	   //int target = sc.nextInt();
	   //twoSum(arr, target);
	   //maxWater(arr);
	   //rainWaterTrap(arr);
	   //String s = sc.nextLine();
	   //System.out.println(palindrome(s));
	   System.out.println(removeduplicatesFromSorted(arr));
    }
	
	public static void twoSum(int[] arr, int target){
	   int i = 0;
	   int j = arr.length-1;
	   while(i<j){
		   int sum = arr[i] + arr[j];
		   if (sum == target){
		   System.out.println((i+1)+","+(j+1));
		   return;
		   } else if (sum < target){
			   i++;
		   } else {
			   j--;
		   }
	   }
	   System.out.println("-1, -1");
	}
	
	private static int min(int a, int b){
		int m = (a>b) ? b : a;
		return m;
	}

	public static void maxWater(int[] arr){
		int i =0;
		int j = arr.length -1;
		int max = 0;
		while (i<j){
			// area=min(height[left],height[right])×(right−left)
			int max1 = min(arr[i],arr[j]);
			int area = max1 * (j-i);
			if (area > max) {
				max = area;
			}
			if (arr[i] < arr[j]){
				i++;
			} else {
				j--;
			}
		}
		System.out.println(max);
	}
	
	public static void rainWaterTrap(int[] arr){
		int left = 0;
		int right = arr.length-1;
		int maxLeft = 0;
		int maxRight = 0;
		int water = 0;
		
		while(left <= right){
			if(arr[left]<=arr[right]){
				if(arr[left] >= maxLeft){
					maxLeft = arr[left];
				} else {
					water += maxLeft - arr[left];
				}
				left ++;
			} else {
				if(arr[right] >= maxRight){
					maxRight = arr[right];
				} else {
					water += maxRight - arr[right];
				}
				right --;
			}
		}
		System.out.println(water);
		
	}
	
	public static void containerWithMaxWater(int[] arr){
		int left =0;
		int right =arr.length -1;
		int maxWater =0;
		
		while (left<right){
			int h= Math.min(arr[left], arr[right]);
			int w = right - left;
			int area = w*h;
			maxWater = Math.max(area, maxWater);
			if (arr[left] < arr[right]){
				left++;
			} else {
				right --;
			}
		}
		System.out.println(maxWater);
	}
	
	public static boolean palindrome(String s){
		//String str = s.trim().replace(" ","").toLowerCase();
		int left =0;
		int right =s.length() - 1;
		while (left < right){
			while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
				left++;
			}
			while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
				right--;
			}
			if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
				return false;
			}
			left ++;
			right --;
		}
		return true;
	}

	public static int removeduplicatesFromSorted(int[] arr){
		int i =0;
		for (int j = 1; j < arr.length; j++) {
			if (arr[j] != arr[i]) {
				i++;
				arr[i] = arr[j];
			}
		}
		// return the length of array after eliminating the duplicates like number of unique elements
		return i+1;
	}
}