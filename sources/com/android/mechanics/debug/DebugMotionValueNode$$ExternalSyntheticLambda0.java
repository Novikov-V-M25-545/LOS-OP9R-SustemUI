package com.android.mechanics.debug;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DebugMotionValueNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DebugMotionValueNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (CompositionLocalConsumerModifierNodeKt.currentValueOf(this.f$0, MotionValueDebuggerKt.LocalMotionValueDebugController) == null) {
            return Unit.INSTANCE;
        }
        throw new ClassCastException();
    }
}
