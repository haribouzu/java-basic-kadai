package kadai_15;

public class CarExec_Chapter15 {

	private int gear = 1;//1速から５速のギア
	private int speed = 10;//ギアチェンジ後の速度を表す
	
	public void changeGear(int afterGear) {
		System.out.println("ギア"+gear+"から"+afterGear+"に切り替えました");
		gear = afterGear;
		if((0<gear)&&(gear<6)) {
			speed = gear*10;
		}else {
			speed =10;
		}
}
	public void run() {
		System.out.println("ギアは"+this.gear+"速、速度は時速"+speed+"kmです");
	}
}
