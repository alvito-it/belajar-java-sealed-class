package alvitogamestore.sc.data;

public record Cat() implements SayHello {
    @Override
    public String hello() {
        return "hello cat";
    }
}
