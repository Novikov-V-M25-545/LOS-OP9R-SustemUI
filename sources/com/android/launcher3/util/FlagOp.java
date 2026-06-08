package com.android.launcher3.util;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface FlagOp {
    public static final FlagOp$$ExternalSyntheticLambda0 NO_OP = new FlagOp$$ExternalSyntheticLambda0();

    int apply();

    default FlagOp setFlag(int i, boolean z) {
        if (z) {
            FlagOp$$ExternalSyntheticLambda1 flagOp$$ExternalSyntheticLambda1 = new FlagOp$$ExternalSyntheticLambda1(0);
            flagOp$$ExternalSyntheticLambda1.f$0 = this;
            flagOp$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            return flagOp$$ExternalSyntheticLambda1;
        }
        FlagOp$$ExternalSyntheticLambda1 flagOp$$ExternalSyntheticLambda12 = new FlagOp$$ExternalSyntheticLambda1(1);
        flagOp$$ExternalSyntheticLambda12.f$0 = this;
        flagOp$$ExternalSyntheticLambda12.f$1 = i;
        VarHandle.storeStoreFence();
        return flagOp$$ExternalSyntheticLambda12;
    }
}
