package level3.d261226;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Exam1 {//표편집
	public static void main(String[] args) {
		int n1 = 8;
		int k1 = 2;
		String[] cmd1 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z"};
		System.out.println(solution(n1, k1, cmd1));
		
		int n2 = 8;
		int k2 = 2;
		String[] cmd2 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z","U 1","C"};
		System.out.println(solution(n2, k2, cmd2));
//		System.out.println(solution());
	}
	
	public static String solution(int n, int k, String[] cmd) {
		//이미 삭제된 행도 배열에 남아있어 커서 이동거리에 포함되어 버림
		//삭제된 행의 뒷행의 경우 앞으로 당겨져야 함.
//		List<Integer> chartList = new LinkedList<>();
		
//		int[][] chartArr = new int[n][2];
		 boolean[] delArr = new boolean[n];
		 int cursor = k;
//		 List<Integer> charList = new LinkedList<>(new ArrayList<>(n));
		 Stack<Integer> delRowSt = new Stack<>(); 
		 
		 for(int i = 0; i < cmd.length; i++) {
			 
			 String[] command = cmd[i].split(" ");
			 
			 switch(command[i]) {
				 case "U" : {
					 cursor -= Integer.parseInt(command[1]);
					 if(cursor < 0) cursor = 0;
				 }
				 case "D" : {
					 cursor += Integer.parseInt(command[1]);
					 if(cursor > n - 1) cursor = n - 1;
				 }
				 case "C" : {
					 
					 delArr[cursor] = true;
					 delRowSt.push(cursor);
					 
					 if(cursor == (n - 1)) {
						 cursor--;
					 }else {
						 cursor++;
					 }
					 
				 }
				 case "Z" :{
					 delArr[delRowSt.pop()] = true;
				 }
			 }
		 }

		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < delArr.length; i++) {
			if(delArr[i] == true) sb.append("X");
			else sb.append("O");
		}
		
		return sb.toString();
	}

}
