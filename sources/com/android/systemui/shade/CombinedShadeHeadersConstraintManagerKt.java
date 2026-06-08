package com.android.systemui.shade;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CombinedShadeHeadersConstraintManagerKt {
    public static final Function1 plus(Function1 function1, Function1 function12) {
        if (function1 == null) {
            return function12;
        }
        if (function12 == null) {
            return function1;
        }
        CombinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0 combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0 = new CombinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0();
        combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0.f$0 = function1;
        combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0.f$1 = function12;
        VarHandle.storeStoreFence();
        return combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0;
    }
}
