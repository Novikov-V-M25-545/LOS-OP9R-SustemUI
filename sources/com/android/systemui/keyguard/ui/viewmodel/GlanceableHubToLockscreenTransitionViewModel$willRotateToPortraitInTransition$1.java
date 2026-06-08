package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1 extends SuspendLambda implements Function4 {
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1 glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1 = new GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1(4, (Continuation) obj4);
        glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.L$0 = (FlowCollector) obj;
        glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.Z$0 = zBooleanValue;
        glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.Z$1 = zBooleanValue2;
        return glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                Boolean boolValueOf = Boolean.valueOf(z2);
                this.L$0 = null;
                this.Z$0 = z;
                this.Z$1 = z2;
                this.label = 1;
                if (flowCollector.emit(boolValueOf, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
