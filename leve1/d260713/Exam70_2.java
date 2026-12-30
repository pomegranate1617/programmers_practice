package leve1.d260713;

public class Exam70_2 {//이웃한 칸 (문제에 있는 의사코드를 사용해 푼 버전)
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
							{"red", "green", "green"}};
							
		System.out.println(solution(board3, 2, 0));
		System.out.println("--------------------------------------");

		String[][] board4 = {{"red", "yellow", "red"},
							{"green", "red", "yellow"},
							{"red", "green", "green"}};			
		System.out.println(solution(board4, 2, 2));
		System.out.println("----------------------------------");

		String[][] board5 = {{"red"}};
		System.out.println(solution(board5, 0, 0));
		System.out.println("----------------------------------");
	}
	public static int solution(String[][] board, int h, int w) {
		
		int n = board.length;
		int count = 0;
		
		int[] dh = {0, 1, -1, 0};
		int[] dw = {1, 0, 0, -1};
		
		for(int i = 0; i < dh.length; i++) {
			int h_check = h + dh[i];
			int w_check = w + dw[i];
			
			if((h_check >= 0 && h_check < n) && (w_check >= 0 && w_check < n)) {
				if(board[h][w].equals(board[h_check][w_check])) count++;
			}
		}
		
		return count;
	}

}
