package androidx.compose.material3.internal;

import androidx.compose.material3.SheetState$$ExternalSyntheticLambda0;
import androidx.compose.material3.SheetState$$ExternalSyntheticLambda1;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState {
    public AnchoredDraggableState$anchoredDragScope$1 anchoredDragScope;
    public ParcelableSnapshotMutableState anchors$delegate;
    public SheetState$$ExternalSyntheticLambda1 animationSpec;
    public DerivedSnapshotState closestValue$delegate;
    public Function1 confirmValueChange;
    public ParcelableSnapshotMutableState currentValue$delegate;
    public InternalMutatorMutex dragMutex;
    public ParcelableSnapshotMutableState dragTarget$delegate;
    public AnchoredDraggableState$draggableState$1 draggableState;
    public ParcelableSnapshotMutableFloatState lastVelocity$delegate;
    public ParcelableSnapshotMutableFloatState offset$delegate;
    public SheetState$$ExternalSyntheticLambda0 positionalThreshold;
    public DerivedSnapshotState targetValue$delegate;
    public Function0 velocityThreshold;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AnchoredDraggableState.this.anchoredDrag(null, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function3 $block;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00202 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3 $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AnchoredDraggableState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00202(AnchoredDraggableState anchoredDraggableState, Continuation continuation, Function3 function3) {
                super(2, continuation);
                this.$block = function3;
                this.this$0 = anchoredDraggableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00202 c00202 = new C00202(this.this$0, continuation, this.$block);
                c00202.L$0 = obj;
                return c00202;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00202) create((MapDraggableAnchors) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MapDraggableAnchors mapDraggableAnchors = (MapDraggableAnchors) this.L$0;
                    Function3 function3 = this.$block;
                    AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
                    this.label = 1;
                    if (function3.invoke(anchoredDraggableState$anchoredDragScope$1, mapDraggableAnchors, this) == coroutineSingletons) {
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
                AnchoredDraggableState$$ExternalSyntheticLambda0 anchoredDraggableState$$ExternalSyntheticLambda0 = new AnchoredDraggableState$$ExternalSyntheticLambda0(3);
                anchoredDraggableState$$ExternalSyntheticLambda0.f$0 = anchoredDraggableState;
                VarHandle.storeStoreFence();
                C00202 c00202 = new C00202(anchoredDraggableState, null, this.$block);
                this.label = 1;
                if (AnchoredDraggableKt.access$restartable(anchoredDraggableState$$ExternalSyntheticLambda0, c00202, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$3, reason: invalid class name */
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

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function4 $block;
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2, reason: invalid class name */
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
                    MapDraggableAnchors mapDraggableAnchors = (MapDraggableAnchors) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4 function4 = this.$block;
                    AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
                    this.label = 1;
                    if (function4.invoke(anchoredDraggableState$anchoredDragScope$1, mapDraggableAnchors, objComponent2, this) == coroutineSingletons) {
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
                AnchoredDraggableState.this.setDragTarget(this.$targetValue);
                AnchoredDraggableState anchoredDraggableState = AnchoredDraggableState.this;
                AnchoredDraggableState$$ExternalSyntheticLambda0 anchoredDraggableState$$ExternalSyntheticLambda0 = new AnchoredDraggableState$$ExternalSyntheticLambda0(4);
                anchoredDraggableState$$ExternalSyntheticLambda0.f$0 = anchoredDraggableState;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, anchoredDraggableState, null);
                this.label = 1;
                if (AnchoredDraggableKt.access$restartable(anchoredDraggableState$$ExternalSyntheticLambda0, anonymousClass2, this) == coroutineSingletons) {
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object anchoredDrag(androidx.compose.foundation.MutatePriority r9, kotlin.jvm.functions.Function3 r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8 = this;
            kotlin.jvm.functions.Function1 r0 = r8.confirmValueChange
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r1 = r8.offset$delegate
            boolean r2 = r11 instanceof androidx.compose.material3.internal.AnchoredDraggableState.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r11
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1 r2 = (androidx.compose.material3.internal.AnchoredDraggableState.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1 r2 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$1
            r2.<init>(r11)
        L1c:
            java.lang.Object r11 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1
            if (r4 == 0) goto L37
            if (r4 != r6) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L2d
            goto L53
        L2d:
            r9 = move-exception
            goto L88
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.material3.internal.InternalMutatorMutex r11 = r8.dragMutex     // Catch: java.lang.Throwable -> L2d
            androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2 r4 = new androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2     // Catch: java.lang.Throwable -> L2d
            r7 = 0
            r4.<init>(r7, r10)     // Catch: java.lang.Throwable -> L2d
            r2.label = r6     // Catch: java.lang.Throwable -> L2d
            r11.getClass()     // Catch: java.lang.Throwable -> L2d
            androidx.compose.material3.internal.InternalMutatorMutex$mutate$2 r10 = new androidx.compose.material3.internal.InternalMutatorMutex$mutate$2     // Catch: java.lang.Throwable -> L2d
            r10.<init>(r9, r11, r4, r7)     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r9 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r2, r10)     // Catch: java.lang.Throwable -> L2d
            if (r9 != r3) goto L53
            return r3
        L53:
            androidx.compose.material3.internal.MapDraggableAnchors r9 = r8.getAnchors()
            float r10 = r1.getFloatValue()
            java.lang.Object r9 = r9.closestAnchor(r10)
            if (r9 == 0) goto L85
            float r10 = r1.getFloatValue()
            androidx.compose.material3.internal.MapDraggableAnchors r11 = r8.getAnchors()
            float r11 = r11.positionOf(r9)
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 > 0) goto L85
            java.lang.Object r10 = r0.invoke(r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L85
            r8.setCurrentValue(r9)
        L85:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L88:
            androidx.compose.material3.internal.MapDraggableAnchors r10 = r8.getAnchors()
            float r11 = r1.getFloatValue()
            java.lang.Object r10 = r10.closestAnchor(r11)
            if (r10 == 0) goto Lba
            float r11 = r1.getFloatValue()
            androidx.compose.material3.internal.MapDraggableAnchors r1 = r8.getAnchors()
            float r1 = r1.positionOf(r10)
            float r11 = r11 - r1
            float r11 = java.lang.Math.abs(r11)
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 > 0) goto Lba
            java.lang.Object r11 = r0.invoke(r10)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lba
            r8.setCurrentValue(r10)
        Lba:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function3, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object computeTarget(float f, float f2, Object obj) {
        SheetState$$ExternalSyntheticLambda0 sheetState$$ExternalSyntheticLambda0 = this.positionalThreshold;
        MapDraggableAnchors anchors = getAnchors();
        float fPositionOf = anchors.positionOf(obj);
        float fFloatValue = ((Number) this.velocityThreshold.invoke()).floatValue();
        if (fPositionOf != f && !Float.isNaN(fPositionOf)) {
            if (fPositionOf < f) {
                if (f2 >= fFloatValue) {
                    Object objClosestAnchor = anchors.closestAnchor(f, true);
                    objClosestAnchor.getClass();
                    return objClosestAnchor;
                }
                Object objClosestAnchor2 = anchors.closestAnchor(f, true);
                objClosestAnchor2.getClass();
                if (f >= Math.abs(Math.abs(((Number) sheetState$$ExternalSyntheticLambda0.invoke(Float.valueOf(Math.abs(anchors.positionOf(objClosestAnchor2) - fPositionOf)))).floatValue()) + fPositionOf)) {
                    return objClosestAnchor2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objClosestAnchor3 = anchors.closestAnchor(f, false);
                    objClosestAnchor3.getClass();
                    return objClosestAnchor3;
                }
                Object objClosestAnchor4 = anchors.closestAnchor(f, false);
                objClosestAnchor4.getClass();
                float fAbs = Math.abs(fPositionOf - Math.abs(((Number) sheetState$$ExternalSyntheticLambda0.invoke(Float.valueOf(Math.abs(fPositionOf - anchors.positionOf(objClosestAnchor4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objClosestAnchor4;
                }
            }
        }
        return obj;
    }

    public final float dispatchRawDelta(float f) {
        float fNewOffsetForDelta$material3 = newOffsetForDelta$material3(f);
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        float floatValue = Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue();
        parcelableSnapshotMutableFloatState.setFloatValue(fNewOffsetForDelta$material3);
        return fNewOffsetForDelta$material3 - floatValue;
    }

    public final MapDraggableAnchors getAnchors() {
        return (MapDraggableAnchors) this.anchors$delegate.getValue();
    }

    public final float newOffsetForDelta$material3(float f) {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        float floatValue = (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue()) + f;
        float fMinAnchor = getAnchors().minAnchor();
        Float fM2652maxOrNull = CollectionsKt.m2652maxOrNull((Iterable) getAnchors().anchors.values());
        return RangesKt.coerceIn(floatValue, fMinAnchor, fM2652maxOrNull != null ? fM2652maxOrNull.floatValue() : Float.NaN);
    }

    public final float requireOffset() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        if (Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return parcelableSnapshotMutableFloatState.getFloatValue();
    }

    public final void setCurrentValue(Object obj) {
        this.currentValue$delegate.setValue(obj);
    }

    public final void setDragTarget(Object obj) {
        this.dragTarget$delegate.setValue(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object anchoredDrag(java.lang.Object r9, androidx.compose.foundation.MutatePriority r10, kotlin.jvm.functions.Function4 r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag(java.lang.Object, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function4, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
