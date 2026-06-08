package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Animatable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ReusableGraphicsLayerScope) obj).setRotationZ(((Number) this.f$0.internalState.value$delegate.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
