package ax.ha.pp2.cafe.model;

/** Formaterar belopp i cent som euro med decimalkomma, t.ex. 1250 som "12,50". */
public final class Money {
    private Money() {
    }

    public static String format(long cents) {
        String sign = cents < 0 ? "-" : "";
        long abs = Math.abs(cents);
        return sign + abs / 100 + "," + String.format("%02d", abs % 100);
    }
}
