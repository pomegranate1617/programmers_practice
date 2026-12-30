package level2.d260903;

import java.util.Stack;

public class Exma8Re {//짝지어 제거하기
	public static void main(String[] args) {
		System.out.println(solution("baabaa"));
		System.out.println("------------------");
		System.out.println(solution("cdcd"));
		System.out.println("------------------");
		System.out.println(solution("abccba"));
		System.out.println("---------------------");
		System.out.println(solution("abcdcba"));
	}
	
	public static int solution(String s) {
		//연속으로 같은 문자 나오면 둘다 문자열에서 삭제
		//최종적으로 빈 문자열이 되면 1 아니면 0반환
		//문자열 길이가 1,000,000이다.
		//괄호나 이 문제처럼 짝맞춰서 빼는 문제는 스택이 좋은거 같다...
		
		Stack<Character> charStack = new Stack<>();
		//스택 사용해 저장 시 해당 문자를 지울 때 재검색하지 않아도 되어서 좀 더 빠를거 같음...
		for(int i = 0; i < s.length(); i++) {
			
			char nowChar = s.charAt(i);
			
			if(charStack.isEmpty()) {
				charStack.push(nowChar);
			}else {
				char prevChar = charStack.pop();//pop이 아니라 peek쓸걸;;
				
				if(prevChar != nowChar) {
					charStack.push(prevChar);
					charStack.push(nowChar);
				}
			}
		}
		
		if(charStack.isEmpty()) {
			return 1;
		}else {
			return 0;
		}
	}
	//다른 사람 풀이 : 문자열을 Byte형 배열의 형태로 만들어서 각 배열의 인덱스 안의 데이터가 같은지 비교

}
