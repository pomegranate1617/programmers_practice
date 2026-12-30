package level2.d261217;

import java.util.HashSet;
import java.util.Set;

public class Exam18Re5 {//방문 길이
	public static void main(String[] args) {//정답o
		//맞긴한데 coordinateSet의 moveSet끼리의 동등비교?정의가 아직
		//이상한거 같음..
		//=>챗지피티: 동등비교는 잘 되고 있으나, 이동x시 moveSet이(start,target)이
		//아니라 start만 만들어져서 다른 객체가 됨....start,start로 저장되게 해야함...
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
		System.out.println(solution("DLUURRDDLLU"));

	}
	
	public static int solution(String dirs) {
		
		Set<Set<Point>> coordinateSet = new HashSet<>();
		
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
			
			if(!movePoint.equals(startPoint)) {//if문으로 구분 안하니까 동등비교가 안됨..왜지?
				Set<Point> moveSet = new HashSet<>();
				moveSet.add(startPoint);
				moveSet.add(movePoint);
				coordinateSet.add(moveSet);
			}
			
			
			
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
        public int hashCode() {//hashcode충돌 가능성 Objects.hash(x,y)사용하면 편함..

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
