package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState {
    public final AnchoredDraggableState$anchoredDragScope$1 anchoredDragScope;
    public final ParcelableSnapshotMutableState anchors$delegate;
    public final AnchoredDraggableState$$ExternalSyntheticLambda0 confirmValueChange;
    public final ParcelableSnapshotMutableState currentValue$delegate;
    public final MutatorMutex dragMutex;
    public final ParcelableSnapshotMutableState dragTarget$delegate;
    public final ParcelableSnapshotMutableFloatState lastVelocity$delegate;
    public final ParcelableSnapshotMutableFloatState offset$delegate;
    public final ParcelableSnapshotMutableState settledValue$delegate;
    public final DerivedSnapshotState targetValue$delegate;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function3 $block;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00012 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3 $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AnchoredDraggableState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00012(AnchoredDraggableState anchoredDraggableState, Continuation continuation, Function3 function3) {
                super(2, continuation);
                this.$block = function3;
                this.this$0 = anchoredDraggableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00012 c00012 = new C00012(this.this$0, continuation, this.$block);
                c00012.L$0 = obj;
                return c00012;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00012) create((DefaultDraggableAnchors) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DefaultDraggableAnchors defaultDraggableAnchors = (DefaultDraggableAnchors) this.L$0;
                    Function3 function3 = this.$block;
                    AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
                    this.label = 1;
                    if (function3.invoke(anchoredDraggableState$anchoredDragScope$1, defaultDraggableAnchors, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Continuation continuation, Function3 function3) {
            super(1, continuation);
            this.$block = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AnchoredDraggableState.this.new AnonymousClass2(continuation, this.$block);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState anchoredDraggableState = AnchoredDraggableState.this;
                AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(2);
                anchoredDraggableState$$ExternalSyntheticLambda1.f$0 = anchoredDraggableState;
                VarHandle.storeStoreFence();
                C00012 c00012 = new C00012(anchoredDraggableState, null, this.$block);
                this.label = 1;
                if (AnchoredDraggableKt.access$restartable(anchoredDraggableState$$ExternalSyntheticLambda1, c00012, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object objClosestAnchor = AnchoredDraggableState.this.getAnchors().closestAnchor(AnchoredDraggableState.this.offset$delegate.getFloatValue());
            if (objClosestAnchor != null) {
                if (Math.abs(AnchoredDraggableState.this.offset$delegate.getFloatValue() - AnchoredDraggableState.this.getAnchors().positionOf(objClosestAnchor)) < 0.5f) {
                    AnchoredDraggableState.this.confirmValueChange.getClass();
                    AnchoredDraggableState.this.settledValue$delegate.setValue(objClosestAnchor);
                    AnchoredDraggableState.this.setCurrentValue(objClosestAnchor);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AnchoredDraggableState.this.anchoredDrag(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function4 $block;
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function4 $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AnchoredDraggableState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Function4 function4, AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
                super(2, continuation);
                this.$block = function4;
                this.this$0 = anchoredDraggableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    DefaultDraggableAnchors defaultDraggableAnchors = (DefaultDraggableAnchors) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4 function4 = this.$block;
                    AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
                    this.label = 1;
                    if (function4.invoke(anchoredDraggableState$anchoredDragScope$1, defaultDraggableAnchors, objComponent2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Object obj, Function4 function4, Continuation continuation) {
            super(1, continuation);
            this.$targetValue = obj;
            this.$block = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AnchoredDraggableState.this.new AnonymousClass4(this.$targetValue, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState anchoredDraggableState = AnchoredDraggableState.this;
                anchoredDraggableState.dragTarget$delegate.setValue(this.$targetValue);
                AnchoredDraggableState anchoredDraggableState2 = AnchoredDraggableState.this;
                AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(3);
                anchoredDraggableState$$ExternalSyntheticLambda1.f$0 = anchoredDraggableState2;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, anchoredDraggableState2, null);
                this.label = 1;
                if (AnchoredDraggableKt.access$restartable(anchoredDraggableState$$ExternalSyntheticLambda1, anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AnchoredDraggableState.this.confirmValueChange.getClass();
            float fPositionOf = AnchoredDraggableState.this.getAnchors().positionOf(this.$targetValue);
            AnchoredDraggableState anchoredDraggableState3 = AnchoredDraggableState.this;
            anchoredDraggableState3.anchoredDragScope.dragTo(fPositionOf, anchoredDraggableState3.lastVelocity$delegate.getFloatValue());
            AnchoredDraggableState anchoredDraggableState4 = AnchoredDraggableState.this;
            anchoredDraggableState4.settledValue$delegate.setValue(this.$targetValue);
            AnchoredDraggableState.this.setCurrentValue(this.$targetValue);
            return Unit.INSTANCE;
        }
    }

    public AnchoredDraggableState(Object obj) {
        this.confirmValueChange = new AnchoredDraggableState$$ExternalSyntheticLambda0();
        this.dragMutex = new MutatorMutex();
        this.currentValue$delegate = SnapshotStateKt.mutableStateOf$default(obj);
        this.settledValue$delegate = SnapshotStateKt.mutableStateOf$default(obj);
        AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(0);
        anchoredDraggableState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.targetValue$delegate = SnapshotStateKt.derivedStateOf(anchoredDraggableState$$ExternalSyntheticLambda1);
        this.offset$delegate = new ParcelableSnapshotMutableFloatState(Float.NaN);
        AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda12 = new AnchoredDraggableState$$ExternalSyntheticLambda1(1);
        anchoredDraggableState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        SnapshotStateKt.derivedStateOf(StructuralEqualityPolicy.INSTANCE, anchoredDraggableState$$ExternalSyntheticLambda12);
        this.lastVelocity$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
        this.dragTarget$delegate = SnapshotStateKt.mutableStateOf$default(null);
        AnchoredDraggableKt$$ExternalSyntheticLambda0 anchoredDraggableKt$$ExternalSyntheticLambda0 = AnchoredDraggableKt.AlwaysDrag;
        this.anchors$delegate = SnapshotStateKt.mutableStateOf$default(new DefaultDraggableAnchors(EmptyList.INSTANCE, new float[0]));
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = new AnchoredDraggableState$anchoredDragScope$1();
        anchoredDraggableState$anchoredDragScope$1.this$0 = this;
        anchoredDraggableState$anchoredDragScope$1.distance = Float.NaN;
        VarHandle.storeStoreFence();
        this.anchoredDragScope = anchoredDraggableState$anchoredDragScope$1;
    }

    public static void updateAnchors$default(AnchoredDraggableState anchoredDraggableState, DefaultDraggableAnchors defaultDraggableAnchors) {
        Object value;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.offset$delegate;
        DerivedSnapshotState derivedSnapshotState = anchoredDraggableState.targetValue$delegate;
        if (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) || (value = defaultDraggableAnchors.closestAnchor(anchoredDraggableState.offset$delegate.getFloatValue())) == null) {
            value = derivedSnapshotState.getValue();
        }
        if (Intrinsics.areEqual(anchoredDraggableState.getAnchors(), defaultDraggableAnchors)) {
            return;
        }
        anchoredDraggableState.anchors$delegate.setValue(defaultDraggableAnchors);
        if (anchoredDraggableState.trySnapTo(value)) {
            return;
        }
        anchoredDraggableState.dragTarget$delegate.setValue(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object anchoredDrag(java.lang.Object r7, androidx.compose.foundation.MutatePriority r8, kotlin.jvm.functions.Function4 r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r6.dragTarget$delegate
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2a
            goto L54
        L2a:
            r6 = move-exception
            goto L58
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r10 = r6.getAnchors()
            java.util.List r10 = r10.keys
            int r10 = r10.indexOf(r7)
            r2 = -1
            if (r10 == r2) goto L5c
            androidx.compose.foundation.MutatorMutex r10 = r6.dragMutex     // Catch: java.lang.Throwable -> L2a
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4 r2 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r7, r9, r5)     // Catch: java.lang.Throwable -> L2a
            r0.label = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = r10.mutate(r8, r2, r0)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r1) goto L54
            return r1
        L54:
            r3.setValue(r5)
            goto L69
        L58:
            r3.setValue(r5)
            throw r6
        L5c:
            androidx.compose.foundation.gestures.AnchoredDraggableState$$ExternalSyntheticLambda0 r8 = r6.confirmValueChange
            r8.getClass()
            androidx.compose.runtime.ParcelableSnapshotMutableState r8 = r6.settledValue$delegate
            r8.setValue(r7)
            r6.setCurrentValue(r7)
        L69:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag(java.lang.Object, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function4, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final DefaultDraggableAnchors getAnchors() {
        return (DefaultDraggableAnchors) this.anchors$delegate.getValue();
    }

    public final float newOffsetForDelta$foundation(float f) {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        return RangesKt.coerceIn((Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue()) + f, getAnchors().minPosition(), getAnchors().maxPosition());
    }

    public final float requireOffset() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        if (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue())) {
            InlineClassHelperKt.throwIllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return parcelableSnapshotMutableFloatState.getFloatValue();
    }

    public final void setCurrentValue(Object obj) {
        this.currentValue$delegate.setValue(obj);
    }

    public final boolean trySnapTo(Object obj) {
        MutatorMutex mutatorMutex = this.dragMutex;
        MutexImpl mutexImpl = mutatorMutex.mutex;
        MutexImpl mutexImpl2 = mutatorMutex.mutex;
        boolean zTryLock = mutexImpl.tryLock();
        if (!zTryLock) {
            return zTryLock;
        }
        try {
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.anchoredDragScope;
            float fPositionOf = getAnchors().positionOf(obj);
            if (!Float.isNaN(fPositionOf)) {
                anchoredDraggableState$anchoredDragScope$1.dragTo(fPositionOf, 0.0f);
                this.dragTarget$delegate.setValue(null);
            }
            setCurrentValue(obj);
            this.settledValue$delegate.setValue(obj);
            mutexImpl2.unlock(null);
            return zTryLock;
        } catch (Throwable th) {
            mutexImpl2.unlock(null);
            throw th;
        }
    }

    public AnchoredDraggableState(DefaultDraggableAnchors defaultDraggableAnchors) {
        this((Object) 0);
        this.anchors$delegate.setValue(defaultDraggableAnchors);
        trySnapTo(0);
    }
}
