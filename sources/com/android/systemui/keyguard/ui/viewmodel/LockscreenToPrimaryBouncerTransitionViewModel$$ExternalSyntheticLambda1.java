package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenToPrimaryBouncerTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel = this.f$0;
        switch (i) {
            case 0:
                Float f = (Float) obj;
                f.getClass();
                return ((Boolean) obj2).booleanValue() ? Float.valueOf(1.0f) : (Float) lockscreenToPrimaryBouncerTransitionViewModel.alphaForAnimationStep.invoke(f);
            case 1:
                ((Float) obj).floatValue();
                if (((Boolean) obj2).booleanValue()) {
                    return Float.valueOf(lockscreenToPrimaryBouncerTransitionViewModel.blurConfig.maxBlurRadiusPx);
                }
                return null;
            default:
                BlurConfig blurConfig = lockscreenToPrimaryBouncerTransitionViewModel.blurConfig;
                float fFloatValue = ((Float) obj).floatValue();
                if (((Boolean) obj2).booleanValue()) {
                    return Float.valueOf(blurConfig.maxBlurRadiusPx);
                }
                blurConfig.getClass();
                return Float.valueOf(MathUtils.lerp(0.0f, blurConfig.maxBlurRadiusPx, fFloatValue));
        }
    }
}
