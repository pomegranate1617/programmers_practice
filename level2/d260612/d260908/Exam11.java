package level2.d260908;

import java.util.Arrays;

public class Exam11 {//카펫
	public static void main(String[] args) {
		System.out.println(Arrays.toString(solution(10, 2)));
		System.out.println(Arrays.toString(solution(8, 1)));
		System.out.println(Arrays.toString(solution(24, 24)));
		System.out.println(Arrays.toString(solution(5000,1560001)));
		System.out.println(Arrays.toString(solution(5000,1570000)));
//		System.out.println(Arrays.toString(solution(3, 2)));
		//8 <= 갈색 수 <= 5000
		//1 <= 노란색 수 <= 2000000
	}

	public static int[] solution(int brown, int yellow) {
		//카펫의 가로,세로 길이 배열에 담아 리턴
		//가로 >= 세로
		//안에 노란색을 정사각형/직사각형 형태로 만들고
		//각 변의 길이를 구해 붙일 수 있는 갈색의 갯수가 일치하는 경우 리턴
		//노란색으로 사각형 만들기 = 약수 구하기
		
		int[] arr = new int[2];
		
		int allYSideLength = -1;
		int ySide1 = -1;
		int ySide2 = -1;
		
		for(int i = 1; i * i <= yellow; i++) {

			if(yellow % i == 0) {
				
				ySide1 = i;
				ySide2 = yellow / i;
				allYSideLength = 2 * (ySide1 + ySide2);
				
				if(allYSideLength  + 4 == brown) {
					
					int width = (int)Math.max(ySide1 + 2, ySide2 + 2);
					int height = (int)Math.min(ySide1 + 2, ySide2 + 2);
					
					
					arr[0] = width;
					arr[1] = height;
					
					return arr;
				}
			}
		}
		
		arr[0] = -1;
		arr[1] = -1;
		
		return arr;	//배열 미리 안만들고 return new int[]{width, height};도 가능
	}
	//다른 사람 풀이 : 근의 공식을 이용해서 풀음 x^2 - ax + b = 0, x의 해 = 가로,세로
	
	//챗지피티 풀이
	// 카펫의 넓이 = 전체 사각형의 갯수 = brown + yellow = width * height
	//갈색 테두리 = 2 *( width + height)
	//brown = 2 * ( width + height) - 4
	//카펫의 (width + height) =  (brown + 4) / 2
}
