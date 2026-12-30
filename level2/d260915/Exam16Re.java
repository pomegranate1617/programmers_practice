package level2.d260915;

public class Exam16Re {//N개의 최소공배수
	public static void main(String[] args) {
		//arr길이 1이상 15이하
		//arr원소 = 100이하의 자연수 => 경우에 따라서 long초과하지 않나?;;
		
//		int[] arr1 = {2, 6, 8, 14};
//		System.out.println(solution(arr1));
//		System.out.println("----------------------------");
//		
//		int[] arr2 = {1, 2, 3};
//		System.out.println(solution(arr2));
//		System.out.println("----------------------------");
		
		//(2,8의 최대공약수)와 11의 최대공약수가 서로소가 되면서 최대공약수가 1이 됨...
		//이후 최대 공약수는 모두 1이 되어서 제대로 된 계산이 되지 않음.
		//최대공약수가 1이 될 경우를 위한 처리가 필요...
		int[] arr3 = {2, 8, 11, 40, 100, 13, 17, 23, 25, 50, 32, 43, 21, 11, 15};
		System.out.println(solution(arr3));
		System.out.println("----------------------------");
		
//		int[] arr4 = {2};
//		System.out.println(solution(arr4));
//		System.out.println("----------------------------");
	}
	
	public static long solution(int[] arr) {
		//최소 공배수
		//A = a * G  , G는 최대공약수(a, b는 서로소)
		//B = b * G
		
		//최소공배수 LCD = a * b * G;
		//배열의 원소들의 최대공약수를 구하기
		//각 원소들을 최대 공약수로 나눈 값구하기
		//최소 공배수 = 최대 공약수 * (원소 / 최대공약수 를 한 값들의 곱)
		if(arr.length == 1) {
			return arr[0];
		}
		
		int gcd;
		int max = Math.max(arr[0], arr[1]);
		int min = Math.min(arr[0], arr[1]);
		
		while(min != 0) {
			int tmp = max;
			max = min;
			min = tmp % min;
		}
		
		gcd = max;
		System.out.println("최대공약수1 :" + gcd);
//		int gcd = recur(arr[0], arr[1]);
		
//		for(int i = 2; i < arr.length; i++) {
//			gcd = recur(gcd, arr[i]);
//		}
		
		for(int i = 2; i < arr.length; i++) {
			max = Math.max(gcd, arr[i]);
			min = Math.min(gcd, arr[i]);
			
			while(min != 0) {
				int tmp = max;
				max = min;
				min = tmp % min;
			}
			
			gcd = max;
			System.out.println("최대공약수 : " + gcd);
		}
		
		long lcm = gcd;
		
		for(int i = 0; i < arr.length; i++) {
			lcm *= (arr[i] / gcd);
		}
		
		return lcm;
	}
	
//	public static int recur(int a, int b) {
//		
//		int x = Math.max(a, b);
//		int y = Math.min(a, b);
//		
//		if(y == 0) {
//			return a;
//		}else {
//			return recur(b, a % b);
//		}
//	}
}
