public class GreetingImpl implements Greeting{

    @Override
    public String greet(String name) {

        if(null==name || name.isEmpty())
            throw new IllegalArgumentException();
        return "Hello " + name;
    }

}
