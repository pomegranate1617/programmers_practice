package level2.d261203;

public class Exam18Re4 {//방문 길이
	
	public static void main(String[] args) {
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
		System.out.println(solution("DLUURRDDLLU"));
	}
	
	public static int solution(String dirs) {
		boolean[][] rowMatrix = new boolean[11][10];
		boolean[][] colMatrix = new boolean[10][11];
		
		String[] directArr = dirs.split("");
		int x = 0;
		int y = 0;
		int distance = 0;
		
		for(int i = 0; i < directArr.length; i++) {
			
			String direct = directArr[i];
			int prevX = x;
			int prevY = y;
			
			switch(direct) {
				case "U" : y++;
							break;
				case "D" : y--;
							break;
				case "L" : x--;
							break;
				case "R" : x++;
							break;
			}
			//좌표평면 제한
			if(x > 5) x = 5;
			if(x < -5) x = -5;
			if(y > 5) y = 5;
			if(y < -5) y = -5;
			
			if(x != prevX || !rowMatrix[x][y]) {// &&에서 ||로 변경
				rowMatrix[x][y] = true;
				distance++;
				//x,y의 행렬의 범위가 각각 달라서 배열 초과될 수 있음...
				//챗지피티 : 배열인덱스는 음수가 될 수 없음.
			}
			
			if(y != prevY && !colMatrix[x][y]) {
				colMatrix[x][y] = true;
				distance++;
			}
			
		}
		
		return distance;
	}

}
