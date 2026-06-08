package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ BlurConfig f$0;
    public /* synthetic */ PrimaryBouncerToDreamingTransitionViewModel f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BlurConfig blurConfig = this.f$0;
        return ((Boolean) obj2).booleanValue() ? Float.valueOf(blurConfig.maxBlurRadiusPx) : Float.valueOf(MathUtils.lerp(blurConfig.maxBlurRadiusPx, 0.0f, ((Float) obj).floatValue()));
    }
}
