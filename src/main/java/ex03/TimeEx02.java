package ex03;

import java.time.LocalDateTime;

public class TimeEx02 {
    public static void main(String[] args) {
        // 1. 로컬 데이트 타임 (벽시계 - 문자열로 박힌 시계)
        LocalDateTime now1 = LocalDateTime.now();
//        System.out.println(now1.getYear());
//        System.out.println(now1.getMonth());
//        System.out.println(now1.getDayOfMonth());
//        System.out.println(now1.getHour());
//        System.out.println(now1.getMinute());
//        System.out.println(now1.getSecond());

        // 시간더하기!! 날짜더하기
        System.out.println(now1);
        System.out.println(now1.plusMonths(3));
        System.out.println(now1);
        System.out.println(now1.plusHours(20));
    }
}
