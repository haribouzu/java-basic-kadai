package kadai_028;

import java.util.HashMap;
import java.util.Scanner;

public class Jyanken_Chapter28 {
	public String getMyChoice() {
		
	Scanner scanner = new Scanner(System.in);
		
		String choice ="";
		
	  while(true){
		  
		  choice = scanner.nextLine();
			if(choice.equals("r")||choice.equals("s")||choice.equals("p")){
				scanner.close();
				break;	
			}else {
				System.out.println("r,s,pを出力しましょう");
			}
			}
		return choice;
		
  }
	
	public String getRandom() {
		String[]enemy = {"r","s","p"};
			
		int index = (int) Math.floor(Math.random() * 3);
        return enemy[index];
	}
	
	public void playGame() {
		String onore = getMyChoice();
		String you = getRandom();
		
		HashMap<String,String> jaken = new HashMap<>();
		jaken.put("r","グー" );
		jaken.put("s","チョキ" );
		jaken.put("p","パー" );
		
		System.out.println("自分の手は"+jaken.get(onore)+",対戦相手の手は"+jaken.get(you));
		
	
	if(onore.equals(you)) {
		System.out.println("あいこです");
	}else if((onore.equals("r")&&you.equals("s")) || (onore.equals("s")&&you.equals("p")) || (onore.equals("p")&&you.equals("r"))){
		System.out.println("自分の勝ちです");
	}else  {
		System.out.println("自分の負けです");
	}
	}
	
	
	
	
	
}
