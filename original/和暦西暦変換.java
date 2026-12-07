import java.util.Scanner;

public class 和暦西暦変換 {
	public static void main(String[] args) {
		int seireki = 0;
		int tosi = 0;
		int c = 0;//西暦の3.4桁目
		int y = 0;//西暦の1.2桁目
		int cy=0;//西暦合わせたもの

		System.out.println("和暦:\n昭和の場合は1\n平成の場合は2\n令和の場合は3を入力してください。");
		
		Scanner stdIn=new Scanner(System.in);
		seireki=stdIn.nextInt();
		
		if(seireki==1) {
			System.out.println("昭和何年ですか？");
			tosi=stdIn.nextInt();
			y=tosi+25;
			c=19;
		}
		
		if(seireki==2) {
			System.out.println("平成何年ですか？");
			tosi=stdIn.nextInt();
			y=tosi+88;
			
			if(y>=100) {//100を超えると西暦の3.4桁目が変わるため分けている。
				y=y-100;
				c=20;
				
			}else {
				c=19;
			}
		}
		
		if(seireki==3) {
			System.out.println("令和何年ですか？");
			tosi=stdIn.nextInt();
			y=tosi+18;
			c=20;
	}

		cy=c*100+y;
		System.out.print("西暦:"+cy+"年");
	}
}
