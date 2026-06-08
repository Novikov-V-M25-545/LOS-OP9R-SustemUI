package com.android.systemui.flashlight.ui.composable;

import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class FlashlightSliderKt$FlashlightSliderContainer$1$2$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FlashlightSliderViewModel) this.receiver).setFlashlightLevel(((Number) obj).intValue(), false);
        return Unit.INSTANCE;
    }
}
