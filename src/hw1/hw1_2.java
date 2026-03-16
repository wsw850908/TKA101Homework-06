package hw1;

public class hw1_2 {
	public static void main(String[] args) {
		int eggs = 200;
		int eggsDozen = 12;
		
		int dozens = eggs / eggsDozen;
		
		int remainder =eggs % eggsDozen;
		
		System.out.println("200顆蛋共計是" + dozens + "打" + remainder + "顆");
		
		
	}
}
