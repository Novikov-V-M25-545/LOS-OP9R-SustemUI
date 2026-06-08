package com.android.systemui.unfold;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1 implements Function1 {
    public /* synthetic */ FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$listener$1 $listener;
    public /* synthetic */ ValueAnimator $this_startAndAwaitCompletion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$this_startAndAwaitCompletion.removeListener(this.$listener);
        return Unit.INSTANCE;
    }
}
