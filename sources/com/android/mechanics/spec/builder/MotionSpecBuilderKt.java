package com.android.mechanics.spec.builder;

import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MotionSpecBuilderKt {
    /* JADX INFO: renamed from: fixedValueSpec-sSCGfME, reason: not valid java name */
    public static final MotionSpec m894fixedValueSpecsSCGfME(float f, long j, List list) {
        return new MotionSpec(DirectionalSpecBuilderKt.directionalMotionSpec$default(new Mapping.Fixed(f)), null, j, null, list, 10);
    }
}
