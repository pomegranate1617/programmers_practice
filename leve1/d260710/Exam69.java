package leve1.d260710;

public class Exam69 {//붕대 감기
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
	}
	public static int solution(int[] vandage, int health, int[][] attacks) {
		//1초마다 +x 체력회복
		//t초 연속 붕대 통과 ->+y 체력 추가 회복
		//몬스터의 공격.기술 사용 시 체력 회복x
		//t초 연속 붕대감기 통과 or 중간에 치료 끊길 시 다시 연속 시간 초기화
		//체력 <= 0 이면  -1리턴
		//공격시간 1이상 1000이하
		
		//출력 : 남은 체력의 양
		//이전 공격시간과 현재 공격 시간의 차 필요 (단 처음 공격시는 필요x)
		//다음 공격까지의 차가 연속 붕대 통과 시간 보다 짧을 시 진행 시간 0으로 초기화
		int addHealTime = vandage[0];
		int healOfSec = vandage[1];
		int addHeal = vandage[2];
		int totalHealth = health;
		
		
		int prevAttackTime = attacks[0][0];
		int nowAttackTime;
		
		int damage;
		
		damage = attacks[0][1];
		totalHealth -= damage;
		
		for(int i = 1; i <  attacks.length; i++) {
			
			nowAttackTime = attacks[i][0];
			damage = attacks[i][1];
			
			int gapTime = nowAttackTime - prevAttackTime - 1;
			
			int healTime = 1;
			int flowTime = 1;
			
			while(flowTime <= gapTime) {
				//for문에서 일일히 공격시간 배열을 읽는게 아니라 시간이 흐르는 동안 
				//공격타임이 언제인지 읽도록 해야함.
				boolean isAddHealSuccess = (healTime == addHealTime);
				
				if(isAddHealSuccess) {
					totalHealth += addHeal;
					healTime = 1;
				}else {
					healTime++;
				}
				
				totalHealth += healOfSec;
				
				flowTime++;
				
				if(totalHealth > health) totalHealth = health;
				if(totalHealth < 0) totalHealth = 0;
				
				prevAttackTime = nowAttackTime;
			}
		}
		
		
		if(totalHealth > 0) {
			return totalHealth;
		}else {
			return -1;
		}
	}
	
	
	
}
