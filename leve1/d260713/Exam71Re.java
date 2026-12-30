package leve1.d260713;

import java.util.Arrays;

public class Exam71Re {//데이터 분석
	public static void main(String[] args) {
		int[][] data1 = {{1, 20300104, 100, 80}, 
						{2, 20300804, 847, 37}, 
						{3, 20300401, 10, 8}};
		String ext1 = "date";
		int val_ext = 20300501;
		String sort_by = "remain";
		solution(data1, ext1, val_ext, sort_by);

						
	}
	public static void solution(int[][] data, String ext, int val_ext, String sort_by){
		//출력 : data에서 ext값이 val_ext보다 작은 데이터들을 sort_by를 기준으로 오름차순 정렬한 이차원 배열
		//ext,sort_by : 코드번호, 제조일, 최대수량, 현재 수량 중 각각 랜덤 1개
		//이차원 배열 데이터 순서 code,date,maximum,remain
		String[] element = {"code", "date", "maximum", "remain"};
		int filterIdx = -1;
		int sortIdx = -1;
		for(int i = 0; i < element.length; i++) {
			if(ext.equals(element[i])) {
				filterIdx = i;
			}
			if(sort_by.equals(element[i])) {
				sortIdx = i;
			}
		}
		
		int[][] filterData = new int[data.length][data[0].length];
		int idx = 0;
		
		for(int i = 0; i < data.length; i++) {
			if(data[i][filterIdx] < val_ext) {
				filterData[idx++] = data[i];
			}
		}
		
		int nessasaryDataIdx = -1;
		for(int i = 0; i < filterData.length; i++) {
			for(int j = 0; j < filterData[i].length; j++) {
				if(filterData[i][j] == 0) {
					nessasaryDataIdx = i - 1;
					break;
				}
			}
		}
		
		int[][] importData = Arrays.copyOf(filterData, nessasaryDataIdx);
		
		
		
	}

}
