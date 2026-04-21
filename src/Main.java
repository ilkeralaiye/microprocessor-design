import ALU.ALUResult;
import ALU.ArithmeticLogicUnit;
import ALU.CarryLookAheadAdderPackage.CarryLookaheadAdder;

import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int[] firstNum;
        int[] secondNum;

        int opcode = 0b0000;
        for (int i=0;i<4;i++) {

            firstNum = generateRandom32BitArray();
            secondNum = generateRandom32BitArray();

            ALUResult returnedValue = ArithmeticLogicUnit.operation(firstNum, secondNum, opcode);
            int[] result = returnedValue.result();

            int overflow = returnedValue.overflow();
            int carry = returnedValue.carry();
            int negative = returnedValue.negative();
            int zero = returnedValue.zero();

            String title = String.format("OP: %-4s [Code: %d]", getOperationName(opcode).toUpperCase(), opcode);
            String flagStr = String.format("[C:%d] [V:%d] [N:%d] [Z:%d]", carry, overflow, negative, zero);

            System.out.println("┌────────────────────────────────────────────────────────────────────────┐");
            System.out.printf("│ %-70s │%n", title);
            System.out.println("├───────────────────────────────────────────────────┬────────────────────┤");

            System.out.printf("│ NUM 1 : %-41s │ DEC: %13d │%n", formatBits(firstNum), bitsToInt(firstNum));
            System.out.printf("│ NUM 2 : %-41s │ DEC: %13d │%n", formatBits(secondNum), bitsToInt(secondNum));

            System.out.println("├───────────────────────────────────────────────────┼────────────────────┤");

            System.out.printf("│ RESULT: %-41s │ DEC: %13d │%n", formatBits(result), bitsToInt(result));

            System.out.println("├───────────────────────────────────────────────────┴────────────────────┤");

            System.out.printf("│ FLAGS : %-62s │%n", flagStr);
            System.out.println("└────────────────────────────────────────────────────────────────────────┘");

            opcode += 1;

        }


    }

    private static String formatBits(int[] bits) {
        StringBuilder sb = new StringBuilder();
        for (int i = bits.length - 1; i >= 0; i--) {
            sb.append(bits[i]);

            if (i % 4 == 0 && i != 0) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    private static int bitsToInt(int[] bits) {
        int value = 0;

        for (int i = bits.length - 1; i >= 0; i--) {
            value = (value << 1) | (bits[i] & 1);
        }
        return value;
    }

    private static String getOperationName(int opcode) {
        return switch (opcode) {
            case 0 -> "ADD ";
            case 1 -> "SUB ";
            case 2 -> "AND ";
            case 3 -> "OR ";
            default -> "error";
        };
    }

    private static int[] generateRandom32BitArray() {
        int[] arr = new int[32];
        for(int i = 0; i < 32; i++) arr[i] = Math.random() > 0.5 ? 1 : 0;
        return arr;
    }
}