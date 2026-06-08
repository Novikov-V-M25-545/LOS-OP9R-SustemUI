package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel = this.f$0;
        ((Float) obj).floatValue();
        if (((Boolean) obj2).booleanValue()) {
            return Float.valueOf(glanceableHubToPrimaryBouncerTransitionViewModel.blurConfig.maxBlurRadiusPx);
        }
        return null;
    }
}
