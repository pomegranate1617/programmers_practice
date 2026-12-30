//package leve1.d260707;
//
//public class Exam67 {//공원
//	public static void main(String[] args) {
//		
//	}
//	public static int solution(int[] mats, String[][] park) {
//		//park[행][열]
//		//돋자리 깔지 못하는 경우 -1리턴
//		//출력 : 가지고 있는 돋자리 중 깔 수 있는 가장 큰 것
//		
//		//각 칸의 행,열에서 연속으로 비어있는 공간의 길이가 같을 경우를 구한다.
//		int col = park[0].length;//공원 가로길이
//		int row = park.length;//공원 세로길이
//		
//		//해당 구역과 연속적으로 연결된 빈 구역의 길이를 행,열로 나누어 좌표로 표시
//		//좌표의 x,y값이 같은 경우 채택
//		//x,y값이 같은 결과값이 여러개일 때 가장 큰 값을 최대값으로 선정 후 
//		//지민이가 깔 수 있는 돗자리 크기와 비교
//		
//		for(int i = 0; i < park.length; i++) {
//			
//			for(int j = 0; j < park[i].length; j++) {
//				
//				String sectionState = park[i][j];
//				
//				if(sectionState.equals("-1")) {
//					
//				}
//			}
//		}
//		
//	}
//	
//	public class Point{
//		private int x;
//		private int y;
//		
//		public Point(int x,int y) {
//			this.x = x;
//			this.y = y;
//		}
//		
//		public int getX() {
//			return this.x;
//		}
//		public int getY() {
//			return this.y;
//		}
//	}
//}
