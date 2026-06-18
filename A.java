import java.util.Scanner;
import java.util.Random;

class A {
	public static void main(String[] args) {
		Scanner stdIn = new Scanner(System.in);
		Random rand = new Random();
		
		System.out.println("ドローポーカー！");
		System.out.println("カードを配ります");
		
		int Pa = rand.nextInt(13) + 1;
		int Pb = rand.nextInt(13) + 1;
		int Pc = rand.nextInt(13) + 1;
		int Pd = rand.nextInt(13) + 1;
		int Pe = rand.nextInt(13) + 1;
		
		int Ca = rand.nextInt(13) + 1;
		int Cb = rand.nextInt(13) + 1;
		int Cc = rand.nextInt(13) + 1;
		int Cd = rand.nextInt(13) + 1;
		int Ce = rand.nextInt(13) + 1;
		
		int a;
		int n;
		int b;
		int t = 0;
		int tt = 0;
		System.out.print("何ターンカード交換しますか？:");
		do {
			n = stdIn.nextInt();
		} while (n < 0);
		int nn = n;
		if (n > 0)
		   System.out.println("カード交換タイム！");
		do {
			if (n == 0)
				break;
			System.out.println(" ");
			System.out.println("残りターン" + (n-1));
			System.out.println("敵のカード \n ? ? ? ? ?");
			System.out.println(" ");
			System.out.println("あなたのカード------------------------------------------------- \n カードの数字は()の右に書いてあります");
			System.out.println("（１）"+ Pa +"（２）"+ Pb +"（３）"+ Pc + "（４）" + Pd + "（５）"+ Pe);
			System.out.println(" ");
			System.out.println("どのカードを交換しますか？交換しない場合は０\n複数交換する場合は間を開けないで入力してください 例:123");
			a = stdIn.nextInt();
			if (a % 10 == 1 || a % 100 / 10 == 1 || a % 1000 / 100 == 1 || a % 10000 / 1000 == 1 || a / 10000 == 1)
				Pa = rand.nextInt(13) + 1;
			if (a % 10 == 2 || a % 100 / 10 == 2 || a % 1000 / 100 == 2 || a % 10000 / 1000 == 2 || a / 10000 == 2)
				Pb = rand.nextInt(13) + 1;
			if (a % 10 == 3 || a % 100 / 10 == 3 || a % 1000 / 100 == 3 || a % 10000 / 1000 == 3 || a / 10000 == 3)
				Pc = rand.nextInt(13) + 1;
			if (a % 10 == 4 || a % 100 / 10 == 4 || a % 1000 / 100 == 4 || a % 10000 / 1000 == 4 || a / 10000 == 4)
				Pd = rand.nextInt(13) + 1;
			if (a % 10 == 5 || a % 100 / 10 == 5 || a % 1000 / 100 == 5 || a % 10000 / 1000 == 5 || a / 10000 == 5)
				Pe = rand.nextInt(13) + 1;
			if (a == 0)
				break;
			
			n--;
		} while (n > 0);
		
		do {
			if (nn == 0)
				break;
			if (Ca != Cb && Ca != Cc && Ca != Cd && Ca != Ce)
				Ca = rand.nextInt(13) + 1;
			if (Ca != Cb && Cb != Cc && Cb != Cd && Cb != Ce)
				Cb = rand.nextInt(13) + 1;
			if (Cc != Cb && Ca != Cc && Cc != Cd && Cc != Ce)
				Cc = rand.nextInt(13) + 1;
			if (Cd != Cb && Cd != Cc && Ca != Cd && Cd != Ce)
				Cd = rand.nextInt(13) + 1;
			if (Ce != Cb && Ce != Cc && Ce != Cd && Ca != Ce)
				Ce = rand.nextInt(13) + 1;
			System.out.println("CPUがカードを交換しています");
			nn--;
		} while (nn > 0);
		System.out.println("いざ勝負！");
		System.out.println(" ");
		if (Pa > Pb) {
			b = Pa;
			Pa = Pb;
			Pb = b;
		}
		if (Pa > Pc) {
			b = Pa;
			Pa = Pc;
			Pc = b;
		}
		if (Pa > Pd) {
			b = Pa;
			Pa = Pd;
			Pd = b;
		}
		if (Pa > Pe) {
			b = Pa;
			Pa = Pe;
			Pe = b;
		}
		if (Pb > Pc) {
			b = Pb;
			Pb = Pc;
			Pc = b;
		}
		if (Pb > Pd) {
			b = Pb;
			Pb = Pd;
			Pd = b;
		}
		if (Pb > Pe) {
			b = Pb;
			Pb = Pe;
			Pe = b;
		}
		if (Pc > Pd) {
			b = Pc;
			Pc = Pd;
			Pd = b;
		}
		if (Pc > Pe) {
			b = Pc;
			Pc = Pe;
			Pe = b;
		}
		if (Pd > Pe) {
			b = Pd;
			Pd = Pe;
			Pe = b;
		}
		if (Ca > Cb) {
			b = Ca;
			Ca = Cb;
			Cb = b;
		}
		if (Ca > Cc) {
			b = Ca;
			Ca = Cc;
			Cc = b;
		}
		if (Ca > Cd) {
			b = Ca;
			Ca = Cd;
			Cd = b;
		}
		if (Ca > Ce) {
			b = Ca;
			Ca = Ce;
			Ce = b;
		}
		if (Cb > Cc) {
			b = Cb;
			Cb = Cc;
			Cc = b;
		}
		if (Cb > Cd) {
			b = Cb;
			Cb = Cd;
			Cd = b;
		}
		if (Cb > Ce) {
			b = Cb;
			Cb = Ce;
			Ce = b;
		}
		if (Cc > Cd) {
			b = Cc;
			Cc = Cd;
			Cd = b;
		}
		if (Cc > Ce) {
			b = Cc;
			Cc = Ce;
			Ce = b;
		}
		if (Cd > Ce) {
			b = Cd;
			Cd = Ce;
			Ce = b;
		}
		System.out.println("あなたのカード-------------------------------------------------");
		System.out.println("（１）"+ Pa +"（２）"+ Pb +"（３）"+ Pc + "（４）" + Pd + "（５）"+ Pe);
		if (Pa == Pb && Pb == Pc && Pc == Pd && Pd == Pe)
			t = t + 10000;
		if (Pa == Pb && Pb == Pc && Pc == Pd || Pb == Pc && Pc == Pd && Pd == Pe)
			t = t + 1000;
		if (Pa == Pb)
			t = t + 1;
		if (Pb == Pc)
			t = t + 1;
		if (Pc == Pd)
			t = t + 1;
		if (Pd == Pe)
			t = t + 1;
		if (Pa == Pb && Pb == Pc || Pb == Pc && Pc == Pd || Pc == Pd && Pd == Pe)
			t = t + 3;
		if (Pa == Pb && Pb == Pc && Pd == Pe || Pa == Pb && Pc == Pd && Pd == Pe)
			t = t + 54;
		if (Pe - Pd == 1 && Pd - Pc == 1 && Pc - Pb == 1 && Pb - Pa == 1)
			t = t + 50;
		if (t >= 10000)
			System.out.println("ファイブカード");
		else if (t >= 1000)
			System.out.println("フォーカード");
		else if (t == 50)
			System.out.println("ストレート");
		else if (t == 1)
			System.out.println("ワンペア");
		else if (t == 2)
			System.out.println("ツーペア");
		else if (t == 5)
			System.out.println("スリーカード");
		else if (t == 60)
			System.out.println("フルハウス");
		else if (t == 0)
			System.out.println("役なしの雑魚");
		System.out.println(" ");
		System.out.println("あいてのカード");
		System.out.println("（１）"+ Ca +"（２）"+ Cb +"（３）"+ Cc + "（４）" + Cd + "（５）"+ Ce);
		if (Ca == Cb && Cb == Cc && Cc == Cd && Cd == Ce)
			tt = tt + 10000;
		if (Ca == Cb && Cb == Cc && Cc == Cd || Cb == Cc && Cc == Cd && Cd == Ce)
			tt = tt + 1000;
		if (Ca == Cb)
			tt = tt + 1;
		if (Cb == Cc)
			tt = tt + 1;
		if (Cc == Cd)
			tt = tt + 1;
		if (Cd == Ce)
			tt = tt + 1;
		if (Ca == Cb && Cb == Cc || Cb == Cc && Cc == Cd || Cc == Cd && Cd == Ce)
			tt = tt + 3;
		if (Ca == Cb && Cb == Cc && Cd == Ce || Ca == Cb && Cc == Cd && Cd == Ce)
			tt = tt + 54;
		if (Ce - Cd == 1 && Cd - Cc == 1 && Cc - Cb == 1 && Cb - Ca == 1)
			tt = tt + 50;
		if (tt >= 10000)
			System.out.println("ファイブカード");
		else if (tt >= 1000)
			System.out.println("フォーカード");
		else if (tt == 50)
			System.out.println("ストレート");
		else if (tt == 1)
			System.out.println("ワンペア");
		else if (tt == 2)
			System.out.println("ツーペア");
		else if (tt == 5)
			System.out.println("スリーカード");
		else if (tt == 60)
			System.out.println("フルハウス");
		else if (tt == 0)
			System.out.println("役なしの雑魚");
		
		System.out.println(" ");
		
		if (t > tt)
			System.out.println("あなたの勝ち！");
		if (t < tt)
			System.out.println("あなたの負け！");
		else if (t == tt) {
			if (Pa == 1 && Pb == 1)
				Pa = 100;
			if (Ca == 1 && Cb == 1)
				Ca = 100;
			t = t + Pa + Pb + Pc + Pd + Pe;
			tt = tt + Ca + Cb + Cc + Cd + Ce;
			if (t > tt)
		    	System.out.println("あなたの勝ち！");
			if (t < tt)
				System.out.println("あなたの負け！");
			else if (t == tt)
				System.out.println("引き分け");
		}
	}
}