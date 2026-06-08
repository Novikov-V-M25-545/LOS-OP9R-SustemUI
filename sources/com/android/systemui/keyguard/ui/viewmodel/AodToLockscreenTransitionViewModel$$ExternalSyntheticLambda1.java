package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Ref$FloatRef ref$FloatRef = this.f$0;
                Float f = (Float) this.f$1.invoke();
                ref$FloatRef.element = f != null ? f.floatValue() : 0.0f;
                break;
            default:
                Ref$FloatRef ref$FloatRef2 = this.f$0;
                Float f2 = (Float) this.f$1.invoke();
                ref$FloatRef2.element = f2 != null ? f2.floatValue() : 0.0f;
                break;
        }
        return Unit.INSTANCE;
    }
}
