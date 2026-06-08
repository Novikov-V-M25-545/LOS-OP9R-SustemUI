package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.compose.gesture.NestedDraggable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RevealedContentDragController implements NestedDraggable.Controller {
    public float lastTarget;
    public Function0 maxBound;
    public Animatable offsetAnimatable;
    public ClosedFloatRange range;
    public CoroutineScope scope;
    public ParcelableSnapshotMutableState shouldConsumePreScrolls$delegate;

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.ui.compose.RevealedContentDragController$onDrag$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $newTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, Continuation continuation) {
            super(2, continuation);
            this.$newTarget = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RevealedContentDragController.this.new AnonymousClass1(this.$newTarget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = RevealedContentDragController.this.offsetAnimatable;
                Float f = new Float(this.$newTarget);
                this.label = 1;
                if (animatable.snapTo(f, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.ui.compose.RevealedContentDragController$onDragStopped$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $newTarget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, Continuation continuation) {
            super(2, continuation);
            this.$newTarget = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RevealedContentDragController.this.new AnonymousClass2(this.$newTarget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = RevealedContentDragController.this.offsetAnimatable;
                Float f = new Float(this.$newTarget);
                this.label = 1;
                if (Animatable.animateTo$default(animatable, f, null, null, null, this, 14) == coroutineSingletons) {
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

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final boolean getAutoStopNestedDrags() {
        return true;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final float onDrag(float f) {
        float f2 = this.lastTarget;
        float f3 = f + f2;
        float f4 = this.range._start;
        float f5 = this.range._endInclusive;
        if (f3 < f4) {
            f3 = f4;
        }
        if (f3 <= f5) {
            f5 = f3;
        }
        this.lastTarget = f5;
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(f5, null), 3);
        return this.lastTarget - f2;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final Object onDragStopped(float f, Function1 function1, SuspendLambda suspendLambda) {
        float f2 = this.lastTarget >= ((this.range._endInclusive - this.range._start) / 2.0f) + this.range._start ? this.range._endInclusive : this.range._start;
        this.lastTarget = f2;
        this.shouldConsumePreScrolls$delegate.setValue(Boolean.valueOf(!(f2 == 0.0f)));
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(this.lastTarget, null), 3);
        return new Float(f);
    }
}
