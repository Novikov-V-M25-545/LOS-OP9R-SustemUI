package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1 implements Function2 {
    public static final LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1 INSTANCE = new LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1(0);
    public static final LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1 INSTANCE$1 = new LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                if (!((Boolean) obj2).booleanValue()) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
            default:
                return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - ((Number) obj).floatValue());
        }
    }
}
