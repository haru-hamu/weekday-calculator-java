import java.util.Scanner;

/**
 * 年月日（西暦・昭和・平成・令和）を入れると曜日を答える。
 *
 * 曜日の計算はツェラーの公式。前に自分で書いた original/曜日算出演算.java と同じ式で、
 * 入力のチェックと和暦の境目（改元の日）を足し、計算と入出力を分けた。
 */
public class WeekdayCalculator {

    /** 元号：名前・元年の1月1日の前年（西暦＝元号の年＋この値）・始まりの日・終わりの日 */
    enum Era {
        SHOWA("昭和", 1925, 19261225, 19890107),
        HEISEI("平成", 1988, 19890108, 20190430),
        REIWA("令和", 2018, 20190501, Integer.MAX_VALUE);

        final String label;
        final int offset;
        final int firstDay; // yyyymmdd
        final int lastDay;  // yyyymmdd

        Era(String label, int offset, int firstDay, int lastDay) {
            this.label = label;
            this.offset = offset;
            this.firstDay = firstDay;
            this.lastDay = lastDay;
        }
    }

    static final String[] WEEKDAYS = {"土", "日", "月", "火", "水", "木", "金"}; // ツェラーの公式の答え 0〜6 の順

    /** グレゴリオ暦が始まった日。これより前は計算しない */
    static final int GREGORIAN_START = 15821015;

    // ─────────────── 計算 ───────────────

    /**
     * ツェラーの公式。0＝土曜 … 6＝金曜。
     * 1月・2月は前の年の13月・14月として計算する（うるう日を年の最後に回すため）。
     */
    static int zeller(int year, int month, int day) {
        if (month <= 2) {
            month += 12;
            year -= 1;
        }
        int k = year % 100; // 西暦の下2桁
        int j = year / 100; // 西暦の上2桁
        int h = day + (13 * (month + 1)) / 5 + k + k / 4 + j / 4 - 2 * j;
        return Math.floorMod(h, 7); // 負になっても 0〜6 に収める
    }

    static String weekdayOf(int year, int month, int day) {
        return WEEKDAYS[zeller(year, month, day)];
    }

    static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    static int daysInMonth(int year, int month) {
        switch (month) {
            case 2:
                return isLeapYear(year) ? 29 : 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }

    /** 和暦の年 → 西暦の年 */
    static int toSeireki(Era era, int eraYear) {
        return eraYear + era.offset;
    }

    /** 西暦の日付 → 「令和8年」のような和暦。昭和より前は null */
    static String toWareki(int year, int month, int day) {
        int ymd = year * 10000 + month * 100 + day;
        for (Era era : Era.values()) {
            if (ymd >= era.firstDay && ymd <= era.lastDay) {
                int eraYear = year - era.offset;
                return era.label + (eraYear == 1 ? "元" : String.valueOf(eraYear)) + "年";
            }
        }
        return null;
    }

    /**
     * 日付が正しいかを調べる。正しければ null、だめならその理由を返す。
     * era が null なら西暦で入力されたもの。
     */
    static String validate(Era era, int year, int month, int day) {
        if (month < 1 || month > 12) return "月は1〜12で入れてください";
        if (day < 1 || day > daysInMonth(year, month)) {
            return year + "年" + month + "月は" + daysInMonth(year, month) + "日までです";
        }
        int ymd = year * 10000 + month * 100 + day;
        if (ymd < GREGORIAN_START) return "1582年10月15日（グレゴリオ暦の始まり）より前は計算できません";
        if (era != null && (ymd < era.firstDay || ymd > era.lastDay)) {
            return "その日付は" + era.label + "ではありません（"
                    + era.label + "は " + format(era.firstDay) + " 〜 "
                    + (era.lastDay == Integer.MAX_VALUE ? "" : format(era.lastDay)) + "）";
        }
        return null;
    }

    private static String format(int ymd) {
        return (ymd / 10000) + "/" + (ymd / 100 % 100) + "/" + (ymd % 100);
    }

    // ─────────────── 入出力 ───────────────

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("年の入れ方を選んでください：0＝西暦　1＝昭和　2＝平成　3＝令和");
        int kind = readInt(in, 0, 3);
        Era era = kind == 0 ? null : Era.values()[kind - 1];

        System.out.println((era == null ? "西暦" : era.label) + "何年ですか？");
        int inputYear = readInt(in, 1, 9999);
        int year = era == null ? inputYear : toSeireki(era, inputYear);

        System.out.println("何月ですか？");
        int month = readInt(in, 1, 12);
        System.out.println("何日ですか？");
        int day = readInt(in, 1, 31);

        String error = validate(era, year, month, day);
        if (error != null) {
            System.out.println(error);
            return;
        }

        String wareki = toWareki(year, month, day);
        System.out.println(year + "年" + month + "月" + day + "日"
                + (wareki == null ? "" : "（" + wareki + "）")
                + "は" + weekdayOf(year, month, day) + "曜日です");
    }

    /** min〜max の整数が入るまで聞き直す */
    private static int readInt(Scanner in, int min, int max) {
        while (true) {
            if (in.hasNextInt()) {
                int v = in.nextInt();
                if (v >= min && v <= max) return v;
            } else if (in.hasNext()) {
                in.next();
            } else {
                System.exit(1); // 入力が終わった
            }
            System.out.println(min + "〜" + max + "の数字で入れてください");
        }
    }
}
