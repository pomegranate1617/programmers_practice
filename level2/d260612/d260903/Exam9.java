package level2.d260903;

public class Exam9 {//다음 큰 숫자
	public static void main(String[] args) {
		
		System.out.println(solution(78));
		System.out.println(solution(15));
		System.out.println(solution(1000000));
	}
	
	public static int solution(int n) {
		//n보다 큰 자연수
		//단,이진수 변환시 1의 갯수가 동일한 가장 작은 숫자
		//n은 1000000이하의 자연수
		
		//n의 이진수를 확인 후, 0과 1을 다시 재배치 한 숫자 중 가장 작은 수 구하기
		//그냥 숫자를 늘리는 것보다 위의 방법이 시간적으로 효율적인가?
		//n은 1000000이하의 자연수 이므로 이진수로 변경 시 자릿수가 더 늘어남...
		//=>늘어난 자릿수의 배치를 바꾸는 경우의 수가 많을거 같으니 그냥 숫자를 1씩 늘려 
		//확인하는게 더 빠를거 같음..
		
		//다른 사람 풀이 : 비트연산을 사용해서 풀음...
		//챗지피티 : 단순 반복보다는 비트연산을 이용하면 쉽고 간단하게 풀 수 있음..
		
		//n의 이진수 변환
		String binaryN = Integer.toBinaryString(n);
		//1갯수 구하기
		int oneCnt = 0;
		//일일히 for문 돌릴필요 없이 Integer.bitCout(1)하면 1갯수 구할 수 있음..
		for(int i = 0; i < binaryN.length(); i++) {
			if(binaryN.charAt(i) == '1') oneCnt++;
		}
		
		int nextNum = n;//다음 수
		int nextOneCnt;//다음 수의 1 갯수
		String binaryNext;//다음수의 이진수 변환
		
		
		do {
			nextNum++;
			binaryNext = Integer.toBinaryString(nextNum);
			
			nextOneCnt = 0;
			
			for(int i = 0; i < binaryNext.length(); i++) {
				if(binaryNext.charAt(i) == '1') nextOneCnt++;
			}
			
		}while(oneCnt != nextOneCnt);
		
		return nextNum;
	}

}
