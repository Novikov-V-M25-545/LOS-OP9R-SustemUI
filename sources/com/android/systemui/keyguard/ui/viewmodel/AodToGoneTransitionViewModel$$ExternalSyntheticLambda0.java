package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodToGoneTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$FloatRef f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Ref$FloatRef ref$FloatRef = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                f.floatValue();
                return Float.valueOf(ref$FloatRef.element);
            default:
                return Float.valueOf(MathUtils.lerp(ref$FloatRef.element, 0.0f, f.floatValue()));
        }
    }
}
