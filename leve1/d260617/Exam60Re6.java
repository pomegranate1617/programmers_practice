package leve1.d260617;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Exam60Re6 {//실패율 =>정답o,근데 오래걸림..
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
		
		//모든 스테이지 클리어 시 n + 1스테이지로 표시
		int[] failCnt = new int[n + 2];
		int[] passCnt = new int[n + 1];
		
		Map<Integer, Double> failPercentMap = new HashMap<>();
		
		for(int i = 0; i < stages.length; i++) {
			
			int reachStage = stages[i];
			
			for(int j = 1; j <= reachStage; j++) {
				
//				System.out.println(passCnt[j]);
				if(j != reachStage) {
					passCnt[j]++;
				}
				else {
					failCnt[j]++;
				}
			}
//			failCnt[reachStage]++;
		}
		
		for(int i = 1; i < passCnt.length; i++) {
			
			int reachCnt = failCnt[i] + passCnt[i];
			double failPercent = 0;
			
			if(reachCnt != 0) {
				failPercent = (double)failCnt[i] / (passCnt[i] + failCnt[i]);
			}
			
			failPercentMap.put(i, failPercent);
		}
		
		Set<Map.Entry<Integer, Double>> entrySet = failPercentMap.entrySet();
		
		//n을 넘는 스테이지는 집계x
		int[] sortStagesArr = entrySet.stream()
								.filter(entry -> entry.getKey() <= n)
								.sorted((entry1,entry2) ->{
			
									double stdValue = entry1.getValue();
									double compareValue = entry2.getValue();
									
									if(stdValue > compareValue) return -1;
									else if(stdValue < compareValue) return 1;
									else {
										
										int stdKey = entry1.getKey();
										int compareKey = entry2.getKey();
										
										if(stdKey > compareKey) return 1;
										else if(stdKey < compareKey) return -1;
										else return 0;
									}
								}).mapToInt(entry -> entry.getKey()).toArray();
		
		return sortStagesArr;
	}

}
