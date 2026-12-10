package practice;

import java.util.*;
import java.util.stream.Collectors;

record LogEntry(String service, String endpoint, int statusCode, long latencyMs, List<String> tags) {
}


public class ServerLog {
    public static void main(String[] args) {
        List<LogEntry> logs = List.of(
                new LogEntry("auth", "/login", 200, 45L, List.of("cache-hit", "jwt")),
                new LogEntry("billing", "/pay", 500, 320L, List.of("retry", "timeout")),
                new LogEntry("search", "/query", 200, 180L, List.of("cache-miss", "index")),
                new LogEntry("auth", "/login", 502, 210L, List.of("retry", "jwt")),
                new LogEntry("billing", "/refund", 400, 150L, List.of("validation", "retry")),
                new LogEntry("search", "/query", 503, 410L, List.of("timeout", "circuit-open")),
                new LogEntry("auth", "/register", 404, 130L, List.of("validation", "cache-miss")),
                new LogEntry("billing", "/pay", 200, 95L, List.of("cache-hit", "payment")),
                new LogEntry("search", "/suggest", 200, 260L, List.of("index", "cache-miss")),
                new LogEntry("auth", "/login", 200, 85L, List.of("cache-hit", "jwt")),
                new LogEntry("billing", "/refund", 502, 280L, List.of("retry", "timeout")),
                new LogEntry("search", "/query", 429, 190L, List.of("rate-limit", "cache-miss"))
        );

        // 1. LinkedHashSet<String> of tags from statusCode >= 500 logs
        LinkedHashSet<String> str =
                logs.stream().filter((log) -> log.statusCode() >= 500)
                        .flatMap(logEntry -> logEntry.tags().stream())
                        .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(str);

        // 2. Map<String, Double> of average latencyMs per service for logs with latencyMs > 100
        System.out.println("\n" + logs.stream().filter((log) -> log.latencyMs() > 100)
                .collect(Collectors.groupingBy(LogEntry::service,
                        Collectors.averagingLong(LogEntry::latencyMs))));

        // 3. List<String> of 2 endpoints with lowest total latencyMs, then reversed via Collections.reverse(...)
        Map<String, Long> map = logs.stream().collect(
                Collectors.groupingBy(LogEntry::endpoint, Collectors.summingLong(
                        LogEntry::latencyMs)));
        List<String> lst = map.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue())
                .limit(2)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));
        Collections.reverse(lst);
        System.out.println("\n" + lst);

//        1. Nested Service & Status Analysis (Map<String, Map<Integer, Long>>)
//        - Filter logs where latencyMs > 100 or statusCode >= 500.
//                - Group by service, then group by statusCode.
//                - Count the number of logs for each status code within each service.
//        - Collect the result into a TreeMap for the outer map and a LinkedHashMap for the inner maps.
        Map<String, Map<Integer, Long>> map2 = logs.stream()
                .filter(logEntry -> logEntry.latencyMs() > 100 || logEntry.statusCode() >= 500)
                .collect(Collectors.groupingBy(LogEntry::service,
                        TreeMap::new,
                        Collectors.groupingBy(LogEntry::statusCode,
                                LinkedHashMap::new,
                                Collectors.counting())));
        System.out.println("\n" + map2);

//        2. Most Frequent Error Tags (Map<String, Long>)
//        - Consider only logs where statusCode >= 400.
//                - Flatten all tags.
//        - Count the frequency of each tag.
//                - Keep only tags appearing at least twice.
//        - Sort by frequency descending, then alphabetically by tag ascending.
//        - Collect into a LinkedHashMap preserving the sorted order.
        Map<String, Long> map3 = logs.stream().filter((log) -> log.statusCode() >= 400)
                .flatMap((log) -> log.tags().stream())
                .collect(Collectors.groupingBy((t) -> t,
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet().stream()
                .filter((log) -> log.getValue() >= 2)
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.<String, Long>comparingByKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (lg1, lg2) -> lg1, LinkedHashMap::new));
        System.out.println("\n" + map3);

//        /3. Service Latency Ranking (List<String>)
//                - Consider only logs where statusCode < 500.
//                - Group by service and calculate the total latency per service.
//                - Sort services by total latency descending.
//                - If two services have equal total latency, sort alphabetically by service name.
//        - Select the top 2 services.
//                - Collect their names into a mutable ArrayList.
//        - Reverse the list using Collections.reverse(...).
        Map<String, Long> map4 = logs.stream()
                .filter((log -> log.statusCode() < 500))
                .collect(Collectors.groupingBy(LogEntry::service,
                        Collectors.summingLong(LogEntry::latencyMs)));
        List<String> lst2 = map4.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.<String, Long>comparingByKey()))
                .limit(2)
                .map((log) -> log.getKey())
                .collect(Collectors.toCollection(ArrayList::new));
        Collections.reverse(lst2);
        System.out.println("\n" + lst2);


    }
}

/*
output:
[retry, timeout, jwt, circuit-open]

{search=260.0, auth=170.0, billing=250.0}

[/suggest, /register]

{auth={502=1, 404=1}, billing={500=1, 400=1, 502=1}, search={200=2, 503=1, 429=1}}

{retry=4, timeout=3, cache-miss=2, validation=2}

[auth, search]
 */
