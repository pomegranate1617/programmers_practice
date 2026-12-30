package level2.d261222;

import java.util.Stack;

public class Exam19 {//괄호 회전하기
	public static void main(String[] args) {
		
		
		System.out.println(solution("[](){}"));
		System.out.println(solution("}]()[{"));
		System.out.println(solution("[)(]"));
		System.out.println(solution("}}}"));
	}
	//순회횟수 = s의 길이 - 1
	//스택 사용
	//맨 앞문자와 같은문자 뒤에 붙이고 맨 앞 문자 삭제
	//스택에 넣고 짝 맞는지 확인
	//모두 회전 후 처음 모양이 되면 중단 =>순회횟수로 변경
	public static int solution(String s) {
		StringBuilder sb = new StringBuilder(s);
		int circuitCnt = 0;
		int correctCnt = 0;
		
		while(circuitCnt <= s.length() - 1) {
			
			String front = sb.toString().substring(0, 1);
			sb.delete(0, 1);
			sb.append(front);
			circuitCnt++;
			
			
			Stack<String> bracketSk =new Stack<>();
			//ArrayDeque 사용이 더 좋음
			String[] splitArr = sb.toString().split("");
			//매 회전마다 배열 만들어서 비효율적
			//charArray() 사용하거나 인덱스 연산이 메모리.속도면에서 더 깔끔함((start + i) % s.length))
			for(String bracket : splitArr) {
				
				if((bracket.equals(")") || bracket.equals("}") ||bracket.equals("]"))) {
					
					String correct = switch(bracket) {
						case ")" -> "(";
						case"}" -> "{";
						default -> "[";//다른 문자의 경우에도 다"["로 판단될 수 있으므로 주의
					};
					
					if(bracketSk.isEmpty() || !correct.equals(bracketSk.peek())) {
						bracketSk.push(bracket);//추가//스택에 추가할 필요없이 boolean플래그 사용하면 편함
						break;
					}
					else bracketSk.pop();
					
				}else {
					bracketSk.push(bracket);
				}
				
			}
			
			if(bracketSk.isEmpty()) correctCnt++;
		}
		
		return correctCnt;
	}
}
