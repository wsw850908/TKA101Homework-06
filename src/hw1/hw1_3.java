package hw1;

public class hw1_3 {
	public static void main(String[] args) {
		int totalSeconds = 256889;
		
		int secPerMin = 60;
		int secPerHour = 60*60;
		int secPerDay = 24*60*60;
		
		int days = totalSeconds / secPerDay;
		int daysRemainder = totalSeconds % secPerDay;
		
		int hours = daysRemainder / secPerHour;
		int hoursRemainder = daysRemainder % secPerHour;
		
		int minutes = hoursRemainder / secPerMin;
		
		int seconds = hoursRemainder % secPerMin;
		
		System.out.println(totalSeconds + "秒等於"); 
		System.out.println(days + "天" + hours + "小時" + minutes + "分" +seconds + "秒");
		
		
		
		
		
	}
}
