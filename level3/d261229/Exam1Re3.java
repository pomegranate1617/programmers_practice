package level3.d261229;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Stack;

public class Exam1Re3 {//표 편집
	public static void main(String[] args) {
		
		int n1 = 8;
		int k1 = 2;
		String[] cmd1 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z"};
		System.out.println(solution(n1, k1, cmd1));
		System.out.println("-------------------------------------");
		
		int n2 = 8;
		int k2 = 2;
		String[] cmd2 = {"D 2","C","U 3","C","D 4","C","U 2","Z","Z","U 1","C"};
		System.out.println(solution(n2, k2, cmd2));
	}
	
	public static String solution(int n, int k, String[] cmd) {
		//map으로 행번호와 뒤에 연결되어 있었던 행번호를 같이 저장하고(행번호, 뒷행의 행번호)
		//복구시 뒷행번호를 가진 인덱스 앞에 복구
		//뒷행 삭제시 map에서 연결행 번호 업데이트
//		Map<Integer, Integer> chartMap = new HashMap<>();//순서구분이 없어서 제외
		
		//인덱스로 순서 구분 가능하고, 삭제.삽입 쉽도로 LinkedList사용
		List<Data> chartList = new LinkedList<>();

		Stack<Data> delSt = new Stack<>();//삭제 데이터 관리
		
		for(int i = 0; i < n; i++) {//리스트 초기화
			
			if(i == 0) {
				chartList.add(new Data(i, i + 1, -1));
				continue;
			}
			if(i == n - 1) {
				chartList.add(new Data(i, -1, i - 1));
				continue;
			}
			chartList.add(new Data(i, i + 1, i - 1));
		}
		
		int cursor = k;//커서 초기화
		
		for(int i = 0; i < cmd.length; i++) {
			
			String[] commandArr = cmd[i].split(" ");
			
			switch(commandArr[0]) {
				
				case "U":
					cursor -= Integer.parseInt(commandArr[1]);
					if(cursor < 0) cursor = 0;
					break;
					
				case "D" :
					cursor += Integer.parseInt(commandArr[1]);
					if(cursor >= chartList.size()) cursor = chartList.size() - 1;
					break;
					
				case "C" :
					Data delData = chartList.remove(cursor);
					//삭제스택 head 데이터와 리스트의 데이터 연결관계 수정
					if(!delSt.isEmpty()) {
						if(delSt.peek().prevNum == delData.rowNum) {
							delSt.peek().setPrevNum(delData.prevNum);
							continue;
						}
						if(delSt.peek().nextNum == delData.rowNum) {
							delSt.peek().setNextNum(delData.nextNum);
						}
					}
					
					delSt.push(delData);

					//커서수정,chartList내부의 데이터 연결관계 수정
					if(cursor > chartList.size() - 1) {
						cursor--;
						chartList.get(cursor).setNextNum(-1);
					}else {
						chartList.get(cursor + 1).setPrevNum(delData.prevNum);
						chartList.get(cursor - 1).setNextNum(delData.nextNum);
					}
					break;
					
				case "Z" :
					Data recovery = delSt.pop();
					//여기서 IndexOutOfBoundsException오류남...
					//prev와 next연결관계에서 뭔가 문제 있는거 같음..?
					int insertIdx = chartList.indexOf(recovery.nextNum);

					Data cursorData = chartList.get(cursor);	
					if(cursorData.compareTo(recovery) == 1) {
						cursor++;
					}
//					else if(cursorData.compareTo(recovery) == -1){
//						cursor--;
//					}
					chartList.add(insertIdx, recovery);
					
					//복구 데이터의 앞 데이터의 next수정 필요
					chartList.get(insertIdx - 1).setNextNum(recovery.rowNum);
					//복구 데이터의 뒷 데이터의 prev수정 필요
					chartList.get(insertIdx + 1).setPrevNum(recovery.rowNum);
					break;
			}
		}
		
		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < n; i++) {
			if(chartList.contains(i)) sb.append("O");
			else sb.append("X");
		}
		
		return sb.toString();
	}
}

class Data implements Comparable<Data>{
	
	public int prevNum;
	public int rowNum;
	public int nextNum;
	
	public Data(int rowNum, int nextNum, int prevNum) {
		this.rowNum = rowNum;
		this.nextNum = nextNum;
		this.prevNum = prevNum;
	}
	

	
	public void setPrevNum(int prevNum) {
		this.prevNum = prevNum;
	}
	
	public void setNextNum(int nextNum) {
		this.nextNum = nextNum;
	}
	
	@Override
	public int hashCode() {
		return Objects.hashCode(this.rowNum);
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof Data data) {
			return this.rowNum == data.rowNum;
		}else {
			return false;
		}
	}
	
	@Override
	public int compareTo(Data data) {
		//Comparable<T>의 compareTo의 경우 제네릭타입을 포함하는 메서드의 경우 
		//클래스의 이름 뒤에 implement 필수
		return Integer.compare(this.rowNum, data.rowNum);
	}
}
