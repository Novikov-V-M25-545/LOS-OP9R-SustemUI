package com.android.compose.gesture.effect;

import com.android.compose.ui.util.SpaceVectorConverter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BaseContentOverscrollEffect$applyToFling$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $performFling;
    final /* synthetic */ SpaceVectorConverter $this_applyToFling;
    final /* synthetic */ long $velocity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseContentOverscrollEffect this$0;

    /* JADX INFO: renamed from: com.android.compose.gesture.effect.BaseContentOverscrollEffect$applyToFling$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $performFling;
        final /* synthetic */ SpaceVectorConverter $this_applyToFling;
        final /* synthetic */ long $velocity;
        long J$0;
        long J$1;
        int label;
        final /* synthetic */ BaseContentOverscrollEffect this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, long j, BaseContentOverscrollEffect baseContentOverscrollEffect, SpaceVectorConverter spaceVectorConverter, Continuation continuation) {
            super(2, continuation);
            this.$performFling = function2;
            this.$velocity = j;
            this.this$0 = baseContentOverscrollEffect;
            this.$this_applyToFling = spaceVectorConverter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$performFling, this.$velocity, this.this$0, this.$this_applyToFling, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r7, r8, r9, r10, null, r14, 8) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.ResultKt.throwOnFailure(r15)
                goto L7d
            L10:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L18:
                kotlin.ResultKt.throwOnFailure(r15)
                goto L30
            L1c:
                kotlin.ResultKt.throwOnFailure(r15)
                kotlin.jvm.functions.Function2 r15 = r14.$performFling
                long r4 = r14.$velocity
                androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m775boximpl(r4)
                r14.label = r3
                java.lang.Object r15 = r15.invoke(r1, r14)
                if (r15 != r0) goto L30
                goto L7c
            L30:
                androidx.compose.ui.unit.Velocity r15 = (androidx.compose.ui.unit.Velocity) r15
                long r3 = r15.packedValue
                long r5 = r14.$velocity
                long r5 = androidx.compose.ui.unit.Velocity.m779minusAH228Gc(r5, r3)
                com.android.compose.gesture.effect.BaseContentOverscrollEffect r15 = r14.this$0
                androidx.compose.animation.core.Animatable r7 = r15.animatable
                java.lang.Float r8 = new java.lang.Float
                r15 = 0
                r8.<init>(r15)
                com.android.compose.gesture.effect.BaseContentOverscrollEffect r15 = r14.this$0
                androidx.compose.animation.core.AnimationSpec r15 = r15.animationSpec
                java.lang.Float r1 = new java.lang.Float
                r9 = 1065353216(0x3f800000, float:1.0)
                r1.<init>(r9)
                boolean r9 = r15 instanceof androidx.compose.animation.core.SpringSpec
                if (r9 == 0) goto L60
                androidx.compose.animation.core.SpringSpec r15 = (androidx.compose.animation.core.SpringSpec) r15
                float r9 = r15.stiffness
                float r15 = r15.dampingRatio
                androidx.compose.animation.core.SpringSpec r10 = new androidx.compose.animation.core.SpringSpec
                r10.<init>(r15, r9, r1)
                r9 = r10
                goto L61
            L60:
                r9 = r15
            L61:
                com.android.compose.ui.util.SpaceVectorConverter r15 = r14.$this_applyToFling
                float r15 = r15.mo825toFloatTH1AsA0$1(r5)
                java.lang.Float r10 = new java.lang.Float
                r10.<init>(r15)
                r14.J$0 = r3
                r14.J$1 = r5
                r14.label = r2
                r11 = 0
                r13 = 8
                r12 = r14
                java.lang.Object r14 = androidx.compose.animation.core.Animatable.animateTo$default(r7, r8, r9, r10, r11, r12, r13)
                if (r14 != r0) goto L7d
            L7c:
                return r0
            L7d:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.effect.BaseContentOverscrollEffect$applyToFling$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseContentOverscrollEffect$applyToFling$3(Function2 function2, long j, BaseContentOverscrollEffect baseContentOverscrollEffect, SpaceVectorConverter spaceVectorConverter, Continuation continuation) {
        super(2, continuation);
        this.$performFling = function2;
        this.$velocity = j;
        this.this$0 = baseContentOverscrollEffect;
        this.$this_applyToFling = spaceVectorConverter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BaseContentOverscrollEffect$applyToFling$3 baseContentOverscrollEffect$applyToFling$3 = new BaseContentOverscrollEffect$applyToFling$3(this.$performFling, this.$velocity, this.this$0, this.$this_applyToFling, continuation);
        baseContentOverscrollEffect$applyToFling$3.L$0 = obj;
        return baseContentOverscrollEffect$applyToFling$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseContentOverscrollEffect$applyToFling$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$performFling, this.$velocity, this.this$0, this.$this_applyToFling, null), 3);
    }
}
