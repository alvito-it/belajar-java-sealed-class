package alvitogamestore.sc.data;

public record Human() implements SayHello {
    @Override
    public String hello() {
        return "hello human";
    }
}
