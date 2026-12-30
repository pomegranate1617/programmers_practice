package leve1.d260617;

import java.util.Arrays;

public class Exam46Re8 {//문자열 내 마음대로 정렬하기 //다른 사람 코드 보기
	public static void main(String[] args) {

		String[] strings1 = {"sun","bed","car"};
		int n = 1;
		String[] arr1 = solution(strings1,n);
		System.out.println(Arrays.toString(arr1));
		System.out.println("-----------------------");
		
		String[] strings2 = {"abce","abcd","cdx"};
		int n2 = 2;
		String[] arr2 = solution(strings2,n2);
		System.out.println(Arrays.toString(arr2));
		System.out.println("-----------------------");
	
		String[] strings3 = {"ab","cd","ab","fg"};
		int n3 = 1;
		String[] arr3 = solution(strings3,n3);
		System.out.println(Arrays.toString(arr3));
		System.out.println("---------------------------");
		
		String[] strings4 = {"aa","aa","aaa","aa"};
		int n4 = 1;
		String[] arr4 = solution(strings4,n4);
		System.out.println(Arrays.toString(arr4));
		System.out.println("-----------------------------");
	}
	
	public static String[] solution(String[] strings, int n) {
		//n번째 인덱스 글자로 정렬
		//같을 시 사전순 정렬
		String[] sortArr = Arrays.copyOf(strings, strings.length);
		
		for(int i = 0; i < sortArr.length; i++) {
			
			for(int j = i + 1; j < sortArr.length; j++) {
				
				char stdChar = sortArr[i].charAt(n);
				char compareChar = sortArr[j].charAt(n);
				
				if(stdChar > compareChar) {
					
					String temp  = sortArr[i];
					sortArr[i] = sortArr[j];
					sortArr[j] = temp;
				}
				else if(stdChar < compareChar){
					continue;
				}else {
					
					String stdStr = sortArr[i];
					String compareStr = sortArr[j];
					
					int compareNum = stdStr.compareTo(compareStr);
					//방법1)정답 o => 사이트 내에서는 정답은 맞으나 테스트케이스 추가되면 버그터지는 안좋은 코드
					
					if(compareNum < 0) {
						continue;
					}else if(compareNum > 0) {
						
						String temp  = sortArr[i];
						sortArr[i] = sortArr[j];
						sortArr[j] = temp;
					}else {
						//두번째 else문(문자열이 같을 경우)에서 같은 문자열을 정렬하려면 동일문자열 뒤의 
						//인덱스에 정렬해 두고 뒤의 인덱스들을 한칸씩 밀어야 하고(ArrayList방식) 
						//그러기 위해서는 for문이 하나 더 필요하다고 생각
						//지금 2중for문 도는 상태에서 하나 더 for문을 사용하면 O(n^3)
						//어짜피 인덱스를 한칸씩 뒤로 미는거나 한 인덱스 뒤에것이랑 바꾸는거나 별 차이 없다고 생각
						//설령 그렇게 바꾸고 나서 정렬이 이상해져도 어짜피 i,j인덱스 뒤에것들은 정렬이 
						//안되어있으니까 차례오면 정렬이 될거라고 생각함...
						
						//제미나이 피드백
						//선택정렬은 루프가 배열 끝까지 돌 때까지 비교의 기준이 되는값(sortArr[i])이
						//함부로 바뀌면 안됨. 즉, 가장 작은 값을 찾았을 때 딱 한번만 교환해야 함.
						//이 코드는 이 원칙을 위배(루프불변성,기준값 일관성)
						//현재의 구역 i가 아닌 아직 검사하지 않은 미래의 구역(i+1,...등)에 있는
						//데이터들의 순서를 임의로 조작하거나 오염시키면 안됨.(정렬 영역의 분할 및 단조성 위배)
						//알고리즘에서 밀어내기(삽입)과 바꾸기(스왑swap)은 큰 차이이다...
						
						
						if(i + 1 < sortArr.length && (i + 1) != j) {
							
							String temp = sortArr[j];
							sortArr[j] = sortArr[i + 1];
							sortArr[i + 1] = temp;
						}
					}
					
					//위의 코드는전체적으로는 버블정렬(?)을 사용하고 문자가 다를 경우 삽입정렬(?)을 
					//사용하려고 의도한것인데 두가지의 정렬을 동시에 섞어서 구현하는 것 자체가 위배
					//인건가? 두가지의 정렬을 섞어써도 저 두가지의 법칙을 위배하지 않고 짤 수 있나?
					//=>제미나이 :가능,실제로 있는 기법으로 하이브리드 정렬이라고 부름.. 
					//하이브리드 정렬 : 여러 정렬을 섞어쓰는 행위? 
					//단, 섞어 쓸 때 각 알고리즘이 서로 탐색 영역(인덱스)을 침범하지 않도록 경계를
					//나누거나, 정석적인 규칙을 정확히 지켜야 함
					//버블정렬,삽입정렬 공부하기...;;
					//버블정렬 : 두 인덱스의 값을 바꾸며 정렬하는 것?
					//삽입정렬 : 한 값을 두 인덱스 사이에 밀어넣고 기존에 있던 값들은 한칸씩 뒤의 인덱스로 이동시는 것?
					
//					//방법2)정답o	=> 사이트 내에서는 정답은 맞으나 테스트케이스 다른거 추가되면 버그터지는 안좋은 코드		
//					if(compareNum < 0) {
//						continue;
//					}else if(compareNum > 0) {
//						
//						String temp  = sortArr[i];
//						sortArr[i] = sortArr[j];
//						sortArr[j] = temp;
//					}else {
//					//sortArr의 i인덱스부터 j인덱스까지를 오름차순 정렬(사전순)
//						Arrays.sort(sortArr,i,j);
//					}
//					
				}
			}
		}
		
		return sortArr;
	}

}
