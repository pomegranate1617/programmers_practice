package leve1.d260717;

public class Exam74 {//바탕화면 정리
	public static void main(String[] args) {
		
		
	}
//	public static int solution(String[] wallpaper) {
//		//출력 : 모든 파일을 지울 수 있는 드래그 거리의 최소길이
//		//좌표점과 파일의 위치를 다르게 정의 (파일 위치 : 4개의 좌표점으로 만들어진 공간 내부에 위치)
//		//파일 위치 : 두 격자점을 각각 왼쪽 위 ,오른쪽 아래로 하는 직사각형 내부
//		//드래그 한 거리 |시작점x - 종착점y| + |시작점y - 종착점y|
//		// # :파일o , . :파일x
//		//좌표 가로 길이 : wallpaper의 가로길이 + 1
//		//좌표 세로 길이 : wallpaper의 세로길이 + 1
//		
//		//세로 길이 : 시작 좌표에서 맨 마지막에 위치한 파일의 행길이
//		//가로 길이 : 모든 파일을 포함 가능하게 하는 최소길이()
//		//현재 행.열의 범위가 이전 행의 길이의 범위안에 들어가는지 판단하고
//		//모두 들어가지 않을 시 들어가지 않는 범위를 포함시켜 가로.세로 범위를 증가시킴
//		
//		int[] startPoint = {-1, -1};
//		int[] endPoint = {-1, -1};
//		//맨 처음 파일위치로 시작포인트 설정
//		for(int i = 0; i < wallpaper.length; i++) {
//			
//			if(startPoint[0] == -1 && startPoint[1] == -1) {
//				
//				if(wallpaper[i].contains("#")) {
//					
//					startPoint[0] = i;
//					startPoint[1] = wallpaper[i].indexOf("#");
//					endPoint[0] = i + 1;
//					endPoint[1] = startPoint[1] + 1;
//				}else {
//					continue;
//				}
//			}
//			
//			if(wallpaper[i].contains("#")) {
//				
//			}
//		}		
//	}
}
