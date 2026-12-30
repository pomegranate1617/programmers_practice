package leve1.d260718;

import java.util.Arrays;


public class Exam75 {//대충 만든 자판
	public static void main(String[] args) {
		String[] keymap1 = {"ABACD", "BCEFD"};
		String[] targets1 = {"ABCD","AABB"};
		System.out.println(Arrays.toString(solution(keymap1, targets1)));
		System.out.println("----------------------------------------");
		
		String[] keymap2 = {"AA"};
		String[] targets2 = {"B"};
		System.out.println(Arrays.toString(solution(keymap2, targets2)));
		System.out.println("--------------------------------------");
		
		String[] keymap3 = {"AGZ", "BSSS"};
		String[] targets3 = {"ASA","BGZ"};
		System.out.println(Arrays.toString(solution(keymap3, targets3)));
		System.out.println("------------------------------------------");
		
		String[] keymap4 = {"ACD", "CGF"};
		String[] targets4 = {"ABG", "ACG"};
		System.out.println(Arrays.toString(solution(keymap4, targets4)));
		System.out.println("-------------------------------------------");
		
		String[] keymap5 = {"AA"};
		String[] targets5 = {"B", "C"};
		System.out.println(Arrays.toString(solution(keymap5, targets5)));
		System.out.println("---------------------------------------------");
		
		String[] keymap6 = {"BAC", "AA"};
		String[] targets6 = {"CD", "AA"};
		System.out.println(Arrays.toString(solution(keymap6, targets6)));
		
		
	}
	
	public static int[] solution(String[] keymap, String[] targets) {
		//출력 : 문장 작성을 위한 최소 키누름수의 배열
		//한 문자가 여러키에 동시에 중복 위치 가능
		//한 키에 동일문자 여러번 중복 할당 가능
		//해당 문자 없어 완성 못할경우 -1
		
		//각 문자마다 최소인덱스를 찾아 배열에 정리
		//만들고자하는 문자열의 모든 문자를 쪼개 최소인덱스를 찾은 후 
		//인덱스 + 1한 값들을 모두 더함
		
		//'Z' - 'A' + 1 = 26 값만 덜렁 넣지 말기..
		int[] minPressArr = new int[26];
		int differenceAskiNum = Math.abs(0 - 'A');
		//Arrays.fill(넣을 배열,넣을 값);하면 아래처럼 채워줌.
		for(int i = 0; i < minPressArr.length; i++) {
			minPressArr[i] = -1;
		}
		
		for(int i = 0; i < keymap.length; i++) {
			
			char[] keyArr = keymap[i].toCharArray();
			
			for(int j = 0; j < keyArr.length; j++) {
				
				int putIdx = keyArr[j] - differenceAskiNum;
//				System.out.println("Idx: " + putIdx);
				if(minPressArr[putIdx] > j || minPressArr[putIdx] == -1) {
					minPressArr[putIdx] = j + 1;
				}
			}
		}
		
		
		int[] pressCntArr = new int[targets.length];
		
		for(int i = 0; i < targets.length; i++) {
			
			int pressCnt = 0;
			char[] sentenceArr = targets[i].toCharArray();
			
			for(int j = 0; j < sentenceArr.length; j++) {
				
				int idx = sentenceArr[j] - differenceAskiNum;
				
				//이게 왜 제대로 나오지? 
				//pressCnt의 상태가 0인 경우, minPressArr[idx]에
				//최소 인덱스 값이 저장되지 않은 문자의 값 -1 이 더해져서 우연히 맞는 값이 나옴...
//				if(idx == -1) {
//					pressCnt = -1;
//					break;
//				}
				if(minPressArr[idx] == -1) {
					pressCnt = -1;
					break;
				}else {
					pressCnt += minPressArr[idx];
				}
			}
			
			pressCntArr[i] = pressCnt;
		}
		
		return pressCntArr;
	}

}
