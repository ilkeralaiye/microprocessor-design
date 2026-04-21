package ALU;

import ALU.CarryLookAheadAdderPackage.CarryLookaheadAdder;

public class ArithmeticLogicUnit {

    public static ALUResult operation(int[] num1, int[] num2, int cmd) {

        switch (cmd) {
            case 0b0000 -> { // ADD
                return add(num1, num2, 0);
            }
            case 0b0001 -> { // SUB
                return add(num1, not(num2), 1);
            }
            case 0b0010 -> { // AND
                return and(num1, num2);
            }
            case 0b0011 -> { // OR
                return or(num1, num2);
            }
            default -> {
                throw new IllegalArgumentException("Invalid cmd: " + cmd);
            }
        }
    }

    private static ALUResult add(int[] num1, int[] num2, int c_in) {

        int[] sum = CarryLookaheadAdder.CarryLookaheadAdder32Bit(num1, num2, c_in).sum();

        int c_out = 0;

        return checkFlags(num1, num2, sum, c_out, true);
    }

    private static ALUResult or(int[] num1, int[] num2) {
        int[] result = new int[num1.length];
        for (int i = 0; i < num1.length; i++) {
            result[i] = num1[i] | num2[i];
        }
        return checkFlags(num1, num2, result, 0, false);
    }

    private static ALUResult and(int[] num1, int[] num2) {
        int[] result = new int[num1.length];
        for (int i = 0; i < num1.length; i++) {
            result[i] = num1[i] & num2[i];
        }
        return checkFlags(num1, num2, result, 0, false);
    }

    private static int[] not(int[] num) {
        int[] result = new int[num.length];
        for (int i = 0; i < num.length; i++) {
            result[i] = num[i] ^ 1;
        }
        return result;
    }

    private static ALUResult checkFlags(int[] a, int[] b, int[] result, int carryOut, boolean isArithmetic) {

        int zero = 1;
        for (int i = 0; i < 32; i++) {
            if (result[i] == 1) {
                zero = 0;
                break;
            }
        }

        int negative = result[31];

        int carry = isArithmetic ? carryOut : 0;

        int overflow = 0;
        if (isArithmetic) {
            int signA = a[31];
            int signB = b[31];
            int signResult = result[31];

            if ((signA == signB) && (signA != signResult)) {
                overflow = 1;
            }
        }

        return new ALUResult(result, overflow, carry, negative, zero);
    }
}

