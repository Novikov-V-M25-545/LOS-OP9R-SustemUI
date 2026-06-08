package com.android.systemui.animation;

import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GhostedViewTransitionAnimatorController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ GhostedViewTransitionAnimatorController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Insets opticalInsets;
        Drawable drawable = this.f$0.background;
        return (drawable == null || (opticalInsets = drawable.getOpticalInsets()) == null) ? Insets.NONE : opticalInsets;
    }
}
