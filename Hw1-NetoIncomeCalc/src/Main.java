import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double neto;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter bruto income: ");

        double bruto = scanner.nextInt();
        neto = bruto;

        //pension
        neto -= bruto * 0.06;

        //leomi & briut
        neto -= (Math.min(bruto, 7703) * 0.0427);
        neto -= ((Math.min(bruto, 51910) - Math.min(bruto, 7703)) * 0.1217);

        //keren hishtalmut
        neto -= Math.min((bruto * 0.025), 392.8); //can't be over 392.8 a month

        //mas hachnasa
        neto -= (Math.min(7010, bruto) * 0.1);
        neto -= ((Math.min(bruto, 10060) - Math.min(bruto, 7011)) * 0.14);
        neto -= ((Math.min(bruto, 19000) - Math.min(bruto, 10061)) * 0.2);
        neto -= ((Math.min(bruto, 25100) - Math.min(bruto, 19001)) * 0.31);
        neto -= ((Math.min(bruto, 46690) - Math.min(bruto, 25101)) * 0.35);
        neto -= ((Math.min(bruto, 60130) - Math.min(bruto, 46691)) * 0.47);
        neto -= (Math.abs(Math.min((60131-bruto),0))) * 0.5;

        System.out.println("Neto income: " + neto);
        //testing github commit

    }
}