package alvitogamestore.sc.data;

public record Dog() implements SayHello {
    @Override
    public String hello() {
        return "hello dog";
    }
}
