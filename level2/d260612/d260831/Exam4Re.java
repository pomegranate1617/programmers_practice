package level2.d260831;

import java.util.Stack;

public class Exam4Re {//올바른 괄호
	public static void main(String[] args) {
		
		System.out.println(solution("()()"));
		System.out.println(solution("(())()"));
		System.out.println(solution(")()("));
		System.out.println(solution("(()("));
		System.out.println(solution(")))))"));
	}
	
	public static boolean solution(String s) {
		//빼는 순서가 중요 => 스택
		//두 괄호 부호를 한 스택에 넣어야 함.
		Stack<String> bracketStack = new Stack<>();
		
		String[] splitBrArr = s.split("");
		boolean isCorrect = true;
		
		for(int i = 0; i < splitBrArr.length; i++) {
			
			String bracket = splitBrArr[i];
			
			if(bracketStack.isEmpty()) {
				
				if(bracket.equals("(")) {
					bracketStack.push(bracket);
				}else {
					isCorrect = false;
					break;
				}
			}else {
				//코드 중복
				if(bracket.equals("(")) {
					bracketStack.push(bracket);
				}else {
					bracketStack.pop();
				}
			}
		}
		
		//isCorrect없이 isEmpty()만으로도 가능
		if(bracketStack.isEmpty() && isCorrect) {
			return true;
		}else {
			return false;		
		}
	}
}
