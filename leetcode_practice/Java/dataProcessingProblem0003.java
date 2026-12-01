import java.util.*;
import java.util.stream.*;

// Data Processing 练习 3：活跃用户 + 最近交易日期
// 运行：在这个文件夹打开终端，输入  java Solution.java
//
// 每行格式：[id, user, amount, date(dd-mm-yyyy), status]
// 要求：
//   1. 只统计 status 为 COMPLETED 的交易
//   2. 对每个 user 统计：交易笔数 count、最近一次交易日期 latest（保持原格式 dd-mm-yyyy）
//   3. 只保留 count >= minCount 的 user
//   4. 排序：latest 降序（最近的在前）；latest 相同按 user 名字升序
//   5. 返回每项 [user, count, latest]


public class Solution {
    public static void main(String[] args) {
        List<List<String>> records = List.of(
            List.of("t1",  "alice", "120", "15-03-2024", "COMPLETED"),
            List.of("t2",  "bob",   "40",  "02-01-2024", "COMPLETED"),
            List.of("t3",  "alice", "75",  "20-03-2024", "COMPLETED"),
            List.of("t4",  "dave",  "300", "01-12-2023", "COMPLETED"),
            List.of("t5",  "erin",  "75",  "15-03-2024", "COMPLETED"),
            List.of("t6",  "bob",   "120", "09-02-2024", "COMPLETED"),
            List.of("t7",  "erin",  "125", "21-07-2024", "FAILED"),
            List.of("t8",  "dave",  "50",  "02-01-2025", "COMPLETED"),
            List.of("t9",  "alice", "40",  "30-11-2023", "COMPLETED"),
            List.of("t10", "frank", "90",  "05-05-2024", "COMPLETED"),
            List.of("t11", "bob",   "60",  "09-02-2024", "COMPLETED"),
            List.of("t12", "gina",  "80",  "09-02-2024", "COMPLETED"),
            List.of("t13", "gina",  "20",  "01-01-2024", "COMPLETED")
        );

        check(String.valueOf(activeUsers(records, 2)),
              "[[dave, 2, 02-01-2025], [alice, 3, 20-03-2024], [bob, 3, 09-02-2024], [gina, 2, 09-02-2024]]");
        check(String.valueOf(activeUsers(records, 3)),
              "[[alice, 3, 20-03-2024], [bob, 3, 09-02-2024]]");
    }

    static void check(String actual, String expected) {
        System.out.println((actual.equals(expected) ? "PASS  " : "FAIL  ") + actual
            + (actual.equals(expected) ? "" : "\n      expected: " + expected));
    }

    // ===== 在下面写你的代码 =====

    // 修复 1：Stats 放进 Solution 里面，作为 static 内部类
    static class Stats {
        int count;
        String latest;

        public Stats(int count, String latest){
            this.count = count;
            this.latest = latest;
        }
    }

    
    public static List<List<String>> activeUsers(List<List<String>> records, int minCount) {
        List<List<String>> filteredRecord= records.stream()
            .filter(r -> (r.get(4).equals("COMPLETED")))
            .collect(Collectors.toList());

        Map<String, Stats> map = new HashMap<>();

        for (List<String> lst : filteredRecord) {
            String user = lst.get(1), date = lst.get(3);
            Stats s = map.get(user);                          // 简化：只查一次 map
            if (s == null) {
                map.put(user, new Stats(1, date));
            } else {
                s.count++;
                if (timeToInt(date) > timeToInt(s.latest)) s.latest = date;
            }
        }

        return map.entrySet().stream()
            .filter(r -> r.getValue().count >= minCount)
            .map(r -> List.of(r.getKey(), String.valueOf(r.getValue().count), r.getValue().latest))  // 简化：List.of
            .sorted(Solution::compareRecord)
            .collect(Collectors.toList());
    }

    public static int compareRecord(List<String> rec1, List<String> rec2) {
        int c = Integer.compare(timeToInt(rec2.get(2)), timeToInt(rec1.get(2)));   // 日期降序
        if (c != 0) return c;
        return rec1.get(0).compareTo(rec2.get(0));                                  // 名字升序
    }

    public static int timeToInt(String date){
        String[] arr = date.split("-");
        return 10000*Integer.parseInt(arr[2]) + 100*Integer.parseInt(arr[1]) + Integer.parseInt(arr[0]);
    }

}
