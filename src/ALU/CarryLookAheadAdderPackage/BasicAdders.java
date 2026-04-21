package ALU.CarryLookAheadAdderPackage;

public class BasicAdders {

    // A + B = S with Carry Out
    private static OneBitAdderResult halfAdder(int a, int b) {
        return new OneBitAdderResult(a ^ b, a & b);
    }

    // A + B + C_in = S with Carry Out
    public static OneBitAdderResult fullAdder(int a, int b, int c_in) {

        OneBitAdderResult firstHalfAdder = halfAdder(a, b);
        OneBitAdderResult secondHalfAdder = halfAdder(firstHalfAdder.sum(), c_in);

        return new OneBitAdderResult(
                secondHalfAdder.sum(), // Sum
                firstHalfAdder.c_out() | secondHalfAdder.c_out() // C_out
        );

    }

}
