package leve1.d260704;

public class Exam64Re {//택배상자 꺼내기
	public static void main(String[] args) {
		System.out.println(solution(22,6,8));
		System.out.println(solution(13,3,6));
	}
	public static int solution(int n, int w,int num) {
		//출력 :num번 상자를 꺼내기 위해 꺼내야 하는 상자의 수(해당 상자포함)
		//사용 자료구조 : 행렬표현 => 이차원 배열 사용
		
		//w개 마다 오른쪽 왼쪽 쌓는 방향이 달라짐
		//홀수층은 오른쪽에서 왼쪽 => 0이나 짝수 인덱스
		//짝수층은 왼쪽에서 오른쪽 =>홀수 인덱스
		
		int oneDimensionLength = w;//열 높이
		int twoDimensionLength = (int)Math.ceil(n / w);//행 길이
		
		int[][] boxLocation = new int[oneDimensionLength][twoDimensionLength];
		
		int boxNum = 1;
		int idx = 0;
		int idx2 = w - 1;
		
		while(boxNum <= n) {
			
			int floor = (boxNum - 1) / w;
			
			if(floor == 0 || floor % 2 == 0) {
				//홀수층
				boxLocation[idx++][floor] = boxNum++;
			}else {
				//짝수층
				boxLocation[idx2--][floor] = boxNum++;
			}
			
			if(idx > w - 1) idx = 0;
			if(idx2 < 0) idx2 = w - 1;
		}
		
		int outputBoxNum = 0;
		boolean isFind = false;
		
		for(int i = 0; i < boxLocation.length; i++) {
			
			for(int j = boxLocation[i].length; j >= 0 ; j--) {
				
				if(boxLocation[i][j] != 0) {
					outputBoxNum++;
				}
				
				if(boxLocation[i][j] == num) {
					isFind = true;
					break;
				}
				
				if(i == 0 && !isFind) {
					outputBoxNum = 0;
				}
			}
		}
		
		return outputBoxNum;
		
	}
}
