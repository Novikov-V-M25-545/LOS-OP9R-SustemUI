package com.android.systemui.unfold;

import android.os.Trace;
import com.android.systemui.util.kotlin.SuspendKt;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldLightRevealOverlayAnimation$init$4$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isFolded;
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
            super(1, continuation);
            this.this$0 = foldLightRevealOverlayAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation;
            int iNextInt;
            long j;
            String str;
            int i;
            int i2;
            int i3;
            int i4;
            long j2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i5 = this.label;
            Unit unit = Unit.INSTANCE;
            if (i5 != 0) {
                if (i5 == 1) {
                    int i6 = this.I$3;
                    int i7 = this.I$2;
                    int i8 = this.I$1;
                    long j3 = this.J$0;
                    int i9 = this.I$0;
                    String str2 = (String) this.L$3;
                    foldLightRevealOverlayAnimation = (FoldLightRevealOverlayAnimation) this.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        iNextInt = i7;
                        i2 = i8;
                        j = j3;
                        i3 = i9;
                        i = i6;
                        str = str2;
                    } catch (Throwable th) {
                        th = th;
                        i4 = i7;
                        j2 = j3;
                        str = str2;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = this.I$2;
                    j2 = this.J$0;
                    str = (String) this.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Trace.asyncTraceForTrackEnd(j2, str, i4);
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                Trace.asyncTraceForTrackEnd(j2, str, i4);
                throw th;
            }
            ResultKt.throwOnFailure(obj);
            foldLightRevealOverlayAnimation = this.this$0;
            iNextInt = ThreadLocalRandom.current().nextInt();
            j = 4096;
            str = "FoldLightRevealOverlayAnimation";
            Trace.asyncTraceForTrackBegin(4096L, "FoldLightRevealOverlayAnimation", "prepareAndPlayFoldAnimation()", iNextInt);
            try {
                FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1 foldLightRevealOverlayAnimation$init$4$2$1$1$1$1 = new FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1(foldLightRevealOverlayAnimation, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = foldLightRevealOverlayAnimation;
                this.L$3 = "FoldLightRevealOverlayAnimation";
                this.L$4 = null;
                i = 0;
                this.I$0 = 0;
                this.J$0 = 4096L;
                this.I$1 = 0;
                this.I$2 = iNextInt;
                this.I$3 = 0;
                this.label = 1;
                if (TimeoutKt.withTimeout(2000L, foldLightRevealOverlayAnimation$init$4$2$1$1$1$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i2 = 0;
                i3 = 0;
            } catch (Throwable th3) {
                th = th3;
                i4 = iNextInt;
                j2 = j;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = str;
            this.L$3 = null;
            this.L$4 = null;
            this.I$0 = i3;
            this.J$0 = j;
            this.I$1 = i2;
            this.I$2 = iNextInt;
            this.I$3 = i;
            this.label = 2;
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = foldLightRevealOverlayAnimation.controller;
            if (fullscreenLightRevealAnimationController == null) {
                fullscreenLightRevealAnimationController = null;
            }
            Object objTrackCuj = foldLightRevealOverlayAnimation.trackCuj(105, fullscreenLightRevealAnimationController.scrimView, new FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2(foldLightRevealOverlayAnimation, null), this);
            if (objTrackCuj != coroutineSingletons) {
                objTrackCuj = unit;
            }
            if (objTrackCuj != coroutineSingletons) {
                i4 = iNextInt;
                j2 = j;
                Trace.asyncTraceForTrackEnd(j2, str, i4);
                return unit;
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        int label;
        final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
            super(1, continuation);
            this.this$0 = foldLightRevealOverlayAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation = this.this$0;
                this.label = 1;
                if (FoldLightRevealOverlayAnimation.access$waitForGoToSleep(foldLightRevealOverlayAnimation, this) == coroutineSingletons) {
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
    public FoldLightRevealOverlayAnimation$init$4$2$1(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
        this.$isFolded = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FoldLightRevealOverlayAnimation$init$4$2$1(this.this$0, this.$isFolded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldLightRevealOverlayAnimation$init$4$2$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowAreAnimationsEnabled = this.this$0.animationStatusRepository.areAnimationsEnabled();
            this.label = 1;
            obj = FlowKt.first(this, flowAreAnimationsEnabled);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue() && this.$isFolded) {
            Function1[] function1Arr = {new AnonymousClass1(this.this$0, null), new AnonymousClass2(this.this$0, null)};
            this.label = 2;
            if (SuspendKt.race(function1Arr, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
