package level2.d260902;

public class Exam8 {//짝지어 제거하기
	public static void main(String[] args) {//시간초과 뜸...ㅠㅠ
		
		System.out.println(solution("baabaa"));
		System.out.println("------------------");
		System.out.println(solution("cdcd"));
	}
	
	public static int solution(String s) {
		//연속으로 같은 문자 나오면 둘다 문자열에서 삭제
		//최종적으로 빈 문자열이 되면 1 아니면 0반환
		//문자열 길이가 1,000,000이다...>>출력크기 초과 원인같음..>>아님....밑에 println너무 많이 출력되어서 뜸..ㅠㅠ
		StringBuilder delSb = new StringBuilder(s);
		
		int idx = 0;
		
		//sb길이 계속 변하는데 괜찮나...?
		//>while조건에서 계속 체크하고 있고 idx도 계속 초기화 되니까 괜찮을 지도?;;
		
		//시간 초과 이유: replace로 해당 인덱스의 문자를 찾을 때 내부적으로 반복문이 
		//도는거 같음...while이랑 중첩되면서 이중반복문이 되어 느려지는거 같음..
		//=>아님 replace()는 문자열 전체를 반복문으로 검색하지 않음....
		
		//챗지피티 : 시간 초과 원인은 idx = 0으로 초기화하며 처음부터 다시 계속 도는것 때문임...
		//replace의 경우는 반복문을 돌지는 않지만 삭제위치 문자가 많으면 이동 비용이 증가
		while(idx < delSb.length() - 1  && delSb.length() > 0) {
			char prevChar = delSb.charAt(idx++);
			char nowChar = delSb.charAt(idx);
			if(prevChar == nowChar) {
				delSb.replace(idx - 1, idx + 1, "");
				idx = 0;
			}
//			System.out.println(delSb.toString());
		}
		
		if(delSb.toString().length() == 0) {
			return 1;
		}else {
			return 0;
		}
	}

}
