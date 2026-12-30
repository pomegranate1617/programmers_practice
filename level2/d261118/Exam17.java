package level2.d261118;

import java.util.Arrays;

public class Exam17 {//행렬의 곱셈
	public static void main(String[] args) {
		int[][] arr1 = {{1, 4}, {3, 2}, {4, 1}};
		int[][] arr2 = {{3, 3}, {3, 3}};
		System.out.println(Arrays.deepToString(solution(arr1, arr2)));
		
		System.out.println("================================");
		
		int[][] arr3 = {{2, 3, 2},{4, 2, 4},{3, 1, 4}};
		int[][] arr4 = {{5, 4, 3},{2, 4, 1},{3, 1, 1}};
		System.out.println(Arrays.deepToString(solution(arr3, arr4)));
	}
	public static int[][] solution(int[][] arr1, int[][] arr2){
		
		int matrixRow = arr1.length;
		int matrixCol = arr2[0].length;
		int sameLength = arr1[0].length;//arr1의 열과 arr2의 행의 길이가 같을 때만 성립
		int[][] matrix = new int[matrixRow][matrixCol];
		
		for(int i = 0; i < matrixRow; i++) {//arr1의 행 증가
			
			for(int j = 0; j < matrixCol; j++) {//arr2의 열 증가
				
				int element = 0;
				
				for(int k = 0; k < sameLength; k++) {//arr1의 열과 arr2의 행 증가
					element += (arr1[i][k] * arr2[k][j]);
					//수정 필요 =>k < matrixRow에서 k < sameLength로 수정
				}
//				System.out.println("element출력:" + element);
				matrix[i][j] = element;
//				System.out.println(element);
			}
		}
		
		return matrix;
	}
}
