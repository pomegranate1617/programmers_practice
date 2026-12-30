package leve1.d260714;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exam71Re2_2 {//데이터 분석 //스트림으로 한꺼번에 풀기 가능 다시풀기
	public static void main(String[] args) {
		
		int[][] data1 = {{1, 20300104, 100, 80}, 
						{2, 20300804, 847, 37}, 
						{3, 20300401, 10, 8}};
		String ext1 = "date";
		int val_ext1 = 20300501;
		String sort_by1 = "remain";
		System.out.println(Arrays.deepToString(solution(data1, ext1, val_ext1, sort_by1)));
		
		int[][] data2 = {{1,20400103, 20, 10},
						{2, 20301002, 50, 50},
						{3, 20421121, 10, 3}};
		String ext2 = "maximum";
		int val_ext2 = 50;
		String sort_by2 = "date";
		System.out.println(Arrays.deepToString(solution(data2, ext2, val_ext2, sort_by2)));

	}
	public static int[][] solution(int[][] data, String ext, int val_ext,String sort_by){
		//출력 :조건에 맞는 이차원 배열만 필터링하여 리턴
		//조건1 : ext속성의 원소값이 val_ext미만인 데이터 필터링
		//조건2 : 필터링 된 데이터를 sort_by속성의 원소값을 기준으로 오름차순 정렬
		//-> 속성의 값들이 int형이므로 int형기준으로 오름차순 정렬
		

		String[] element = {"code", "date", "maximum", "remain"};
		
		int filterIdx = -1;
		int ascIdx = -1;
		
		for(int i = 0; i < element.length; i++) {
			
			if(ext.equals(element[i])) filterIdx = i;
			if(sort_by.equals(element[i])) ascIdx = i;
		}
		//필터링//int[] 는 배열로 참조타입이기 때문에 Integer가 아니어도 제네릭으로 사용가능
		List<int[]> filterList = new ArrayList<>();
		
		for(int i = 0; i < data.length; i++) {
			if(data[i][filterIdx] < val_ext) {
				filterList.add(data[i]);
			}
		}
		//배열생성
		int[][] sortArr = new int[filterList.size()][data[0].length];
		int idx = 0;
		
		for(int[] product : filterList) {
			sortArr[idx++] = product;
		}
		
		//정렬
		for(int i = 0; i < sortArr.length; i++) {
			for(int j = i + 1; j < sortArr.length; j++) {
				if(sortArr[i][ascIdx] > sortArr[j][ascIdx]) {
					int[] temp = sortArr[i];
					sortArr[i] = sortArr[j];
					sortArr[j] = temp;
				}
			}
		}
		
		return sortArr;
	}

}
