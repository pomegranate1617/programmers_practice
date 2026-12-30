package level2.d261126;

import java.util.HashSet;
import java.util.Set;

public class Exam18Re2 {//방문 길이
	public static void main(String[] args) {//틀림 ㅠㅠㅠ
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
		System.out.println(solution("DLUURRDDLLU"));
	}
	
	public static int solution(String dirs) {
		
		int x = 0;
		int y = 0;
		
		String[] directArr = dirs.split("");
		//x,y나누지 말고 좌표로 저장
		Set<Point> startPointSet = new HashSet<>();//출발좌표
		Set<Point> targetPointSet = new HashSet<>();//도착좌표
		
		for(int i = 0; i < directArr.length; i++) {
			String direct = directArr[i];
//			System.out.println("방향" + direct);
			Point startPoint = new Point(x, y);
			startPointSet.add(startPoint);
//			System.out.println("시작포인트 저장" + startPointSet.size());
			switch(direct) {//break빼먹지 말기
				case "U" : y++;
//							System.out.println("y증가");
							break;
				case "D" : y--;
//							System.out.println("y감소");
							break;
				case "L" : x--;
//							System.out.println("x증가");
							break;
				case "R" : x++;
//							System.out.println("x감소");
							break;
			}
			//좌표평면 제한
			if(x > 5) x = 5;
			if(x < -5) x = -5;
			if(y > 5) y = 5;
			if(y < -5) y = -5;
//			System.out.println("목표 x좌표 : " + x + " y좌표 : " + y);
			
			Point targetPoint = new Point(x, y);
			targetPointSet.add(targetPoint);
//			System.out.println("목표포인트 저장" + targetPointSet.size());
		}
//		System.out.println("시작지점 갯수:" + startPointSet.size());
//		System.out.println("목표지점 갯수:" + targetPointSet.size());
		return targetPointSet.size() + (startPointSet.size() - targetPointSet.size());
	}
	
	 static class Point{//외부클래스에서 정적멤버 클래스로 변환
		
		private int x;
		private int y;
		
		public Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
		
		@Override
		public int hashCode() {
			
			int hashCode = this.x + this.y;
//			System.out.println("해시코드 실행");
			return hashCode;
		}
		
		
		@Override
		public boolean equals(Object obj) {//오버라이딩은 매개변수 타입 변경 불가
//			if(this.x == obj.x && this.y == obj.y) return true;
			if(obj instanceof Point point) {
				
				if(this.x == point.x && this.y == point.y) {//기본타입은 equals로 비교 불가
//					System.out.println("equals실행");
					return true;
				}
			}
			return false;
		}
	}
}

