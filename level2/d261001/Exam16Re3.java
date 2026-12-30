//package level2.d261001;
//
//import java.util.Arrays;
//
//public class Exam16Re3 {//N개의 최소공배수
//	public static void main(String[] args) {
//		
//	}
//	public static long solution(int[] arr) {
//		//두수의 최대공약수를 구한뒤 두 수를 각각 최대공약수로 나눈 몫들과
//		//최대공약수를 곱해 최소 공배수를 구한다...
//		//배열 길이만큼 반복하면서 최소 공배수 구하기..
//		Arrays.sort(arr);
//		long gcd = arr[0];
//		
//		for(int i = 0; i < arr.length; i++) {
//			int num = arr[i];
//			
//			long maxNum = (int)Math.max(gcd, num);
//			long minNum = (int)Math.min(gcd, num);
//			
//			
//			
//		}
//		
//	}
//
//}
