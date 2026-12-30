package level2.d261217;

import java.util.HashSet;
import java.util.Set;

public class Exam18Re6 {//방문 길이
	public static void main(String[] args) {//정답x
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
		System.out.println(solution("DLUURRDDLLU"));

	}
	
	public static int solution(String dirs) {
		
		Set<Set<Point>> coordinateSet = new HashSet<>();
		//moveSet을 동일한 Set객체로 인식하게끔 전역변수에서 선언하고 객체하나를 초기화 하는
		//방식으로 사용해 봄. => 답 이상하게 나옴 ㅠㅠㅠ
		Set<Point> moveSet = new HashSet<>();
		//챗지피티:coorinateSet에 저장되어 있던 moveSet데이터가 삭제되어서 답이 다르게 나오는 것
		//coordinateSet에 저장되는건 moveSet의 참조가 아닌 moveSet자체임
		
		String[] dirsArr = dirs.split("");
		
		Point startPoint;
		Point movePoint;
		int x = 0;
		int y = 0;
		
		
		for(int i = 0; i < dirsArr.length; i++) {
			
			startPoint = new Point(x, y);
			
			switch(dirsArr[i]) {
			
				case "U" : y++;
					break;
				case "D" : y--;
					break;
				case "L" : x--;
					break;
				case "R" : x++;
					break;
			}
			
			if(x > 5) x = 5;
			if(x < -5) x = -5;
			if(y > 5) y = 5;
			if(y < -5) y = -5;
			

			
//			movePoint = new Point(x, y);
//			Set<Point> moveSet = new HashSet<>();
//			moveSet.add(startPoint);
//			moveSet.add(movePoint);
//			coordinateSet.add(moveSet);
			//coordinateSet에서 같은 Point를 저장한 moveSet이 다른 객체로 인식됨...

			
			movePoint = new Point(x, y);
			
			if(!movePoint.equals(startPoint)) {
				moveSet.add(startPoint);
				moveSet.add(movePoint);
				coordinateSet.add(moveSet);
			}
			
			moveSet.clear();
//			System.out.println("총 이동거리:" + coordinateSet.size());
		}
		
		return coordinateSet.size();
	}

	
	static class Point{
		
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
        public boolean equals(Object obj) {

            if(obj instanceof Point point) {

                if(this.x == point.x && this.y == point.y) {
                    return true;
                }
            }
            return false;
        }
    }
}
