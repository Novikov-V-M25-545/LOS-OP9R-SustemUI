package com.android.systemui.securelockdevice.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Animatable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        int i = this.f$1;
        Animatable animatable2 = this.f$2;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        reusableGraphicsLayerScope.setTranslationY((1 - ((Number) animatable.internalState.value$delegate.getValue()).floatValue()) * i);
        reusableGraphicsLayerScope.setAlpha(((Number) animatable2.internalState.value$delegate.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
