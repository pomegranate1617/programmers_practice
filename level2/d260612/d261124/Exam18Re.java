package level2.d261124;

import java.util.HashSet;
import java.util.Set;

public class Exam18Re {//방문 길이
	public static void main(String[] args) {
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
	}
	public static int solution(String dirs) {
		//한 좌표로 오는 길이 4가지라 도착 좌표만으로 중복 여부 
		//판단 불가해서 답 다르게 나옴..
		int x = 0;
		int y = 0;
		
		String[] directArr = dirs.split("");
		//x,y나누지 말고 좌표로 저장
		Set<Point> pointSet = new HashSet<>();
		
		for(int i = 0; i < directArr.length; i++) {
			String direct = directArr[i];
			
			switch(direct) {
				case "U" : y++;
				case "D" : y--;
				case "L" : x--;
				case "R" : x++;
			}
			//좌표평면 제한
			if(x > 5) x = 5;
			if(x < -5) x = -5;
			if(y > 5) y = 5;
			if(y < -5) y = -5;
			
			Point targetPoint = new Point(x, y);
			pointSet.add(targetPoint);
		}
		
		return pointSet.size();
	}
}

class Point{
	
	private int x;
	private int y;
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	@Override
	public int hashCode() {
		int hashCode = this.x + this.y;
		return hashCode;
	}
	@Override
	public boolean equals(Object obj) {//오버라이딩은 매개변수 타입 변경 불가
//		if(this.x == obj.x && this.y == obj.y) return true;
		if(obj instanceof Point point) {
			if(this.x == point.x && this.y == point.y) {//기본타입은 equals로 비교 불가
				return true;
			}
		}
		return false;
	}
}
