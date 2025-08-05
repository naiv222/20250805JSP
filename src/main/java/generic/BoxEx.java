package generic;

class Apple {}

public class BoxEx {
	public static void main(String[] args) {
		
		
		Box<String> box = new Box<String>();
		
		box.set("홍길동"); // 자동 타입 변환
		String name = box.get(box); // 강제 타입 변환
		System.out.println(name);
		
		Box box2 = new Box();
		box2.set(new Apple());
		
		Apple apple = (Apple) box2.get(box);
	}
}
