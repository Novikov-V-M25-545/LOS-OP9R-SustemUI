package com.android.compose.animation.scene;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SwipeAnimation$animateOffset$4 extends ContinuationImpl {
    float F$0;
    float F$1;
    float F$2;
    float F$3;
    float F$4;
    float F$5;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SwipeAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeAnimation$animateOffset$4(SwipeAnimation swipeAnimation, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = swipeAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return SwipeAnimation.access$animateOffset(this.this$0, null, 0.0f, 0.0f, null, this);
    }
}
