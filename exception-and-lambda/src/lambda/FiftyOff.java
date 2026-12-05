package lambda;

public class FiftyOff implements DiscountRule{

    @Override
    public int apply(int price) {
        return price - 50;
    }
}
