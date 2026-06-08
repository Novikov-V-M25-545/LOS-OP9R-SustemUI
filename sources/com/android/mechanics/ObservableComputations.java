package com.android.mechanics;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.mechanics.haptics.HapticPlayer$Companion$NoPlayer$1;
import com.android.mechanics.impl.Computations;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spring.SpringState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableComputations extends Computations {
    public ParcelableSnapshotMutableLongState _lastGuaranteeStatePacked$delegate;
    public ParcelableSnapshotMutableLongState _lastSpringStatePacked$delegate;
    public ParcelableSnapshotMutableLongState currentAnimationTimeNanos$delegate;
    public float directMappedVelocity;
    public MutableDragOffsetGestureContext gestureContext;
    public HapticPlayer$Companion$NoPlayer$1 hapticPlayer;
    public Function0 inputProvider;
    public boolean isActive;
    public String label;
    public ParcelableSnapshotMutableState lastAnimation$delegate;
    public ParcelableSnapshotMutableLongState lastFrameTimeNanos$delegate;
    public ParcelableSnapshotMutableFloatState lastGestureDragOffset$delegate;
    public ParcelableSnapshotMutableLongState lastHapticsTimeNanos$delegate;
    public ParcelableSnapshotMutableFloatState lastInput$delegate;
    public ParcelableSnapshotMutableState lastSegment$delegate;
    public PropertyReference0Impl specProvider;
    public float stableThreshold;

    /* JADX INFO: renamed from: com.android.mechanics.ObservableComputations$keepRunning$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ObservableComputations.this.keepRunning(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.mechanics.ObservableComputations$keepRunning$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(2, continuation);
            anonymousClass6.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass6) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(z);
        }
    }

    @Override // com.android.mechanics.impl.Computations
    public final long getCurrentAnimationTimeNanos() {
        return this.currentAnimationTimeNanos$delegate.getLongValue();
    }

    @Override // com.android.mechanics.impl.Computations
    public final InputDirection getCurrentDirection() {
        return this.gestureContext.getDirection();
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getCurrentInput() {
        return ((Number) this.inputProvider.invoke()).floatValue();
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getDirectMappedVelocity() {
        return this.directMappedVelocity;
    }

    @Override // com.android.mechanics.impl.Computations
    public final String getLabel() {
        return this.label;
    }

    @Override // com.android.mechanics.impl.Computations
    public final DiscontinuityAnimation getLastAnimation() {
        return (DiscontinuityAnimation) this.lastAnimation$delegate.getValue();
    }

    @Override // com.android.mechanics.impl.Computations
    public final long getLastFrameTimeNanos() {
        return this.lastFrameTimeNanos$delegate.getLongValue();
    }

    @Override // com.android.mechanics.impl.Computations
    /* JADX INFO: renamed from: getLastGuaranteeState-uOrO5Yk, reason: not valid java name */
    public final long mo870getLastGuaranteeStateuOrO5Yk() {
        long longValue = this._lastGuaranteeStatePacked$delegate.getLongValue();
        int i = GuaranteeState.$r8$clinit;
        return longValue;
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getLastInput() {
        return this.lastInput$delegate.getFloatValue();
    }

    @Override // com.android.mechanics.impl.Computations
    public final SegmentData getLastSegment() {
        return (SegmentData) this.lastSegment$delegate.getValue();
    }

    @Override // com.android.mechanics.impl.Computations
    /* JADX INFO: renamed from: getLastSpringState-cKNkDq8, reason: not valid java name */
    public final long mo871getLastSpringStatecKNkDq8() {
        long longValue = this._lastSpringStatePacked$delegate.getLongValue();
        int i = SpringState.$r8$clinit;
        return longValue;
    }

    @Override // com.android.mechanics.impl.Computations
    public final MotionSpec getSpec() {
        return (MotionSpec) this.specProvider.get();
    }

    @Override // com.android.mechanics.impl.Computations
    public final float getStableThreshold() {
        return this.stableThreshold;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0156 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #3 {all -> 0x0088, blocks: (B:13:0x0064, B:26:0x014a, B:28:0x0156, B:30:0x0170, B:36:0x01a6, B:38:0x01be, B:37:0x01ba, B:21:0x00c3), top: B:109:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a6 A[Catch: all -> 0x0088, TRY_ENTER, TryCatch #3 {all -> 0x0088, blocks: (B:13:0x0064, B:26:0x014a, B:28:0x0156, B:30:0x0170, B:36:0x01a6, B:38:0x01be, B:37:0x01ba, B:21:0x00c3), top: B:109:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ba A[Catch: all -> 0x0088, TryCatch #3 {all -> 0x0088, blocks: (B:13:0x0064, B:26:0x014a, B:28:0x0156, B:30:0x0170, B:36:0x01a6, B:38:0x01be, B:37:0x01ba, B:21:0x00c3), top: B:109:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x022d A[Catch: all -> 0x0312, TryCatch #0 {all -> 0x0312, blocks: (B:57:0x0222, B:61:0x0234, B:65:0x0246, B:80:0x029e, B:83:0x02b5, B:76:0x027c, B:79:0x0294, B:64:0x023f, B:60:0x022d), top: B:103:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x023f A[Catch: all -> 0x0312, TryCatch #0 {all -> 0x0312, blocks: (B:57:0x0222, B:61:0x0234, B:65:0x0246, B:80:0x029e, B:83:0x02b5, B:76:0x027c, B:79:0x0294, B:64:0x023f, B:60:0x022d), top: B:103:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x024e A[Catch: all -> 0x01e6, TRY_ENTER, TryCatch #1 {all -> 0x01e6, blocks: (B:40:0x01c4, B:42:0x01dc, B:46:0x01ef, B:48:0x01f7, B:49:0x01fa, B:51:0x0202, B:52:0x0205, B:54:0x0211, B:67:0x024e, B:70:0x0259, B:73:0x026d), top: B:105:0x01c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0259 A[Catch: all -> 0x01e6, TryCatch #1 {all -> 0x01e6, blocks: (B:40:0x01c4, B:42:0x01dc, B:46:0x01ef, B:48:0x01f7, B:49:0x01fa, B:51:0x0202, B:52:0x0205, B:54:0x0211, B:67:0x024e, B:70:0x0259, B:73:0x026d), top: B:105:0x01c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b5 A[Catch: all -> 0x0312, TRY_LEAVE, TryCatch #0 {all -> 0x0312, blocks: (B:57:0x0222, B:61:0x0234, B:65:0x0246, B:80:0x029e, B:83:0x02b5, B:76:0x027c, B:79:0x0294, B:64:0x023f, B:60:0x022d), top: B:103:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x031a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x02a6 -> B:26:0x014a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x02ff -> B:90:0x0305). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object keepRunning(com.android.mechanics.MotionValue$keepRunningWhile$2$$ExternalSyntheticLambda0 r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.ObservableComputations.keepRunning(com.android.mechanics.MotionValue$keepRunningWhile$2$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
