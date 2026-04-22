package kadai_018;
//親クラス
abstract public class Kato_Chapter18 {

	public String familyName = "加藤";
	public String adress = "住所は東京都中野区〇×です";
	public String givenName;
	
	//共通の紹介を出力する
	public void commonIntroduce() {
		System.out.println("名前は"+familyName+givenName+"です");	
		System.out.println(adress);
	}
	
	
	
	//個別の紹介を出力する
	abstract public void eachIntroduce();
	
	//紹介を実行する
	public void execIntroduce() {
		commonIntroduce();
		eachIntroduce();
	}
	
	
	
}
