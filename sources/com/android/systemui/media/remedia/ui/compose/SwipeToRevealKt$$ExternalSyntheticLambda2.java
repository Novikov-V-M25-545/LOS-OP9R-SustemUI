package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SwipeToRevealKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ RevealedContentDragController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return IntOffset.m748boximpl((((long) Math.round(((Number) this.f$0.offsetAnimatable.internalState.value$delegate.getValue()).floatValue())) << 32) | (((long) 0) & 4294967295L));
    }
}
