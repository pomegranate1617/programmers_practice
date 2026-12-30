package level3.d261226;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Exam1Re {//표편집
	public static void main(String[] args) {//테스트케이스 중 1개 실패,효율성 미통과
		int n1 = 8;
		int k1 = 2;
		String[] cmd1 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z"};
		System.out.println(solution(n1, k1, cmd1));
		
		int n2 = 8;
		int k2 = 2;
		String[] cmd2 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z","U 1","C"};
		System.out.println(solution(n2, k2, cmd2));
	}
	
	public static String solution(int n, int k,String[] cmd) {
		int cursor = k;
		Stack<Integer> delRowSt = new Stack<>();
		
		List<Integer> chartList = new LinkedList<>();
		for(int i = 0; i < n; i++) {
			chartList.add(i);
		}
		
		chartList.listIterator(cursor);//커서 위치 지정
		
		
		
		//listIterator(index) : 커서를 해당 index위치로 이동시켜줌
		
		for(int i = 0; i < cmd.length; i++) {
			 
			 String[] command = cmd[i].split(" ");
			 
			 switch(command[0]) {
				 case "U" : {
//					 System.out.println("위로 이동");
					 cursor -= Integer.parseInt(command[1]);
					 if(cursor < 0) cursor = 0;
					 chartList.listIterator(cursor);
					 
					 break;
				 }
				 case "D" : {
//					 System.out.println("아래로 이동");
					 cursor += Integer.parseInt(command[1]);
					 if(cursor >= chartList.size()) cursor = chartList.size() - 1;
					 chartList.listIterator(cursor);
					 
					 break;
				 }
				 case "C" : {
					 delRowSt.push(chartList.get(cursor));
//					 System.out.println("삭제:" + delRowSt.peek());
					 //chartList.listIterator(cursor).remove();//IllegalStateException
					 chartList.remove(cursor);
					 
					 if(cursor > chartList.size() - 1) {
						 cursor = chartList.size() - 1;
						 chartList.listIterator(cursor);
					 }else {
						 //cursor++;//LinkedList의 경우는 삭제되면 뒤에 것이 앞으로 이동하니까 
						 //커서가그대로여야 함.
						 chartList.listIterator(cursor);
					 }
					 
					 break;
				 }
				 case "Z" :{
//					 System.out.println("스택사이즈:" + delRowSt.size());
					 int row = delRowSt.pop();
//					 System.out.println("복원" + row);
					 int betterRow = row + 1;
					 
					 while(!chartList.contains(betterRow)) {
						 
						 if(betterRow >= n)break;
						 betterRow++;
					 }
					 
					//가져온 행보다 현재 커서가 가리키는 데이터(행)가 크면 인덱스도 뒤로 밀림
					 //=>커서도 뒤로 이동
					//커서는 항상 데이터의 위치이동과 상관없이 해당 데이터를 가리켜야 함
					 if(row < chartList.get(cursor)) cursor++;
						 
//					 if(betterRow < n)chartList.add(chartList.indexOf(betterRow), row);
					 if(betterRow < n)chartList.add(chartList.indexOf(betterRow), row);
					 else chartList.add(chartList.size() - 1, row);
					 
					 break;
				 }
			 }
		 }
		
		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < n; i++) {
			if(chartList.contains(i)) {
				sb.append("O");
			}else sb.append("X");
		}
		
		return sb.toString();
		
		
	}
}
