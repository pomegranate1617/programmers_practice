package leve1.d260707;

public class Exam66 {//동영상 재생기
	public static void main(String[] args) {
		String video_len1 = "34:33";
		String pos1 = "13:00";
		String op_start1 = "00:55";
		String op_end1 = "02:55";
		String[] commands1 = {"next", "prev"};
		System.out.println(solution(video_len1, pos1, op_start1, op_end1, commands1));
		System.out.println("-------------------------------------------------");
		
		
		String video_len2 = "10:55";
		String pos2 = "00:05";
		String op_start2 = "00:15";
		String op_end2 = "06:55";
		String[] commands2 = {"prev", "next", "next"};
		System.out.println(solution(video_len2, pos2, op_start2, op_end2, commands2));
		System.out.println("----------------------------------");
		
		String video_len3 = "07:22";
		String pos3 = "04:05";
		String op_start3 = "00:15";
		String op_end3 = "04:07";
		String[] commands3 = {"next"};
		System.out.println(solution(video_len3, pos3, op_start3, op_end3, commands3));
		System.out.println("----------------------------------");
		
		String video_len4 = "04:08";
		String pos4 = "00:15";
		String op_start4 = "00:15";
		String op_end4 = "04:07";
		String[] commands4 = {"next"};
		System.out.println(solution(video_len4, pos4, op_start4, op_end4, commands4));
		System.out.println("----------------------------------");
	}
	
	
	public static String solution(String video_len, String pos, String op_start,String op_end,String[] commands) {
		//commands배열 = 사용자가 행하는 동작들 순서
		//10초 전 이동 (prev): 10초미만인경우 동영상 맨처음
		//10초 후 이동 (next): 남은 시간 10초미만인경우 동영상 맨끝이동
		//오프닝 건너뛰기 : 오프닝구간 들어가면 오프닝 끝나는 구간으로 이동
		//분.초가 한자리인 경우 앞에 0붙임 ex)06
		//동영상 길이는 1시간 미만
		//출력형식 mm : ss
		
		//모든 시간을 초단위로 변경후 계산
		String[] videoArr = video_len.split(":");
		String[] posArr = pos.split(":");
		String[] opStartArr = op_start.split(":");
		String[] opEndArr = op_end.split(":");
		
		int videoLenSec = Integer.parseInt(videoArr[0]) * 60 + Integer.parseInt(videoArr[1]);
		int posSec = Integer.parseInt(posArr[0]) * 60 + Integer.parseInt(posArr[1]);
		int opStartSec = Integer.parseInt(opStartArr[0]) * 60 + Integer.parseInt(opStartArr[1]);
		int opEndSec = Integer.parseInt(opEndArr[0]) * 60 + Integer.parseInt(opEndArr[1]);
		
		if(posSec >= opStartSec && posSec <= opEndSec) {
			posSec = opEndSec;
		}
		
		if(posSec > videoLenSec) posSec = videoLenSec;
		
		for(int i = 0; i < commands.length; i++) {
			
			String command = commands[i];
			
			if(command.equals("prev")) {
				posSec -= 10;
				if(posSec < 0) posSec = 0;
			}else if(command.equals("next")) {
				posSec += 10;
				if(posSec > videoLenSec) posSec = videoLenSec;
			}
			
			if(posSec >= opStartSec && posSec <= opEndSec) {
				posSec = opEndSec;
			}
		}
		
		int minute = posSec / 60;
		int second = posSec % 60;
		
		String minuteCorrection = minute < 10 ? "0" + minute : minute + "";
		String secondCorrection =  second < 10 ? "0" + second : second + "";
		
		return minuteCorrection + ":" + secondCorrection;
		
	}
}
