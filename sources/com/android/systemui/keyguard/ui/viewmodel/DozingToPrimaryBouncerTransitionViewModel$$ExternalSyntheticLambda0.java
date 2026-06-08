package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DozingToPrimaryBouncerTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        BlurConfig blurConfig = dozingToPrimaryBouncerTransitionViewModel.blurConfig;
        blurConfig.getClass();
        return Float.valueOf(MathUtils.lerp(0.0f, blurConfig.maxBlurRadiusPx, fFloatValue));
    }
}
