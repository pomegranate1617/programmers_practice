package leve1.d260616;

import java.util.Arrays;
import java.util.List;

public class Exam46Re7 {//문자열 내 마음대로 정렬하기//정답o //다른 사람코드보기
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
	}
	
	public static String[] solution(String[] strings,int n) {
		
		List<String> strList = Arrays.asList(strings);
		
		return strList.stream().sorted((str1,str2) ->{
			char charN1 = str1.charAt(n);
			char charN2 = str2.charAt(n);
			
			if(charN1 > charN2) return 1;
			else if(charN1 < charN2) return -1;
			else return str1.compareTo(str2);
		}).toArray(String[] :: new);
	}
}
