import java.util.Scanner;

public class 曜日算出演算 {
	public static void main(String[] args) {
	
	int seireki=0;	
	int tosi=0;
	int y=0;//西暦の3.4桁目
	int c=0;//西暦の1.2桁目
	int cy=0;
	int m=0;//月
	int d=0;//日付
	int w=0;//曜日
	
	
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
		
		if(y>=100) {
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
	
System.out.println("何月何日生ですか？\n月を入力し次に日付を入力してください");
m = stdIn.nextInt();
d = stdIn.nextInt();
	

if(m==1) {	
	if(y==0) {
		c=c-1;
		y=99;
		cy=cy-1;
		m=13;
		
	}else{
		
		y=y-1;
		cy=cy-1;
		m=13;
		
	}
}

if(m==2) {	
	if(y==0) {
		c=c-1;
		y=99;
		cy=cy-1;
		m=14;
		
	}else{
		
		y=y-1;
		cy=cy-1;
		m=14;
		
	}	
}


w=(d+(((26*m)+(26*1))/10)+y+(y/4)+(-2*(cy/100))+(cy/400));	


int t=0;//レープのために使用する

while(w<0) {
	
	w=w+7*t;
	t++;
}

w=w%7;

	

if (w == 1) {
	System.out.println("日曜日です");
}

if (w == 2) {
	System.out.println("月曜日です");
}

if (w == 3) {
	System.out.println("火曜日です");
}

if (w == 4) {
	System.out.println("水曜日です");
}

if (w == 5) {
	System.out.println("木曜日です");
}

if (w == 6) {
	System.out.println("金曜日です");
}

if (w == 0) {
	System.out.println("土曜日です");
}
}
}

