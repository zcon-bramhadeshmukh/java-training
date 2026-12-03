
import java.util.Optional;

public class ExOptional {

    public static void main(String[] args) {
        String str = "Hello";
        Optional<String> opt = Optional.of(str);
        //of() - returns an Optional with the specified present non-null value
        System.out.println("Optional.of(): " + opt);

        //ofNullable() - returns an Optional describing the specified value if non-null, otherwise returns an EMPTY Optional
        System.out.println("Optional.ofNullable(): " + Optional.ofNullable(str));

        //em    pty() - returns an EMPTY Optional instance
        System.out.println("Optional.empty(): " + Optional.empty());

        //isPresent() - returns true if there is a value present otherwise false
        System.out.println("Optional.isPresent(): " + opt.isPresent());

        //ifPresent() - if a value is present invoke the specified consumer with the value otherwise do nothing
        opt.ifPresent(s -> System.out.println("Optional.ifPresent(): " + s));

        //get() - if a value is present returns the value, otherwise throws NoSuchElementException
        System.out.println("Optional.get(): " + opt.get());

        //orElse() - returns the value if present, otherwise returns other
        System.out.println("Optional.orElse(): " + opt.orElse("Default Value"));

        //orElseGet() - returns the value if present, otherwise invokes other and returns the result of that invocation
        System.out.println("Optional.orElseGet(): " + opt.orElseGet(() -> "Default Value"));
    }
}

/*
output:
Optional.of(): Optional[Hello]
Optional.ofNullable(): Optional[Hello]
Optional.empty(): Optional.empty
Optional.isPresent(): true
Optional.ifPresent(): Hello
Optional.get(): Hello
Optional.orElse(): Hello
Optional.orElseGet(): Hello
 */
