package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        BlurConfig blurConfig = this.f$0;
        ((Float) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        switch (i) {
            case 0:
                if (!zBooleanValue) {
                }
                break;
            default:
                if (zBooleanValue) {
                }
                break;
        }
        return Float.valueOf(blurConfig.maxBlurRadiusPx);
    }
}
