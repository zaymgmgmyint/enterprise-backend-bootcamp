package lambda;

public class WhyLambdaDemo {

    static void main() {

        // step 1: a class
        DiscountRule step1 = new FiftyOff();

        // step 2: keep the input and the body, add an arrow
        DiscountRule step2 = (int price) -> { return price - 50; };

        // step 3: remove the type, java reads it from the interface
        DiscountRule step3 = (price) -> { return price - 50; };

        // step 4: one input, one line: no (), no  {}, no return
        DiscountRule step4 = price -> price - 50;


        System.out.println("Step1: " + step1.apply( 400));
        System.out.println("Step2: " + step2.apply(400));
        System.out.println("Step3: " + step2.apply(400));
        System.out.println("Step4: " + step2.apply(400));
    }
}
