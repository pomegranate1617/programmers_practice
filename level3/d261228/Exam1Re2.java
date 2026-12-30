package level3.d261228;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Exam1Re2 {//표 편집
	public static void main(String[] args) {//효율성테스트 시간초과//sort때문에 N^2되서 그런거 같음..
		int n1 = 8;
		int k1 = 2;
		String[] cmd1 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z"};
		System.out.println(solution(n1, k1, cmd1));
		System.out.println("-------------------------------------");
		
		int n2 = 8;
		int k2 = 2;
		String[] cmd2 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z","U 1","C"};
		System.out.println(solution(n2, k2, cmd2));
	}
	
	public static String solution(int n, int k, String[] cmd) {
		
		//Stack에서도 remove가 되네?
		Stack<Integer> delSt = new Stack<>();
		List<Integer> chartList = new LinkedList<>();
		int cursor = k;
		
		for(int i =0 ; i < n; i++) {
			chartList.add(i);
		}
		
		for(int i = 0; i < cmd.length; i++) {
			
			String[] commandArr = cmd[i].split(" ");
			
			switch(commandArr[0]) {
				case "U" :
						cursor -= Integer.parseInt(commandArr[1]);
						if(cursor < 0) cursor = 0;
//						System.out.println("현재 커서위치 :" + cursor + ",값:" + chartList.get(cursor));
					break;
				case "D" :
					cursor += Integer.parseInt(commandArr[1]);
					if(cursor >= chartList.size()) cursor = chartList.size() - 1;
//					System.out.println("현재 커서위치 :" + cursor + ",값:" + chartList.get(cursor));
					break;
				case "C" :
//					int delRow = chartList.get(cursor);
					int delRow = chartList.remove(cursor);
//					System.out.println("삭제" + delRow);
					delSt.push(delRow);
//					System.out.println("저장:" + delSt.peek());
					if(cursor >= chartList.size()) cursor = chartList.size() - 1;
//					System.out.println("현재 커서위치 :" + cursor + ",값:" + chartList.get(cursor));
					break;
				case "Z" :
					int popCol = delSt.pop();
//					int insertIdx;
					

					if(chartList.get(cursor) > popCol) cursor++;
//					else cursor--;
					
					chartList.add(popCol);
					chartList.sort(Integer :: compare);
					
//					System.out.println("현재 커서위치 :" + cursor + ",값:" + chartList.get(cursor));
					
					break;
			}
		}
		
//		for(int row :chartList) {
//			System.out.println(row);
//		}
		
		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < n; i++) {
			if(chartList.contains(i)) sb.append("O");
			else sb.append("X");
		}
		
		return sb.toString();
	}
}
