package ALU.CarryLookAheadAdderPackage;

import static ALU.CarryLookAheadAdderPackage.BasicAdders.fullAdder;
import static ALU.CarryLookAheadAdderPackage.LookAheadCarryUnit.calculateCarries;
import static ALU.CarryLookAheadAdderPackage.LookAheadCarryUnit.computeLookaheadCarries;

public class CarryLookaheadAdder {

    // |-----|-----|-----|-----|-----|-----|-----| Functions can executed with 4 bit input |-----|-----|-----|-----|-----|-----|-----|

    private static CarryLookAheadResult CarryLookaheadAdder4Bit(int[] a, int[] b, int c_in) {

        AuxiliarySignalsCarryAdder auxiliaryValues = computeLookaheadCarries(a, b, c_in);
        int[] carryBits = auxiliaryValues.carryBits();

        int[] result = {
                fullAdder(a[0], b[0], c_in).sum(),
                fullAdder(a[1], b[1], carryBits[0]).sum(),
                fullAdder(a[2], b[2], carryBits[1]).sum(),
                fullAdder(a[3], b[3], carryBits[2]).sum(),
        };

        return new CarryLookAheadResult(result, auxiliaryValues.group_generate(), auxiliaryValues.group_propagate());

    }

    // |-----|-----|-----|-----|-----|-----|-----| Functions can executed with 16 bit input |-----|-----|-----|-----|-----|-----|-----|

    private static CarryLookAheadResult CarryLookaheadAdder16Bit(int[] a, int[] b, int c_in) {

        int[] sum = new int[16];
        int[] generateValues = new int[4];
        int[] propagateValues = new int[4];

        for (int i = 0; i < 4; i++) {
            int[] a_block = java.util.Arrays.copyOfRange(a, i * 4, i * 4 + 4);
            int[] b_block = java.util.Arrays.copyOfRange(b, i * 4, i * 4 + 4);

            AuxiliarySignalsCarryAdder aux = computeLookaheadCarries(a_block, b_block, 0);
            generateValues[i] = aux.group_generate();
            propagateValues[i] = aux.group_propagate();
        }

        AuxiliarySignalsCarryAdder temp = calculateCarries(generateValues, propagateValues, c_in);
        int[] carries = temp.carryBits();
        int group_generate = temp.group_generate();
        int group_propagate = temp.group_propagate();

        int[] a_block0 = java.util.Arrays.copyOfRange(a, 0, 4);
        int[] b_block0 = java.util.Arrays.copyOfRange(b, 0, 4);
        CarryLookAheadResult blockResult = CarryLookaheadAdder4Bit(a_block0, b_block0, c_in);
        System.arraycopy(blockResult.sum(), 0, sum, 0, 4);

        for (int i = 1; i < 4; i++) {
            int[] a_block = java.util.Arrays.copyOfRange(a, i * 4, i * 4 + 4);
            int[] b_block = java.util.Arrays.copyOfRange(b, i * 4, i * 4 + 4);

            blockResult = CarryLookaheadAdder4Bit(a_block, b_block, carries[i-1]);
            System.arraycopy(blockResult.sum(), 0, sum, i * 4, 4);
        }

        return new CarryLookAheadResult(sum, group_generate, group_propagate);
    }

    // |-----|-----|-----|-----|-----|-----|-----| Functions can executed with 16 bit input |-----|-----|-----|-----|-----|-----|-----|

    public static CarryLookAheadResult CarryLookaheadAdder32Bit(int[] a, int[] b, int c_in) {

        int[] aLower = java.util.Arrays.copyOfRange(a, 0, 16);
        int[] bLower = java.util.Arrays.copyOfRange(b, 0, 16);

        int[] aUpper = java.util.Arrays.copyOfRange(a, 16, 32);
        int[] bUpper = java.util.Arrays.copyOfRange(b, 16, 32);

        CarryLookAheadResult lowerResult = CarryLookaheadAdder16Bit(aLower, bLower, c_in);

        int c16 = lowerResult.group_generate() | (lowerResult.group_propagate() & c_in);

        CarryLookAheadResult upperResult = CarryLookaheadAdder16Bit(aUpper, bUpper, c16);

        int[] sum32 = new int[32];
        System.arraycopy(lowerResult.sum(), 0, sum32, 0, 16);
        System.arraycopy(upperResult.sum(), 0, sum32, 16, 16);

        return new CarryLookAheadResult(sum32, 0, 0);
    }

}
