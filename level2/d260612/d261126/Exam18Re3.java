package level2.d261126;

import java.util.HashSet;
import java.util.Set;

class Exam18Re3 {//방문 길이 //소스 파일이름이랑 클래스 이름은 항상 같게 유지...안그럼 실행 안됨
	public static void main(String[] args) {
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
		System.out.println(solution("DLUURRDDLLU"));
	}
    public static int solution(String dirs) {
		
		int x = 0;
		int y = 0;
		
		String[] directArr = dirs.split("");

		Set<Point> startPointSet = new HashSet<>();//출발좌표
		Set<Point> targetPointSet = new HashSet<>();//도착좌표
		int distance = 0;
		
		for(int i = 0; i < directArr.length; i++) {
			String direct = directArr[i];

			Point startPoint = new Point(x, y);
			boolean  isDuplicate1 = startPointSet.contains(startPoint) || targetPointSet.contains(startPoint); 
			startPointSet.add(startPoint);
			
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
			
			Point targetPoint = new Point(x, y);
			boolean  isDuplicate2 = startPointSet.contains(targetPoint) || targetPointSet.contains(targetPoint); 
			targetPointSet.add(targetPoint);
//			System.out.println("메롱");
			if(!isDuplicate1 || !isDuplicate2) distance++;
		}

		return distance;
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

