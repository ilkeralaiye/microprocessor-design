package ALU.CarryLookAheadAdderPackage;

public record CarryLookAheadResult(int[] sum, int group_generate, int group_propagate) { public CarryLookAheadResult { sum = sum.clone(); } }
