package level2.d260831;

import java.util.Arrays;

public class Exam6 {//이진 변환 반복하기//계속 런타임 에러남...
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
		//s가 1이 될때까지 계속 0제거와 이진변환 반복
		//이진변환 횟수
		//변환 과정에서 지원진 0들의 갯수
		//0을 제거해서 새로운 이진수로 만드는 경우도 이진수변환횟수에 포함되나?  
		//=>아님.이진수 1을 십진수1로 변환하는 과정도 1회 포함되어야 됨...

		
		int prevLength = s.length();//이전 길이 저장
		int nowLength;//현재 길이 저장(0제거 후)
		int delZeroCnt = 0;//제거된 0 갯수
		int binaryTransCnt = 0;//이진변환 횟수
		
		//0제거,이진변환 반복
		String delZeroS= s.replaceAll("0", "");
		nowLength = delZeroS.length();
//		if(prevLength != nowLength) binaryTransCnt++;
		delZeroCnt += (prevLength - nowLength);
		
		//반복 과정
		//s에서 0제거
		//s의 길이 구하기
		//s의 길이를 이진변환
		
		//이진수1이 아니라 십집수1이어야 함....
		//런타임 에러 > Integer.parseInt를 Long.ParseLong 으로 변경....이진수 길이때문에 초과되나?
		//=>아님 s길이 제한 150000이하
		//replace가 아니라 replaceAll써야됨...
		//>에서 !=로 바꿔도 런타임에러뜸...ㅠㅠㅠ
		while(Long.parseLong(delZeroS) != 1) {
			
			StringBuilder binarySb = new StringBuilder();
			
			while(nowLength > 0) {
				int binaryNum = nowLength % 2;
				
				//런타임에러 남....String.valuOf()안써서 인가? > 아님 똑같이 안됨;;>>int를 long으로 변경
				binarySb.insert(0, binaryNum);
//				System.out.println(binarySb.toString());
				nowLength /= 2;
			}
			
			binaryTransCnt++;
			
			prevLength = binarySb.toString().length();
			delZeroS = binarySb.toString().replaceAll("0", "");
			nowLength = delZeroS.length();
//			if(prevLength != nowLength) binaryTransCnt++;
			
			delZeroCnt += (prevLength - nowLength);
		}
		//이진수1을 십진수로 변환하는 경우 =>아...이게 맞나..;;
		binaryTransCnt++;
		
		int[] answerArr = new int[2];
		answerArr[0] = binaryTransCnt;
		answerArr[1] = delZeroCnt;
		
		return answerArr;
	}

}
