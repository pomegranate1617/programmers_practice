package leve1.d260618;

public class Exam61Re3 {//둘만의 암호
	public static void main(String[] args) {
		
		System.out.println(solution("aukks","wbqd",5));
		System.out.println("------------------------");
		
		System.out.println(solution("xyz","abc",2));
		System.out.println("--------------------------");
	}
	
	public static String solution(String s,String skip,int index) {
		//글자를 보정하면서 skip내에 있는 글자를 지나갈 시 한칸씩 뛰어넘음.
		//범위는 a~z범위 z초과시 a부터 시작
		
		//우선 s를 한글자씩 분해한 뒤 글자 보정 -> 보정하면서 skip의 문자들이 나오면
		//뛰어넘기 -> z초과시 a로 복귀를 반복
		//skip에 없는 글자이면서 z초과가 아닐 경우 종료
		
		StringBuilder sb = new StringBuilder(s);
		
		//이동시킨 문자가 skip에 포함되어 다시 이동시켰을 때,
		//그 문자가 z를 초과하여 다시 보정->
		//다시 보정하여 나온 문자가 skip에 포함될 경우
		//뭔가 느낌상 재귀함수같다...?
		
		for(int i = 0; i < sb.length(); i++) {
			char character = sb.charAt(i);
			
			int moveCnt = 0;
			boolean isNeedOverCheck = false;
			
			while(true) {
				
				if(!isNeedOverCheck) {
					character++;
					isNeedOverCheck = true;
				}
				
				if(character > 'z') {
					character = (char)(character - 'z' + 'a' - 1);
//					isNeedOverCheck = false;
				}
//				else {
//					isNeedOverCheck = false;
//				}
				if(isNeedOverCheck) isNeedOverCheck = false;
				
				if(skip.contains(character + "")) {
					character++;
					isNeedOverCheck = true;
					continue;
				}else {
					moveCnt++;
				}
				
				if(moveCnt == index) break;
			}
			
			sb.replace(i, i + 1, character + "");
		}
		
		return sb.toString();
	}

}
