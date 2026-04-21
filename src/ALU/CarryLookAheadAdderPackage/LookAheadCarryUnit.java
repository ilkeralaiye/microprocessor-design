package ALU.CarryLookAheadAdderPackage;

public class LookAheadCarryUnit {

    private static GeneratePropagate calculateGeneratePropagate(int a, int b) {

        return new GeneratePropagate(
                a & b, // Generate
                a | b // Propagate
        );

    }

    public static AuxiliarySignalsCarryAdder computeLookaheadCarries(int[] a, int[] b, int c_in) {

        int[] generateValues = new int[4];
        int[] propagateValues = new int[4];

        for (int i=0;i<4;i++) {
            GeneratePropagate gpObject = calculateGeneratePropagate(a[i], b[i]);
            generateValues[i] = gpObject.generate();
            propagateValues[i] = gpObject.propagate();
        }

        return calculateCarries(generateValues, propagateValues, c_in);
    }

    public static AuxiliarySignalsCarryAdder calculateCarries(int[] generateValues, int[] propagateValues, int c_in) {

        int[] carryValues = new int[4];

        // c1 = (g0) | (p0 & c_in)
        carryValues[0] = (generateValues[0]) |
                (propagateValues[0] & c_in);
        // c2 = (g1) | (p1 & g0) | (p1 & p0 & c_in)
        carryValues[1] = (generateValues[1]) |
                (propagateValues[1] & generateValues[0]) |
                (propagateValues[1] & propagateValues[0] & c_in);
        // c3 = (g2) | (p2 & g1) | (p2 & p1 & g0) | (p2 & p1 & p0 & c_in)
        carryValues[2] = (generateValues[2]) |
                (propagateValues[2] & generateValues[1]) |
                (propagateValues[2] & propagateValues[1] & generateValues[0]) |
                (propagateValues[2] & propagateValues[1] & propagateValues[0] & c_in);
        // c4 = (g3) | (p3 & g2) | (p3 & p2 & g1) | (p3 & p2 & p1 & g0) | (p3 & p2 & p1 & p0 & c_in)
        int group_gen = (generateValues[3]) |
                (propagateValues[3] & generateValues[2]) |
                (propagateValues[3] & propagateValues[2] & generateValues[1]) |
                (propagateValues[3] & propagateValues[2] & propagateValues[1] & generateValues[0]);

        int group_prop = propagateValues[3] & propagateValues[2] & propagateValues[1] & propagateValues[0];

        carryValues[3] = group_gen | (group_prop & c_in);

        return new AuxiliarySignalsCarryAdder(
                carryValues, // carry values
                group_gen, // group generate
                group_prop // group propagate
        );

    }

}
