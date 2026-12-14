package advpractice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

record Employee(
        String employeeId,
        String name,
        String department,
        double salary,
        int experience,
        String status,
        List<String> skills,
        Map<String, Integer> projectHours
) {
}

public class EmployeeAnalysis {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("E101", "Alice", "Engineering", 95000, 6, "ACTIVE",
                        List.of("Java", "SQL", "Spring"),
                        Map.of("ERP", 80, "CRM", 60)),

                new Employee("E102", "Bob", "Engineering", 75000, 3, "ACTIVE",
                        List.of("Java", "Python", "Docker"),
                        Map.of("ERP", 50, "Cloud", 70)),

                new Employee("E103", "Charlie", "HR", 55000, 5, "ACTIVE",
                        List.of("Recruitment", "Communication", "Excel"),
                        Map.of("Hiring", 90, "Training", 40)),

                new Employee("E104", "David", "Engineering", 85000, 4, "ON_LEAVE",
                        List.of("Java", "AWS", "Docker"),
                        Map.of("Cloud", 100, "ERP", 30)),

                new Employee("E105", "Eva", "Finance", 70000, 7, "ACTIVE",
                        List.of("Excel", "Accounting", "SQL"),
                        Map.of("Audit", 120, "Budget", 50)),

                new Employee("E106", "Frank", "HR", 48000, 2, "ACTIVE",
                        List.of("Communication", "Excel"),
                        Map.of("Hiring", 60, "Training", 30)),

                new Employee("E107", "Grace", "Finance", 82000, 5, "ACTIVE",
                        List.of("Accounting", "SQL", "Python"),
                        Map.of("Audit", 80, "Tax", 90)),

                new Employee("E108", "Henry", "Engineering", 65000, 3, "INACTIVE",
                        List.of("Java", "Git", "Linux"),
                        Map.of("Cloud", 40, "CRM", 30)),

                new Employee("E109", "Ivy", "Marketing", 62000, 4, "ACTIVE",
                        List.of("SEO", "Content", "Analytics"),
                        Map.of("Campaign", 100, "Research", 60)),

                new Employee("E110", "Jack", "Marketing", 58000, 2, "ACTIVE",
                        List.of("SEO", "Communication"),
                        Map.of("Campaign", 70, "Research", 40)),

                new Employee("E111", "Kate", "Finance", 90000, 8, "ON_LEAVE",
                        List.of("Accounting", "Excel", "Tax"),
                        Map.of("Audit", 110, "Budget", 80)),

                new Employee("E112", "Leo", "HR", 60000, 4, "ACTIVE",
                        List.of("Recruitment", "Excel", "Analytics"),
                        Map.of("Hiring", 100, "Training", 70)),

                new Employee("E113", "Mia", "Marketing", 72000, 6, "ACTIVE",
                        List.of("SEO", "Content", "Social Media"),
                        Map.of("Campaign", 130, "Research", 80)),

                new Employee("E114", "Noah", "Engineering", 98000, 9, "ACTIVE",
                        List.of("Java", "Kubernetes", "AWS"),
                        Map.of("Cloud", 150, "ERP", 100)),

