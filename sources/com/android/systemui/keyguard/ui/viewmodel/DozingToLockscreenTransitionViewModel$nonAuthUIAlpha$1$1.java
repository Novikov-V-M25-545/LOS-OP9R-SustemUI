package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1 INSTANCE$1 = new DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1(1);
    public static final DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1 INSTANCE = new DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1(0);

    public /* synthetic */ DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(((Number) obj).floatValue());
            default:
                return Float.valueOf(1.0f - ((Number) obj).floatValue());
        }
    }
}
