package level2.d260908;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Exam12 {//귤 고르기
	public static void main(String[] args) {
		int k1 = 6;
		int[] tangerine1 = {1,3,2,5,4,5,2,3};
		System.out.println(solution(k1, tangerine1));
		System.out.println("-----------------------");
		
		int k2 = 4;
		int[] tangerine2 = {1,3,2,5,4,5,2,3};
		System.out.println(solution(k2, tangerine2));
		System.out.println("-----------------------");
		
		int k3 = 2;
		int[] tangerine3 = {1,1,1,1,1,2,2,2,3};
		System.out.println(solution(k3, tangerine3));
	}
	
	public static int solution(int k, int[] tangerine) {
		//한 상자에 담는 귤크기 종류 최소화
		//크기에 상관없이 같은 크기에 귤이 많은 순서대로 상자에 집어넣기
		//리턴값 = 상자에 담긴 귤크기 종류 갯수
		// 1 <= 귤크기 <= 10,000,000
		//방법1
		//귤 크기에 따라 갯수로 분류 후 가장 큰 값을 가진것부터 상자에 넣기
		//리스트의 인덱스 = 귤크기 - 1 > 리스트로는 배열처럼 인덱스 조작 불가...
		//배열의 인덱스를 활용해 볼까?>모든 원소가 다르다면 최대 배열길이가 100,000이 됨...
		//=>너무 길어질거 같음..
		//맵이용 > 크기별로 구분은 가능하지만 가장 큰 값이 들어 있는 것을 찾기 복잡
		
		//방법2
		//귤을 상자에 넣고 상자가 꽉 찼을 때,새로 넣은 수가 가장 작은 크기보다 크면 최솟값 귤 빼기
		//우선순위 큐 이용해서 가득차면 가장 작은 값 빼고 새로 넣을 수  있게 해볼까?
		
		PriorityQueue<Integer> boxQue = new PriorityQueue<>(k);
		
		for(int i = 0; i < tangerine.length; i++) {
			
			//isFull메서드 없나?
			
			//peek은 가장 작은거 보는게 아니라 0인덱스 보는거임..
//			if(boxQue.size() == k && tangerine[i] > boxQue.peek()) {
//				boxQue.poll();
//			}
//			boxQue.offer(tangerine[i]);
			
			if(boxQue.size() == k) {
				int pollTanger = boxQue.poll();
				
				if(pollTanger < tangerine[i]) {
					boxQue.offer(tangerine[i]);
				}else {
					boxQue.offer(pollTanger);
				}
			}else {
				boxQue.offer(tangerine[i]);
			}
			
//			System.out.println("현재 박스에 들어간 귤 갯수 :" + boxQue.size());
		}
		
		Map<Integer, Integer> sizeMap = new HashMap<>();
		
		//이러면 최소 종류수 맞추기는 불가능임;;
		//최솟값을 빼는게 아니라 가장 많은 갯수를 가진 크기부터 넣을 수 있도록 해야...
//		for(int i = 0; i < boxQue.size(); i++) {//boxQue.size()가 계속 변하므로 오류남...
		for(int i = 0; i < k; i++) {
			int size = boxQue.poll();
//			System.out.println("귤꺼내기" + size);
			
			if(sizeMap.containsKey(size)) {
				int sizeCnt = sizeMap.get(size);
//				System.out.println("sizecnt증가 전" + sizeCnt);
				sizeMap.replace(size, ++sizeCnt);
//				System.out.println("sizecnt변화: " + sizeCnt);
			}else {
				sizeMap.put(size, 1);
			}
		}
		
		return sizeMap.size();
		
		
		
	}

}
