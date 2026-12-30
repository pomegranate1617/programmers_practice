package leve1.d260618;

import java.util.Arrays;

public class Exam60Re8 {//실패율..//알고리즘 공부하고 다시 풀어보기...지금은 무리..ㅠㅠ
	public static void main(String[] args) {

		int n = 5;
		int[] stages = {2,1,2,6,2,4,3,3};
		System.out.println(Arrays.toString(solution(n, stages)));
		System.out.println("---------------------------------");
		
		int n2 = 4;
		int[] stages2 = {4,4,4,4,4};
		System.out.println(Arrays.toString(solution(n2, stages2)));
		System.out.println("----------------------------------");
	}
	
	public static int[] solution(int n, int[] stages) {
		//실패율 : 실패자 / 도달한 자(= 실패자 + 통과자)
		//실패자 = stages[i]의 숫자와 스테이지 숫자가 같은 사람
		//통과자 = stage[i]의 숫자가 해당 스테이지보다 큰 사람
		//도달한 자 = stage[i]가 해당 스테이지의 숫자와 같거나 큰 사람(실패자 + 통과자)
		//실패율 높은 스테이지부터 내림차순
		//실패율 같을 경우 스테이지 숫자로 오름차순
		//전체 이용자수 = stages.length
		int[] sortStages = Arrays.copyOf(stages, stages.length);
		Arrays.sort(sortStages);
		
		int[] failCnt = new int[n + 2];
		int[] passCnt = new int[n + 1];
		double[] failPercent = new double[n + 1];
		
		for(int i = 0; i < stages.length; i++) {
			
			int reachStages = stages[i];
			
			for(int j = 1; j < reachStages; j++) {
				passCnt[j]++;
			}
			
			failCnt[reachStages]++;
		}
		
		double prevFailPercent= 0.0;
		int[] failSortStages = new int[n];
		
		for(int i = 1; i < passCnt.length; i++) {
			
			int reachCnt = failCnt[i] + passCnt[i];
			
			if(reachCnt != 0) {
				failPercent[i] = (double)failCnt[i] / reachCnt;
			}else {
				failPercent[i] = 0.0;
			}
			
//			failSortStages[i - 1] = i; 
			
			if(prevFailPercent < failPercent[i] && i > 1) {
				
				failPercent[i - 1] = failPercent[i];
				failPercent[i] = prevFailPercent;
				
				failSortStages[i - 2] = i;
				failSortStages[i - 1] = i - 1;
				
				
			}else {
				failSortStages[i - 1] = i;
			}
			prevFailPercent = failPercent[i];
		}
		
		return failSortStages;
	}

}
