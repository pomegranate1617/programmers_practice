package leve1.d260617;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Exam60Re5 {//실패율
	public static void main(String[] args) {
		int n = 5;
		int[] stages = {2,1,2,7,2,4,3,3};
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
		//도달한 자 = stage[i]가 해당 스테이지의 숫자와 같거나 큰 사람
		//실패율 높은 스테이지부터 내림차순
		//전체 이용자수 = stages.length
		
		Map<Integer,Double> failPercentMap = new HashMap<>();
		
		//낮은 레벨 순으로 정렬
		int[] stagesAscSort = Arrays.copyOf(stages, stages.length);
		Arrays.sort(stagesAscSort);
		
		//passCnt = 전체 유저수에서 자기자신 (레벨통과x)를 제외 하여 각 단계별
		//통과한 사람을 구함. stagesAscSort의 인덱스가 이동할 때마다 차감할 계획
		int passCnt = stagesAscSort.length - 1;//자기자신제외(통과 못했으니까)
		int[] failCntArr = new int[n + 1];
		
		for(int i = 1; i < failCntArr.length; i++) {
			
			for(int j = 0; j < stages.length; j++) {
				failCntArr[i]++;
			}
		}
		
		//stagesAscSort의 인덱스가 i(해당레벨)과 같아질 경우 통과인수를 줄이고
		//stagesAscSort배열의 인덱스를 이동시킴
		int idx = 0;
		for(int i = 1; i <= n; i++) {
			if(stagesAscSort[idx] == i) {
				idx++;
				passCnt--;
			}
			
			//도달 유저 없는 경우 실패율 0
			if(passCnt == 0) {
				failPercentMap.put(i, 0.0);
			}else {
				double failPercent = (double)failCntArr[i] / passCnt + failCntArr[i];
				failPercentMap.put(i, failPercent);
			}
			
		}
		
		Set<Map.Entry<Integer,Double>> entrySet = failPercentMap.entrySet();
		
		int[] sortArr = entrySet.stream().filter(entry -> 
			entry.getValue() != 0.0).sorted((stdEntry, compareEntry) ->{
				
				double stdValue = stdEntry.getValue();
				double compareValue = compareEntry.getValue();
				
				if(stdValue > compareValue) return -1;
				else if(stdValue < compareValue) return 1;
				else return 0;
			}).mapToInt(entry -> entry.getKey()).toArray();
		
		return sortArr;
		
		
	}
}
