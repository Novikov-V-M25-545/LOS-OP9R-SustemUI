package com.android.systemui.util.ui;

import com.android.systemui.util.ui.AnimatedValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatedValueKt$zip$1 implements Function0 {
    public final /* synthetic */ AnimatedValue $valueA;
    public final /* synthetic */ AnimatedValue $valueB;

    public AnimatedValueKt$zip$1(AnimatedValue animatedValue, AnimatedValue animatedValue2) {
        this.$valueA = animatedValue;
        this.$valueB = animatedValue2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((AnimatedValue.Animating) this.$valueA).onStopAnimating.invoke();
        ((AnimatedValue.Animating) this.$valueB).onStopAnimating.invoke();
        return Unit.INSTANCE;
    }
}
