package level2.d260828;

import java.util.Stack;

public class Exam4 {//올바른 괄호
	public static void main(String[] args) {
		
		System.out.println(solution("()()"));
		System.out.println(solution("(())()"));
		System.out.println(solution(")()("));
		System.out.println(solution("(()("));
		System.out.println(solution(")))))"));
	}
	public static boolean solution(String s) {
		
		//(가 들어오면 스택에 저장하고 )가 들어오면 스택에서 빼도록?
		//(가 더 많은 경우 , )가 더 많은 경우, 둘다 갯수가 같은 경우
		
		Stack<String> rightBrStack = new Stack<>();
		Stack<String> leftBrStack = new Stack<>();
		
		
		String[] splitBrArr = s.split("");
		
//		boolean isfairBr = true;//)의 갯수가 많은 경우
		//스택에 ( )둘다 넣는 형식으로 변경
//		for(int i = 0; i < splitBrArr.length; i++) {
			
//			if(splitBrArr[i].equals(")")) {
//				bracketStack.push(splitBrArr[i]);
//			}else if(splitBrArr[i].equals("(") && !bracketStack.isEmpty()) {
//				bracketStack.pop();
//			}
//			else if(!bracketStack.isEmpty()) {
//				isfairBr = false;
//				break;
//			}			
//		}
		
		//(이미 스택에 들어있는 경우 => 다음 것이 (인 경우, )인 경우
		//(가 스택에 들어있지 않은 경우 => 다음 것이 (인 경우, )인 경우 
		//스택을 2개 사용해야 되나?
		
		for(int i = 0; i < splitBrArr.length; i++) {
			
			String bracket = splitBrArr[i];
			
			if(bracket.equals("(")) {
				
				if(rightBrStack.isEmpty()) {
					leftBrStack.push(bracket);
				}else {
					rightBrStack.pop();
				}
			}else if(bracket.equals(")")){
				
				if(leftBrStack.isEmpty()) {
					rightBrStack.push(bracket);
				}else {
					leftBrStack.pop();
				}
			}
		}
		
		if(leftBrStack.isEmpty() && rightBrStack.isEmpty()) {
			return true;
		}else {
			return false;
		}
		
	}
}
