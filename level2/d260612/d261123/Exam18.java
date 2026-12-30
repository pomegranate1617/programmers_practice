package level2.d261123;

import java.util.HashSet;
import java.util.Set;

public class Exam18 {//방문 길이
	public static void main(String[] args) {
		
		System.out.println(solution("ULURRDLLU"));
		System.out.println(solution("LULLLLLLU"));
	}
	public static int solution(String dirs) {
		int x = 0;
		int y = 0;
		
		String[] directArr = dirs.split("");
		
		Set<Integer> xSet  = new HashSet<>();
		Set<Integer> ySet = new HashSet<>();
		
		int distance = 0;
		
		for(int i = 0; i < directArr.length; i++) {
			String direct = directArr[i];
			
			switch(direct) {
				case "U" : y++;
				case "D" : y--;
				case "L" : x--;
				case "R" : x++;
			}
			
			if(x > 5) x = 5;
			if(x < -5) x = -5;
			if(y > 5) y = 5;
			if(y < -5) y = -5;
			
//			switch(direct) {
//				case "U" -> {
//					if(y >= 5) yield y;
//					else yield x;
//				}
//				case "D" ->{
//					y--;
//				}
//				case "L" ->{
//					x--;
//				}
//				case "R" ->{
//					x++;
//				}
//			}
			
			if(!xSet.contains(x) || !ySet.contains(y)) {
				xSet.add(x);
				ySet.add(y);
				distance++;
			}
		}
		
		return distance;
	}
}
