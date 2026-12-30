package leve1.d260710;

public class Exam68Re3_2 {//가장 많이 받은 선물 _2차원배열로 풀기
	public static void main(String[] args) {
		

		String[] friends1 = {"muzi", "ryan", "frodo", "neo"};
		String[] gifts1 = {"muzi frodo", "muzi frodo", "ryan muzi", "ryan muzi",
							"ryan muzi", "frodo muzi", "frodo ryan", "neo muzi"};
		System.out.println(solution(friends1, gifts1));
		System.out.println("--------------------------------------------");
		
		String[] friends2 = {"joy", "brad", "alessandro", "conan", "david"};
		String[] gifts2 = {"alessandro brad", "alessandro joy", "alessandro conan",
							"david alessandro", "alessandro david"};
		System.out.println(solution(friends2, gifts2));
		System.out.println("-----------------------------------------------");
		
		String[] friends3 = {"a", "b", "c"};
		String[] gifts3 = {"a b", "b a", "c a", "a c", "a c", "c a"};
		System.out.println(solution(friends3 , gifts3));
	}
	
	public static int solution(String[] friends,String[] gifts) {
		//출력 : 가장 많은 선물을 받을 사람의 선물 갯수
		//필요 데이터
		//1)1:1로 주고 받은 선물의 차 : 준 선물 - 받은 선물
		//2)선물지수 = 모든 사람에게 준 선물 - 모든 사람에게 받은 선물(1)의 합)
		
		int[][] giveNTakeArr = new int[friends.length][friends.length];
		//주고 받은 데이터 집어 넣기
		for(int i = 0; i < gifts.length; i++) {
			
			String[] personArr = gifts[i].split(" ");
			String giver = personArr[0];
			String taker = personArr[1];
			
			int giverIdx = -1;
			int takerIdx = -1;
			
			for(int j = 0; j < friends.length; j++) {
				
				if(giver.equals(friends[j])) {
					giverIdx = j;
				}
				if(taker.equals(friends[j])) {
					takerIdx = j;
				}
			}
			
			giveNTakeArr[giverIdx][takerIdx]++;
			giveNTakeArr[takerIdx][giverIdx]--;
		}
		
		//선물지수 저장
		int[] giftScoreArr = new int[friends.length];
		
		for(int i = 0; i < giveNTakeArr.length; i++) {
			
			for(int j = 0; j < giveNTakeArr[i].length; j++) {
				giftScoreArr[i] += giveNTakeArr[i][j];
			}
		}
		
		//데이터 꺼내서 비교 후 선물 개수 저장
		int[] getGiftArr = new int[friends.length];
		
		for(int i = 0; i < giveNTakeArr.length; i++) {
			
			for(int j = 0; j <giveNTakeArr.length; j++) {
				
				if(i == j) continue;
				//1:1로 준선물 - 받은 선물
				//양수일 때  : 선물 +1
				//0일 때 : 선물지수로 비교
				//선물지수가 클 때  : 선물+1
				if(giveNTakeArr[i][j] > 0) {
					getGiftArr[i]++;
				}else if(giveNTakeArr[i][j] == 0) {
					if(giftScoreArr[i] > giftScoreArr[j]) getGiftArr[i]++;
				}
			}
		}
		
		//선물 가장 많이 받을 사람의 선물 개수 찾기
		int max = getGiftArr[0];
		
		for(int i = 1; i < getGiftArr.length; i++) {
			if(max < getGiftArr[i]) max = getGiftArr[i];
		}
		
		return max;
	}

}
