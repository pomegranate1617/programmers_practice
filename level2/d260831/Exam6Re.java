package level2.d260831;

import java.util.Arrays;

public class Exam6Re {//이진 변환 반복하기
	
	public static void main(String[] args) {
		
		String s1 = "110010101001";
		System.out.println(Arrays.toString(solution(s1)));
		System.out.println("-------------------");
		
		String s2 = "01110";
		System.out.println(Arrays.toString(solution(s2)));
		System.out.println("---------------------");
		
		String s3 = "1111111";
		System.out.println(Arrays.toString(solution(s3)));
		System.out.println("-----------------------");
	}
	
	public static int[] solution(String s) {
		//반복 과정
		//s에서 0제거
		//s의 길이 구하기
		//s의 길이를 이진변환
		
		String tranS = s;
		int prevLength;
		int binaryTransCnt = 0;
		int delZeroCnt = 0;
		
		//반복의 순서를 틀리면 답이 달라지는 문제라 주의해야 되는거 같음...
		//앞에서 푼건 왜 런타임에러 나는지 모르겠음...
		do {
			StringBuilder binarySb = new StringBuilder();
			
			prevLength = tranS.length();//0제거 전 길이
			
			tranS = tranS.replaceAll("0", "");//0제거
			
			int nowLength = tranS.length();
			delZeroCnt += prevLength - nowLength;//제거된 0갯수
			
			//일일히 2로 나눌필요 없이 Integer.toBinaryString(nowLength);쓰면 편함
			while(nowLength > 0) {
				binarySb.insert(0, nowLength % 2);
				nowLength /= 2;
			}
			binaryTransCnt++;
			
			tranS = binarySb.toString();
		}while(Long.parseLong(tranS) > 1);
		
//		binaryTransCnt++;//이진수 1을 십진수 1로 변환할 때=>첫번째로 푼거랑 다르게 필요없음...왜지?;;
		
		int[] answerArr = new int[2];
		answerArr[0] = binaryTransCnt;
		answerArr[1] = delZeroCnt;
		
		return answerArr;
	}

}
