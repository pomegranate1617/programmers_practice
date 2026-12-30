package leve1.d260704;

public class Exam64Re2 {//택배 상자 꺼내기
	public static void main(String[] args) {
		System.out.println(solution(22,6,8));
		System.out.println(solution(13,3,6));
		System.out.println(solution(4,2,3));
		System.out.println(solution(4,2,4));
	}
	public static int solution(int n, int w, int num) {
		//k번 상자를 꺼내기 위해 꺼내야 하는 상자수 구하기 (k번 상자포함)
		//이차원 배열 사용 [행(한줄길이)][열(층수)]
		
		int height = (int)Math.ceil(n / w);
		int width = w;
		
		int[][] boxLocation = new int[width][height];
		
		int inputBox = 1;
		int oddFloorColIdx = 0;
		int evenFloorColIdx = w - 1;
		
		int findNumCol = -1;
		
		while(inputBox <= n) {
			
			int floor = (inputBox - 1) / w;
			
			if(floor == 0 || floor % 2 == 0) {
				//홀수층(인덱스 0,짝수)
				
				
				boxLocation[oddFloorColIdx++][floor] = inputBox++;
				
				if(inputBox == num) {
					findNumCol = oddFloorColIdx - 1;
				}
			}else {
				//짝수층(인덱스 홀수)
				boxLocation[evenFloorColIdx--][floor] = inputBox++;
				
				if(inputBox == num) {
					findNumCol = evenFloorColIdx - 1;
				}
			}
		}
		
		int moveBoxCnt = 0;
		
		for(int i = height - 1; i >= 0; i--) {
			
			int popBox = boxLocation[findNumCol][i];
			
			if(popBox != 0) {
				moveBoxCnt++;
			}
			
			if(popBox == num) {
				break;
			}
		}
		
		return moveBoxCnt;
	}

}
