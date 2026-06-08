package com.android.systemui.statusbar.notification.collection.coordinator;

import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = originalUnseenKeyguardCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2 originalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2 = new OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2(this.this$0, continuation);
        originalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2.Z$0 = ((Boolean) obj).booleanValue();
        return originalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((OriginalUnseenKeyguardCoordinator$trackUnseenFilterSettingChanges$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (z != originalUnseenKeyguardCoordinator.unseenFilterEnabled) {
            originalUnseenKeyguardCoordinator.unseenFilterEnabled = z;
            originalUnseenKeyguardCoordinator.unseenNotifFilter.invalidateList("unseen setting changed");
        }
        if (z) {
            OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator2 = this.this$0;
            this.Z$0 = z;
            this.label = 1;
            StateFlow stateFlow = originalUnseenKeyguardCoordinator2.keyguardTransitionInteractor.transitionState;
            OriginalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2 originalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2 = new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2();
            originalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2.$this_unsafeTransform$inlined = stateFlow;
            VarHandle.storeStoreFence();
            Object objCollectLatest = FlowKt.collectLatest(FlowKt.onEach(FlowKt.distinctUntilChanged(originalUnseenKeyguardCoordinator$trackSeenNotifications$$inlined$map$2), new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$isKeyguardPresentFlow$3(originalUnseenKeyguardCoordinator2, null)), new OriginalUnseenKeyguardCoordinator$trackSeenNotifications$2(originalUnseenKeyguardCoordinator2, new LinkedHashSet(), null), this);
            if (objCollectLatest != coroutineSingletons) {
                objCollectLatest = unit;
            }
            if (objCollectLatest == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
