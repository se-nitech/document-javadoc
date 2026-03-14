/**
 * Main.java
 *
 * コマンドライン引数を受け取り，計算を実行するメインクラス
 */
public class Main {

    /**
     * メイン関数
     *
     * @param args コマンドライン引数
     */
    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Usage: java Main <int> <int> <add|mult>");
            return;
        }

        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        String c = args[2];

        int result = mycompute(a, b, c);
        System.out.println(result);

        AddOrMult instance = new AddOrMult(Compute::myadd, Compute::mymult);
        Integer result2 = instance.process(a, b, c);
        System.out.println(result2);
    }

    /**
     * aとbの和もしくは積を計算する
     *
     * @param arg1 1つ目の引数
     * @param arg2 2つ目の引数
     * @param arg3 "add"または"mult"
     * @return arg1 + arg2 または arg1 * arg2
     */
    public static int mycompute(int arg1, int arg2, String arg3) {
        if ("add".equals(arg3))
            return Compute.myadd(arg1, arg2);
        if ("mult".equals(arg3))
            return Compute.mymult(arg1, arg2);
        return 0;
    }
}
