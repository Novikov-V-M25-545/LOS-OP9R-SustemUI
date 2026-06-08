package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ Animatable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        Animatable animatable2 = this.f$1;
        MotionTestValuesProviderNode.AnonymousClass1 anonymousClass1 = (MotionTestValuesProviderNode.AnonymousClass1) obj;
        Boolean boolValueOf = Boolean.valueOf(animatable.isRunning() || animatable2.isRunning());
        BrightnessSliderMotionTestKeys.INSTANCE.getClass();
        anonymousClass1.exportAs(boolValueOf, BrightnessSliderMotionTestKeys.AnimatingIcon);
        anonymousClass1.exportAs(animatable.internalState.value$delegate.getValue(), BrightnessSliderMotionTestKeys.ActiveIconAlpha);
        anonymousClass1.exportAs(animatable2.internalState.value$delegate.getValue(), BrightnessSliderMotionTestKeys.InactiveIconAlpha);
        return Unit.INSTANCE;
    }
}
