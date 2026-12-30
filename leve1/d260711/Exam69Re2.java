package leve1.d260711;

public class Exam69Re2 {//붕대 감기
	public static void main(String[] args) {
		
		int[] bandage1 = {5, 1, 5};
		int health1 = 30;
		int[][] attacks1 = {{2, 10}, {9, 15}, {10, 5}, {11, 5}};
		System.out.println(solution(bandage1, health1, attacks1));
		System.out.println("----------------------------------------");
		
		int[] bandage2 = {3, 2, 7};
		int health2 = 20;
		int[][] attacks2 = {{1, 15}, {5, 16}, {8, 6}};
		System.out.println(solution(bandage2, health2, attacks2));
		System.out.println("----------------------------------------");
		
		int[] bandage3 = {4, 2, 7};
		int health3 = 20;
		int[][] attacks3 = {{1, 15}, {5, 16}, {8, 6}};
		System.out.println(solution(bandage3, health3, attacks3));
		System.out.println("------------------------------------------");
		
		int[] bandage4 = {1, 1, 1};
		int health4 = 5;
		int[][] attacks4 = {{1, 2}, {3, 2}};
		System.out.println(solution(bandage4, health4 , attacks4));
		System.out.println("------------------------------------");
		
		int[] bandage5 = {1, 1, 1};
		int health5 = 4;
		int[][] attacks5 = {{1, 2},{2, 3},{3, 1}};
		System.out.println(solution(bandage5, health5, attacks5));
	}
	
	
	public static int solution(int[] bandage, int health, int[][] attacks) {
		//1초마다 +x 체력회복
		//t초 연속 붕대 통과 ->+y 체력 추가 회복
		//몬스터의 공격.기술 사용 시 체력 회복x
		//t초 연속 붕대감기 통과 or 중간에 치료 끊길 시 다시 연속 시간 초기화
		//체력 <= 0 이면  -1리턴
		//공격시간 1이상 1000이하
		
		//출력 : 남은 체력의 양
		//시간이 기본적으로 흐르고 있는 상황에서 공격시간을 확인해야 함
		//시작시간 1초 , 끝나는 시간 : 마지막 공격 시간
		//치료 후 부상 상태가 아닐 시 남은 시간이 있어도 치료지속시간 0으로 초기화
		//부상 상태가 아닐 시 치료X
		//중간에 체력0되면 죽은거로 간주해 바로 -1
		

		int bonusHealTime = bandage[0];
		int healOfSec = bandage[1];
		int bonusHeal = bandage[2];
		
		int remainHealth = health;//남은 체력
		
		int currentTime = 0;//현재 시간
		int endTime = attacks[attacks.length -1][0];//게임이 끝나는 시간
		
		int attackTimeIdx = 0;
		int nextAttackTime;//다음 공격 시간
		
		int continuousTime = 0;//치료 지속시간
		
		while(currentTime <= endTime) {
			//currentTime++;
			//currentTime++를 맨 뒤가 아니라 맨 앞에두면 왜 오류 생기지?
			//-> while에서 판단한 cureentTime과 값이 달라지므로 endTime을 넘는 값이 검증없이 
			//사용될 수 있기때문인거 같음.
			nextAttackTime = attacks[attackTimeIdx][0];
			
			if(currentTime == nextAttackTime) {
				
				continuousTime = 0;
				
				int damage = attacks[attackTimeIdx][1];
				remainHealth -= damage;
				
				attackTimeIdx++;
				
				if(remainHealth < 0) remainHealth = 0;
				
			}else {
				
				if(remainHealth < health) {
					
					continuousTime++;
					
					remainHealth += healOfSec;
					
					if(continuousTime == bonusHealTime) {
						remainHealth += bonusHeal;
						continuousTime = 0;
					}

					if(remainHealth > health) {
						remainHealth = health;
						continuousTime = 0;
					}
				}
			}
			
			if(remainHealth == 0) break;
			
			currentTime++;
		}
		
		return (remainHealth == 0) ? -1 : remainHealth;
				
	}
}
