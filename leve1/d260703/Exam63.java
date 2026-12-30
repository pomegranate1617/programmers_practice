package leve1.d260703;

import java.util.ArrayList;
import java.util.List;

public class Exam63 {//중요한 단어를 스포 방지
	public static void main(String[] args) {
		
		String message1 = "here is muzi here is a cecret message";
		int[][] spoiler_ranges1 = {{0,3},{23,28}};
		System.out.println(solution(message1,spoiler_ranges1));
		System.out.println("-----------------------------------------------");
		
		String message2 = "my phone number is 01012345678 and may i have your phone number";
		int[][] spoiler_ranges2 = {{5,5},{25,28},{34,40},{53,59}};
		System.out.println(solution(message2,spoiler_ranges2));
		System.out.println("-----------------------------------------------");
		
		String message3 = "i like chocolate cake and orange juice and cola";
		int[][] spoiler_ranges3 = {{3,19},{30,37},{39,41}};
		System.out.println(solution(message3,spoiler_ranges3));
		System.out.println("----------------------------------------");
		
	}
	public static int solution(String message,int[][] spoiler_ranges) {
		//단어는 공백으로 구분,공백은 연속으로 2개 이상 불가
		//스포단어 공개는 왼쪽에서 오른쪽으로,동시에 공개 가능하지만 왼오순으로 판정
		//스포방지 구간은 단어의 구분을 신경쓰지 않고 지정됨
		//단어중 한글자라도 스포구간에 걸리면 그 단어는 스포단어
		//중요단어 : 
		//1.스포단어 아닌 구간에서 등장 한적 없어야 함
		//2.이전에 공개된 스포단어와 중복 x
		
		//출력: 중요단어의 갯수
		//사용 자료구조 : List
		//일반단어 리스트, 스포단어 리스트,중요단어 리스트
		//고려 사항 : 스포구간 내의 공백(단어구분)여부
		//단어 중간부터 스포구간 지정 시 구간을 공백을 만나기전까지 앞뒤로 늘려 해당
		//단어를 스포단어로 포함
		
		List<String> generalWordList = new ArrayList<>();
		List<String> spoWordList = new ArrayList<>();
		List<String> importWordList = new ArrayList<>();
		
		StringBuilder blurMessageSb = new StringBuilder(message);
		
		for(int i = 0; i < spoiler_ranges.length; i++) {
			
			int startIdx = spoiler_ranges[i][0];
			int endIdx = spoiler_ranges[i][1];
			
//			blurMessageSb.replace(startIdx, endIdx + 1, "*".repeat(endIdx - startIdx +1));
			for(int j = startIdx; j < endIdx + 1; j++) {
				
				if(message.charAt(j) != ' ') {
					blurMessageSb.replace(j, j + 1, "*");
				}
			}
		}
		
		String[] splitMsg = message.split(" ");
		String[] splitBlurMsg = blurMessageSb.toString().split(" ");
		
		for(int i = 0; i < splitMsg.length; i++) {
			
			if(splitBlurMsg[i].contains("*")) {
				spoWordList.add(splitMsg[i]);
			}else {
				generalWordList.add(splitMsg[i]);
			}
		}
		
		for(String spoWord : spoWordList) {
			
			if(generalWordList.contains(spoWord) || importWordList.contains(spoWord)) {
				continue;
			}else {
				importWordList.add(spoWord);
			}
		}
		
		return importWordList.size();
	}
}
