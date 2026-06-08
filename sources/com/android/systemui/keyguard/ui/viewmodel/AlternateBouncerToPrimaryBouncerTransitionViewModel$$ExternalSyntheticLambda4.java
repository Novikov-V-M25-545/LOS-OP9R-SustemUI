package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BlurConfig blurConfig = this.f$0;
        ((Boolean) obj).booleanValue();
        return Float.valueOf(blurConfig.maxBlurRadiusPx);
    }
}
