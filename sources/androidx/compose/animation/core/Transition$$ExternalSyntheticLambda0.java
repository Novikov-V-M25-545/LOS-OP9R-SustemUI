package androidx.compose.animation.core;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Transition$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition f$0;

    public /* synthetic */ Transition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Transition transition = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(!Intrinsics.areEqual(transition.targetState$delegate.getValue(), transition.getCurrentState()) || transition.isRunning() || ((Boolean) transition.updateChildrenNeeded$delegate.getValue()).booleanValue());
            default:
                return Long.valueOf(transition.calculateTotalDurationNanos());
        }
    }
}
