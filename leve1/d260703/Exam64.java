//package leve1.d260703;
//
//public class Exam64 {//택배상자 꺼내기
//	public static void main(String[] args) {
//		
//	}
//	public static int solution(int n, int w,int num) {
//		//출력 :num번 상자를 꺼내기 위해 꺼내야 하는 상자의 수(해당 상자포함)
//		//사용 자료구조 : 행렬표현 => 이차원 배열 사용
//		
//		//w개 마다 오른쪽 왼쪽 쌓는 방향이 달라짐
//		//홀수층은 오른쪽에서 왼쪽 => 0이나 짝수 인덱스
//		//짝수층은 왼쪽에서 오른쪽 =>홀수 인덱스
//		
//		int oneDimensionLength = (int)Math.ceil(n / w);
//		int twoDimensionLength = w;
//		
//		int[][] boxLocation = new int[oneDimensionLength][twoDimensionLength];
//		
//		for(int i = 0; i <= boxLocation.length; i++) {
//			
//			int idx = 0;
//			int idx2 = w * 2;//잘못됨
//			int boxNum  = 1;
//			
//			if(i == 0 || i % 2 == 0) {
//				//홀수층
//				boxLocation[i][idx++] = boxNum++;
//			}else {
//				//짝수층
//				boxLocation[i][idx2--] =  boxNum++;
//			}
//		}
//		
//	}
//}
