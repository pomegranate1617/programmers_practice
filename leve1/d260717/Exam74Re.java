package leve1.d260717;

import java.util.Arrays;

public class Exam74Re {//바탕화면 정리
	public static void main(String[] args) {
		
		String[] wallpaper1 = {".#...", "..#..", "...#."};
		System.out.println(Arrays.toString(solution(wallpaper1)));
		System.out.println("--------------------------------");
		
		String[] wallpaper2 = {"..........", ".....#....", "......##..", "...##.....", "....#....."};
		System.out.println(Arrays.toString(solution(wallpaper2)));
		System.out.println("-------------------------------");
		
		String[] wallpaper3 = {".##...##.", "#..#.#..#", "#...#...#", 
								".#.....#.", "..#...#..", "...#.#...", "....#...."};
		System.out.println(Arrays.toString(solution(wallpaper3)));
		System.out.println("---------------------------------");
		
		String[] wallpaper4 = {"..", "#."};
		System.out.println(Arrays.toString(solution(wallpaper4)));
		System.out.println("------------------------------------------------");
	}
	public static int[] solution(String[] wallpaper) {
		//출력 : 모든 파일을 지울 수 있는 드래그 거리의 최소길이
		//좌표점과 파일의 위치를 다르게 정의 (파일 위치 : 4개의 좌표점으로 만들어진 공간 내부에 위치)
		//파일 위치 : 두 격자점을 각각 왼쪽 위 ,오른쪽 아래로 하는 직사각형 내부
		//드래그 한 거리 |시작점x - 종착점y| + |시작점y - 종착점y|
		// # :파일o , . :파일x
		//좌표 가로 길이 : wallpaper의 가로길이 + 1
		//좌표 세로 길이 : wallpaper의 세로길이 + 1
		
		//파일이 있는 곳 중 가장 작은 (x,y)좌표,가장 큰 (x,y)좌표 구하기
		
		int[] startNEndArr = {-1, -1, -1, -1}; 
//		int[] startPoint = {-1, -1};
//		int[] endPoint = { -1, -1};
		
		for(int i = 0; i < wallpaper.length; i++) {
			//시작.끝포인트 초기 설정
			if(startNEndArr[0] == -1 && startNEndArr[1] == -1 && startNEndArr[2] == - 1 && startNEndArr[3] == -1) {
				
				if(wallpaper[i].contains("#")) {
					
					startNEndArr[0] = i;
					startNEndArr[1] = wallpaper[i].indexOf("#");
					startNEndArr[2] = i + 1;
					startNEndArr[3] = startNEndArr[1] + 1;
					i--;
				}
				continue;
			}
			
			//파일위치 찾기 , 시작.끝 포인트 위치조정
			for(int j = 0; j < wallpaper[i].length(); j++) {
				
				if(wallpaper[i].charAt(j) == '#') {
					
					if(startNEndArr[1] > j) {
						startNEndArr[1] = j;
					}
					if(startNEndArr[2] < i + 1) {
						startNEndArr[2] = i + 1;
					}
					if(startNEndArr[3] < j + 1) {
						startNEndArr[3] = j + 1;
					}
				}
			}	
		}
		
		return startNEndArr;	
	}

}
