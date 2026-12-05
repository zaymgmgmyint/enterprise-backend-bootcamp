package lambda;

public class WhyLambdaDemo {

    static void main() {

        // Step 1: a class
        DiscountRule step1 = new FiftyOff();
        System.out.println("Step1: " + step1.apply(500));

        // Step 2: keep the input and the body, add an arrow
        DiscountRule step2 = (int price) -> { return price - 50; };
        System.out.println("Step2: " + step2.apply(500));

        // Step 3: remove the type, java reads it from the interface
        DiscountRule step3 = (price) -> { return price - 50; };
        System.out.println("Step3: " + step3.apply(500));

        // Step 4: one input, one line: no (), no {}, no return
        DiscountRule step4 = price -> price - 50;
        System.out.println("Step4: " + step4.apply(500));

    }
}
