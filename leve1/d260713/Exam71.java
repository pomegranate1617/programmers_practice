//package leve1.d260713;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Stream;
//
//public class Exam71 {//데이터 분석
//	public static void main(String[] args) {
//		
//		int[][] data1 = {{1, 20300104, 100, 80}, 
//						{2, 20300804, 847, 37}, 
//						{3, 20300401, 10, 8}};
//		String ext1 = "date";
//		int val_ext1 = 20300501;
//		String sort_by1 = "remain";
//		System.out.println(solution(data1, ext1, val_ext1, sort_by1));
//		System.out.println("-------------------------------------------------");
//		
//	}
//	public static int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
//		//출력 : data에서 ext값이 val_ext보다 작은 데이터들을 sort_by를 기준으로 오름차순 정렬한 이차원 배열
//		//ext,sort_by : 코드번호, 제조일, 최대수량, 현재 수량 중 각각 랜덤 1개
//		//이차원 배열 데이터 순서 code,date,maximum,remain
//		String[] extType = {"code", "date", "maximum", "remain"};
//		
//		int extIdx = -1;
//		int sortIdx = -1;
//		
//		for(int i = 0; i < extType.length; i++) {
//			
//			if(ext.equals(extType[i])) {
//				extIdx = i;
//			}
//			
//			if(sort_by.equals(extType[i])) {
//				sortIdx = i;
//			}
//			
//			if(extIdx != -1 && sortIdx != -1) break;
//		}
//		
////		Stream<Integer[]> newArr =	Arrays.stream(data)
////							.flatMap(data -> data[i])
////							.fliter(product -> product[extIdx] < val_ext)
//////							.sort((product1, product2) -> Integer.compare(p	roduct1[sortIdx], product2[sortIdx])
////							.sort((product1, product2) ->{
////								if(product1[sortIdx] > product2[sortIdx]) return 1;
////								else if(product1[sortIdx] == product2[sortIdx]) return 0;
////								else return -1;
////							});
//		
//			List<Integer[]> dataList = new ArrayList<>();
//			
//			for(int i = 0; i < data.length; i++) {
//				
//				if(data[i][extIdx] < val_ext) {
//					
//					Integer[] objData = new Integer[data[i].length];
//					
//					for(int j = 0; j < data[i].length; j++) {
//						Integer element = data[i][j];
//						objData[j] = element;
//					}
//					dataList.add(objData);
//				}
//			}
//			
//			Integer[] sortArr = dataList.stream()
//					.sorted((objData1, objData2) 
//							-> Integer.compare(objData1[sortIdx], objData2[sortIdx]))
//					.toArray(Integer[] :: new);
//			배열은 stream사용시 포장클래스타입 배열로 변경해야함...
//          이런 경우 강제로 박싱하는등의 캐스팅?이 지원되지 않으므로
//			각 인덱스의 원소마다 꺼내가며 Integer등등의 포장클래스로 변환해야되는
//			번거로움이 있음..
//			Stream<Integer>와 IntStream의 경우 toArray()를 호출시
//   		리턴타입이 다름.
//			Stream<Integer>의 toArray()는 Object타입 반환
//			(=>매개변수에 Integer::new 등의 람다식 제공시 Integer타입등 포장타입으로 변환가능)
//			IntStream의 toArray()는 Integer타입 반환
//		
//	}
//}
