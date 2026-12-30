package leve1.d260713;

public class Exam70 {//이웃한 칸
	public static void main(String[] args) {
		String[][] board1 = {{"blue", "red", "orange", "red"}, 
							{"red", "red", "blue", "orange"},
							{"blue", "orange", "red", "red"}, 
							{"orange", "orange", "red", "blue"}};
		System.out.println(solution(board1, 1, 1));
		System.out.println("-----------------------------------");
		
		String[][] board2 = {{"yellow", "green", "blue"}, 
							{"blue", "green", "yellow"}, 
							{"yellow", "blue", "blue"}};
		System.out.println(solution(board2, 0, 1));
		System.out.println("---------------------------------");
		
		String[][] board3 = {{"red", "yellow", "red"},
							{"green", "red", "yellow"},
							{"red", "green", "green"}
							};
		System.out.println(solution(board3, 2, 0));
		System.out.println("--------------------------------------");
		
		String[][] board4 = {{"red", "yellow", "red"},
							{"green", "red", "yellow"},
							{"red", "green", "green"}
							};
		System.out.println(solution(board4, 2, 2));
		System.out.println("----------------------------------");
		
		String[][] board5 = {{"red"}};
		System.out.println(solution(board5, 0, 0));
		System.out.println("----------------------------------");
							
	}
	public static int solution(String[][] board, int h, int w) {
		//출력 : 선택한 칸의 좌.우.위.아래에서 선택 칸과 같은 색을 가지는 칸의 갯수
		//좌 : 같은 행 , +1열
		//우 : 같은 행 , -1열
		//위 : -1열 , 같은 열
		//아래 : +1열 , 같은 열
		//기준 좌표값이 행이나 열의 마지막 위차라 위.아래.좌.우가 없을 경우도 고려해야 함
		String stdColor = board[h][w];
		
		String topColor;
		String bottomColor;
		String leftColor;
		String rightColor;
		
		int row = board.length;
		int col = board[0].length;
		
		int equalCnt = 0;
		//위//h는 row - 1의 값이 들어오므로 row - 1생략
		if(h > 0) {
			topColor = board[h - 1][w];
			if(stdColor.equals(topColor)) equalCnt++;
		}
		//아래//h는 0이상의 값이 들어오므로 h > 0생략
		if(h < row - 1) {
			bottomColor = board[h + 1][w];
			if(stdColor.equals(bottomColor)) equalCnt++;
		}
		//좌//w는 col - 1이하의 값이 들어오므로 
		if(w > 0) {
			leftColor = board[h][w - 1];
			if(stdColor.equals(leftColor)) equalCnt++;
		}
		//우
		if(w < col - 1) {
			rightColor = board[h][w + 1];
			if(stdColor.equals(rightColor)) equalCnt++;
		}
		
		return equalCnt;
	}
}
