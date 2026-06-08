package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrimaryBouncerToGoneTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                f.getClass();
                return (primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard || primaryBouncerToGoneTransitionViewModel.leaveShadeOpen) ? Float.valueOf(1.0f) : Float.valueOf(0.0f);
            case 1:
                float fFloatValue = f.floatValue();
                boolean z = primaryBouncerToGoneTransitionViewModel.leaveShadeOpen;
                BlurConfig blurConfig = primaryBouncerToGoneTransitionViewModel.blurConfig;
                return z ? Float.valueOf(blurConfig.maxBlurRadiusPx) : Float.valueOf(MathUtils.lerp(blurConfig.maxBlurRadiusPx, 0.0f, fFloatValue));
            default:
                return primaryBouncerToGoneTransitionViewModel.willRunDismissFromKeyguard ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
        }
    }
}
