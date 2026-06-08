package com.android.systemui.keyguard.ui.preview;

import android.content.res.Resources;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class KeyguardPreviewRenderer$setupKeyguardRootView$1 extends FunctionReferenceImpl implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return KeyguardPreviewRenderer.access$updateClockAppearance((KeyguardPreviewRenderer) this.receiver, (ClockController) obj, (Resources) obj2, (Continuation) obj3);
    }
}
