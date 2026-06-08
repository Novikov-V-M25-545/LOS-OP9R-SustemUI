package com.android.mechanics;

import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.spec.SegmentData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ObservableComputations$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ObservableComputations f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$LongRef f$2;
    public /* synthetic */ Ref$ObjectRef f$3;
    public /* synthetic */ Ref$LongRef f$4;
    public /* synthetic */ Ref$LongRef f$5;
    public /* synthetic */ Ref$FloatRef f$6;
    public /* synthetic */ Ref$FloatRef f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ObservableComputations observableComputations = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        Ref$LongRef ref$LongRef = this.f$2;
        Ref$ObjectRef ref$ObjectRef2 = this.f$3;
        Ref$LongRef ref$LongRef2 = this.f$4;
        Ref$LongRef ref$LongRef3 = this.f$5;
        Ref$FloatRef ref$FloatRef = this.f$6;
        Ref$FloatRef ref$FloatRef2 = this.f$7;
        observableComputations.currentAnimationTimeNanos$delegate.setLongValue(((Long) obj).longValue());
        observableComputations.lastSegment$delegate.setValue((SegmentData) ref$ObjectRef.element);
        observableComputations._lastGuaranteeStatePacked$delegate.setLongValue(ref$LongRef.element);
        observableComputations.lastAnimation$delegate.setValue((DiscontinuityAnimation) ref$ObjectRef2.element);
        observableComputations._lastSpringStatePacked$delegate.setLongValue(ref$LongRef2.element);
        observableComputations.lastFrameTimeNanos$delegate.setLongValue(ref$LongRef3.element);
        observableComputations.lastInput$delegate.setFloatValue(ref$FloatRef.element);
        observableComputations.lastGestureDragOffset$delegate.setFloatValue(ref$FloatRef2.element);
        return Unit.INSTANCE;
    }
}
