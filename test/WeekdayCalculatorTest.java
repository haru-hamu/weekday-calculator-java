import java.time.LocalDate;

/**
 * WeekdayCalculator を Java 標準の暦（java.time）と比べるテスト。外部ライブラリは使わない。
 * 実行：README の「テスト」を見る。
 */
public class WeekdayCalculatorTest {

    static int failures = 0;

    static void check(boolean ok, String message) {
        if (!ok) {
            failures++;
            if (failures <= 10) System.out.println("FAIL " + message);
        }
    }

    public static void main(String[] args) {
        // 1. グレゴリオ暦の始まりから2400年末まで、全日付の曜日を java.time と比べる
        String[] names = {"月", "火", "水", "木", "金", "土", "日"}; // DayOfWeek の順
        int days = 0;
        for (LocalDate d = LocalDate.of(1582, 10, 15); !d.isAfter(LocalDate.of(2400, 12, 31)); d = d.plusDays(1)) {
            days++;
            String expected = names[d.getDayOfWeek().getValue() - 1];
            String actual = WeekdayCalculator.weekdayOf(d.getYear(), d.getMonthValue(), d.getDayOfMonth());
            check(expected.equals(actual), d + " 期待 " + expected + " 実際 " + actual);
            check(WeekdayCalculator.validate(null, d.getYear(), d.getMonthValue(), d.getDayOfMonth()) == null,
                    d + " が正しい日付なのに弾かれた");
        }
        System.out.println("全日付の曜日：" + days + "日を照合");

        // 2. 和暦 → 西暦と、改元の境目
        WeekdayCalculator.Era showa = WeekdayCalculator.Era.SHOWA;
        WeekdayCalculator.Era heisei = WeekdayCalculator.Era.HEISEI;
        WeekdayCalculator.Era reiwa = WeekdayCalculator.Era.REIWA;
        check(WeekdayCalculator.toSeireki(showa, 64) == 1989, "昭和64年＝1989年");
        check(WeekdayCalculator.toSeireki(heisei, 12) == 2000, "平成12年＝2000年");
        check(WeekdayCalculator.toSeireki(reiwa, 8) == 2026, "令和8年＝2026年");
        check(WeekdayCalculator.validate(showa, 1989, 1, 7) == null, "昭和64年1月7日はある");
        check(WeekdayCalculator.validate(showa, 1989, 1, 8) != null, "昭和64年1月8日は無い（平成元年）");
        check(WeekdayCalculator.validate(heisei, 1989, 1, 7) != null, "平成元年1月7日は無い（昭和）");
        check(WeekdayCalculator.validate(heisei, 2019, 4, 30) == null, "平成31年4月30日はある");
        check(WeekdayCalculator.validate(heisei, 2019, 5, 1) != null, "平成31年5月1日は無い（令和元年）");
        check(WeekdayCalculator.validate(reiwa, 2019, 4, 30) != null, "令和元年4月30日は無い（平成）");
        check(WeekdayCalculator.validate(showa, 1926, 12, 24) != null, "昭和元年12月24日は無い（大正）");
        check("令和元年".equals(WeekdayCalculator.toWareki(2019, 5, 1)), "2019/5/1＝令和元年");
        check("平成31年".equals(WeekdayCalculator.toWareki(2019, 4, 30)), "2019/4/30＝平成31年");
        check(WeekdayCalculator.toWareki(1926, 12, 24) == null, "大正は和暦を出さない");

        // 3. ありえない日付を弾く
        check(WeekdayCalculator.validate(null, 2026, 2, 29) != null, "2026/2/29（うるう年でない）");
        check(WeekdayCalculator.validate(null, 2028, 2, 29) == null, "2028/2/29（うるう年）");
        check(WeekdayCalculator.validate(null, 1900, 2, 29) != null, "1900/2/29（100で割れる年はうるう年でない）");
        check(WeekdayCalculator.validate(null, 2000, 2, 29) == null, "2000/2/29（400で割れる年はうるう年）");
        check(WeekdayCalculator.validate(null, 2026, 4, 31) != null, "4/31");
        check(WeekdayCalculator.validate(null, 1582, 10, 14) != null, "グレゴリオ暦の前");

        System.out.println(failures == 0 ? "すべて合格" : failures + " 件不合格");
        System.exit(failures == 0 ? 0 : 1);
    }
}