                new Employee("E115", "Olivia", "Finance", 68000, 3, "INACTIVE",
                        List.of("Excel", "Accounting", "SQL"),
                        Map.of("Audit", 50, "Tax", 40))
        );

        //Department Salary Analysis (Map<String, Double>)
        //- Consider employees with status = "ACTIVE".
        //- Group by department.
        //- Calculate average salary per department.
        //- Exclude departments with average salary below 60000.
        //- Sort by average salary descending, then department name ascending.
        //- Collect into a LinkedHashMap.
        Map<String, Double> map = employees.stream()
                .filter((emp) -> Objects.equals(emp.status(), "ACTIVE"))
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)))
                .entrySet().stream()
                .filter(data -> data.getValue() >= 60000)
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()
                        .thenComparing(Map.Entry.<String, Double>comparingByKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        Double::sum, LinkedHashMap::new));
        System.out.println(map);

        //Department Skill Matrix (Map<String, Set<String>>)
        //- Consider employees with experience >= 3 and status != "INACTIVE".
        //- Group by department.
        //- Flatten employee skills.
        //- Collect unique skills alphabetically into a TreeSet.
        //- Use TreeMap for the outer map.
        //- Exclude departments having fewer than 3 unique skills.
        Map<String, Set<String>> map2 = employees.stream()
                .filter(emp -> !Objects.equals(emp.status(), "INACTIVE")
                        && emp.experience() >= 3)
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Employee::department, TreeMap::new,
                                Collectors.flatMapping(emp ->
                                        emp.skills().stream(), Collectors.toCollection(TreeSet::new))),
                        t -> t.entrySet().stream()
                                .filter(m -> m.getValue().size() >= 3)
                                .collect(Collectors.toMap(
                                        Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a,
                                        TreeMap::new
                                ))));
        System.out.println(map2);

        //Employee Project Ranking (List<String>)
        //- Consider employees with status = "ACTIVE" or "ON_LEAVE".
        //- Group by employee and calculate total project hours.
        //- Exclude employees with fewer than 100 project hours.
        //- Sort by total project hours descending.
        //- If hours are equal, sort alphabetically by employee name.
        //- Select the top 3 employees.
        //- Collect into a mutable ArrayList.
        //- Reverse the list using Collections.reverse().
        List<String> lst = employees.stream()
                .filter(emp -> Objects.equals(emp.status(), "ACTIVE")
                        || Objects.equals(emp.status(), "ON_LEAVE"))
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Employee::name,
                                Collectors.flatMapping(emp -> emp.projectHours().values().stream(),
                                        Collectors.summingInt(Integer::intValue))),
                        data -> data.entrySet().stream()
                                .filter(m -> m.getValue() >= 100)
                                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.comparingByKey()))
                                .limit(3).map(Map.Entry::getKey)
                                .collect(Collectors.toCollection(ArrayList::new))));
        Collections.reverse(lst);
        System.out.println(lst);

        //Department Experience Ranking
        //Return LinkedHashMap<String, Double>.
        //- Consider only employees with status ACTIVE or ON_LEAVE.
        //- Group by department and calculate average experience.
        //- Exclude departments with average experience below 4.
        //- Sort by average experience descending, then department name ascending.
        //- Preserve the order using LinkedHashMap.
        Map<String, Double> map3 = employees.stream()
                .filter(emp -> Objects.equals(emp.status(), "ACTIVE")
                        || Objects.equals(emp.status(), "ON_LEAVE"))
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Employee::department,
                                Collectors.averagingDouble(Employee::experience)),
                        emp -> emp.entrySet().stream()
                                .filter(data -> data.getValue() >= 4)
                                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.<String, Double>comparingByKey()))
                                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                                        (a, b) -> a, LinkedHashMap::new))));
        System.out.println(map3);

        //Skill Popularity Analysis
        //Return Map<String, Long>.
        //- Consider employees with status ACTIVE.
        //- Flatten all employee skills.
        //- Count how many employees have each skill.
        //- Keep skills used by at least 2 employees.
        //- Sort by count descending, then skill name ascending.
        //- Collect into LinkedHashMap.
        Map<String, Long> map4 = employees.stream()
                .filter(emp -> Objects.equals(emp.status(), "ACTIVE"))
                .flatMap(emp -> emp.skills().stream().distinct())
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Function.identity(),
                                Collectors.counting()),
                        data -> data.entrySet().stream()
                                .filter(d -> d.getValue() >= 2)
                                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.<String, Long>comparingByKey()))
                                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                                        (a, b) -> a, LinkedHashMap::new))));
        System.out.println(map4);

        //Department Project Hours Ranking
        //Return List<String>.
        //- Consider employees with status ACTIVE or ON_LEAVE.
        //- Group by department and calculate total project hours.
        //- Exclude departments with total hours below 300.
        //- Sort by total hours descending, then department name ascending.
        //- Collect into a mutable ArrayList.
        //- Finally, reverse the list using Collections.reverse().
        List<String> lst2 = employees.stream()
                .filter(emp -> Objects.equals(emp.status(), "ACTIVE")
                        || Objects.equals(emp.status(), "ON_LEAVE"))
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Employee::department,
                                Collectors.flatMapping(p -> p.projectHours().values().stream(),
                                        Collectors.summingInt(Integer::intValue))),
                        data -> data.entrySet().stream()
                                .filter(d -> d.getValue() >= 300)
                                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.<String, Integer>comparingByKey()))
                                .map(Map.Entry::getKey)
                                .collect(Collectors.toCollection(ArrayList::new))));
        Collections.reverse(lst2);
        System.out.println(lst2);

    }
}

/*
output:
{Engineering=89333.33333333333, Finance=76000.0, Marketing=64000.0}
{Engineering=[AWS, Docker, Java, Kubernetes, Python, SQL, Spring], Finance=[Accounting, Excel, Python, SQL, Tax], HR=[Analytics, Communication, Excel, Recruitment], Marketing=[Analytics, Content, SEO, Social Media]}
[Kate, Mia, Noah]
{Finance=6.666666666666667, Engineering=5.5, Marketing=4.0}
{Excel=4, Communication=3, Java=3, SEO=3, SQL=3, Accounting=2, Analytics=2, Content=2, Python=2, Recruitment=2}
[HR, Marketing, Finance, Engineering]
 */