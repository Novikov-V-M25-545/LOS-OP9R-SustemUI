package com.android.mechanics.spec;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ChangeSegmentHandlers {
    public static final ChangeSegmentHandlers$$ExternalSyntheticLambda0 DirectionChangePreservesCurrentValue;
    public static final ChangeSegmentHandlers$$ExternalSyntheticLambda0 PreventDirectionChangeWithinCurrentSegment;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.mechanics.spec.ChangeSegmentHandlers$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.mechanics.spec.ChangeSegmentHandlers$$ExternalSyntheticLambda0] */
    static {
        final int i = 0;
        PreventDirectionChangeWithinCurrentSegment = new Function4() { // from class: com.android.mechanics.spec.ChangeSegmentHandlers$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                MotionSpec motionSpec = (MotionSpec) obj;
                SegmentData segmentData = (SegmentData) obj2;
                Float f = (Float) obj3;
                switch (i) {
                    case 0:
                        float fFloatValue = f.floatValue();
                        InputDirection inputDirection = (InputDirection) obj4;
                        InputDirection inputDirection2 = segmentData.direction;
                        if (inputDirection == inputDirection2 || !segmentData.isValidForInput(fFloatValue, inputDirection2)) {
                            return null;
                        }
                        return segmentData;
                    default:
                        float fFloatValue2 = f.floatValue();
                        InputDirection inputDirection3 = (InputDirection) obj4;
                        SegmentData segmentDataSegmentAtInput = motionSpec.segmentAtInput(fFloatValue2, inputDirection3);
                        Mapping mapping = segmentDataSegmentAtInput.mapping;
                        float f2 = segmentDataSegmentAtInput.minBreakpoint.position;
                        float f3 = segmentDataSegmentAtInput.maxBreakpoint.position;
                        if (segmentData.direction == inputDirection3) {
                            return segmentDataSegmentAtInput;
                        }
                        if (f2 == fFloatValue2 && fFloatValue2 == f3) {
                            return segmentDataSegmentAtInput;
                        }
                        float map = mapping.map(f2);
                        float map2 = segmentData.mapping.map(fFloatValue2);
                        float map3 = mapping.map(f3);
                        if (f2 >= fFloatValue2 || fFloatValue2 >= f3) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        LinearMappings$linearMappingWithPivot$1 linearMappings$linearMappingWithPivot$1 = new LinearMappings$linearMappingWithPivot$1();
                        linearMappings$linearMappingWithPivot$1.$in1 = fFloatValue2;
                        linearMappings$linearMappingWithPivot$1.$in0 = f2;
                        linearMappings$linearMappingWithPivot$1.$out0 = map;
                        linearMappings$linearMappingWithPivot$1.$out1 = map2;
                        linearMappings$linearMappingWithPivot$1.$in2 = f3;
                        linearMappings$linearMappingWithPivot$1.$out2 = map3;
                        VarHandle.storeStoreFence();
                        return new SegmentData(segmentDataSegmentAtInput.spec, segmentDataSegmentAtInput.minBreakpoint, segmentDataSegmentAtInput.maxBreakpoint, segmentDataSegmentAtInput.direction, linearMappings$linearMappingWithPivot$1, segmentDataSegmentAtInput.haptics);
                }
            }
        };
        final int i2 = 1;
        DirectionChangePreservesCurrentValue = new Function4() { // from class: com.android.mechanics.spec.ChangeSegmentHandlers$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                MotionSpec motionSpec = (MotionSpec) obj;
                SegmentData segmentData = (SegmentData) obj2;
                Float f = (Float) obj3;
                switch (i2) {
                    case 0:
                        float fFloatValue = f.floatValue();
                        InputDirection inputDirection = (InputDirection) obj4;
                        InputDirection inputDirection2 = segmentData.direction;
                        if (inputDirection == inputDirection2 || !segmentData.isValidForInput(fFloatValue, inputDirection2)) {
                            return null;
                        }
                        return segmentData;
                    default:
                        float fFloatValue2 = f.floatValue();
                        InputDirection inputDirection3 = (InputDirection) obj4;
                        SegmentData segmentDataSegmentAtInput = motionSpec.segmentAtInput(fFloatValue2, inputDirection3);
                        Mapping mapping = segmentDataSegmentAtInput.mapping;
                        float f2 = segmentDataSegmentAtInput.minBreakpoint.position;
                        float f3 = segmentDataSegmentAtInput.maxBreakpoint.position;
                        if (segmentData.direction == inputDirection3) {
                            return segmentDataSegmentAtInput;
                        }
                        if (f2 == fFloatValue2 && fFloatValue2 == f3) {
                            return segmentDataSegmentAtInput;
                        }
                        float map = mapping.map(f2);
                        float map2 = segmentData.mapping.map(fFloatValue2);
                        float map3 = mapping.map(f3);
                        if (f2 >= fFloatValue2 || fFloatValue2 >= f3) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        LinearMappings$linearMappingWithPivot$1 linearMappings$linearMappingWithPivot$1 = new LinearMappings$linearMappingWithPivot$1();
                        linearMappings$linearMappingWithPivot$1.$in1 = fFloatValue2;
                        linearMappings$linearMappingWithPivot$1.$in0 = f2;
                        linearMappings$linearMappingWithPivot$1.$out0 = map;
                        linearMappings$linearMappingWithPivot$1.$out1 = map2;
                        linearMappings$linearMappingWithPivot$1.$in2 = f3;
                        linearMappings$linearMappingWithPivot$1.$out2 = map3;
                        VarHandle.storeStoreFence();
                        return new SegmentData(segmentDataSegmentAtInput.spec, segmentDataSegmentAtInput.minBreakpoint, segmentDataSegmentAtInput.maxBreakpoint, segmentDataSegmentAtInput.direction, linearMappings$linearMappingWithPivot$1, segmentDataSegmentAtInput.haptics);
                }
            }
        };
    }
}
