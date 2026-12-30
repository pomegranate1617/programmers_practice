package level2.d260904;

import java.math.BigInteger;

public class Exam10Re2 {//피보나치 수//다른 사람 풀이 보기
	public static void main(String[] args) {
//		System.out.println(solution(0));
//		System.out.println(solution(1));
//		System.out.println(solution(2));
		System.out.println(solution(3));
//		System.out.println(solution(4));
		System.out.println(solution(5));
//		System.out.println(solution(6));
//		System.out.println(solution(7));
		System.out.print("f30 :");
		System.out.println(solution(30));//f(n)이 1234567을 넘기 직전
		System.out.print("f31 :");
		System.out.println(solution(31));//f(n)이 처음으로 1234567을 넘은 경우
		System.out.println(solution(50));
		System.out.println(solution(100));
		System.out.println(solution(100000));// n이 100000이면 long이어도 오버플로우 됨...
	}
	
	public static int solution(int n) {
		//합을 직접 더해서 확인하고 나누는 방법은 오버플로우나므로 나머지의 규칙을 구해야 오버플로 없이 되는듯?
		//=>이전 수를 더하는거라 똑같이 오버플로우 남;;
		//BigInteger를 쓰면 long값 넘어도 표기 가능
		//BigInteger는 문자열형식으로 수를 표기한 객체이기 때문에 그 자체로는 사칙연산 불가 => 내부 숫자 계산 위해 메서드 BigInteger클래스내부 메서드 사용
		//+ :add(),- : subtract(),* : multiply(), / : divide(), % : remainder() 등...
		
		//챗지피티 : BigInteger사용 없이도 풀기 가능...
		BigInteger[] culmulativeNum = new BigInteger[n + 1];
		
		culmulativeNum[0] = new BigInteger("0");
		culmulativeNum[1] = new BigInteger("1");
		
		int circuit = 1;
		
		while(circuit < n) {
			circuit++;
			culmulativeNum[circuit] = culmulativeNum[circuit - 1].add(culmulativeNum[circuit - 2]); 
		}
		String remainderNum = String.valueOf(culmulativeNum[n].remainder(new BigInteger("1234567")));
		
		int answer = Integer.parseInt(remainderNum);
		
		return answer;
	}
//다른 사람 풀이 보니까 long타입 만으로도 오버플로우 없이 충분히 계산이 가능했음...
//culmulativeNum[i] = (culmulativeNum[i - 1] + culmulativeNum[i - 2]) % 1234567;
//처럼 계산을 중간에 저장없이 한꺼번에 하면 long안에서도 오버플로우 없이 가능해짐
//오버플로우가 나는건 계산 후 해당 타입에 변수가 대입되는 순간에 나는거 같음.
//계산 자체를 할 때는 타입보다 오버되어도 계산 자체는 되는거 같음...
	//=>챗지피티 : 아님 정수연산에서 계산하는 순간 이미 오버플로우가 발생
	//다른 사람 풀이에서 long으로 오버플로우가 발생하지 않는 이유는 배열에 계산한 
	//수 자체가 아닌 1234567로 나눈 나머지를 저장하기 때문임....
	//다음 인덱스는 i - 1의 나머지 i - 2인덱스의 나머지를 더해서 거기서 또 나머지를
	//구하는 형식이기 때문
	// 모듈러(나머지연산)의 성질 : F(n) % M = ((F(n-1) % M) + (F(n-2) % M)) % M
	//더한 다음 나머지를 구하나, 
	//각각 나머지를 구한 다음 더해서 다시 나머지를 구하나 결과가 같다.
}
