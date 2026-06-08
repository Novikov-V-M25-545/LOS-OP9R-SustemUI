package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorSet;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SystemStatusAnimationSchedulerImpl$startAnimationLifecycle$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ StatusEvent $event;
    int label;
    final /* synthetic */ SystemStatusAnimationSchedulerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemStatusAnimationSchedulerImpl$startAnimationLifecycle$1(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl, StatusEvent statusEvent, Continuation continuation) {
        super(2, continuation);
        this.this$0 = systemStatusAnimationSchedulerImpl;
        this.$event = statusEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SystemStatusAnimationSchedulerImpl$startAnimationLifecycle$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SystemStatusAnimationSchedulerImpl$startAnimationLifecycle$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = this.this$0;
            systemStatusAnimationSchedulerImpl.getClass();
            Assert.isMainThread();
            if (systemStatusAnimationSchedulerImpl.hasPersistentDot) {
                ((StatusBarWindowControllerImpl) ((StatusBarWindowController) systemStatusAnimationSchedulerImpl.statusBarWindowControllerStore.getDefaultDisplay())).setForceStatusBarVisible("SystemStatusAnimSchedule#runChipAppearAnimation", true);
            }
            StateFlowImpl stateFlowImpl = systemStatusAnimationSchedulerImpl._animationState;
            SystemEventAnimationState systemEventAnimationState = SystemEventAnimationState.AnimatingIn;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, systemEventAnimationState);
            ArrayList arrayList = new ArrayList();
            Iterator it = systemStatusAnimationSchedulerImpl.listeners.iterator();
            while (it.hasNext()) {
                Animator animatorOnSystemEventAnimationBegin = ((SystemStatusAnimationCallback) it.next()).onSystemEventAnimationBegin();
                if (animatorOnSystemEventAnimationBegin != null) {
                    arrayList.add(animatorOnSystemEventAnimationBegin);
                }
            }
            arrayList.add(systemStatusAnimationSchedulerImpl.chipAnimationController.onSystemEventAnimationBegin());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            if (animatorSet.getTotalDuration() > 500) {
                throw new IllegalStateException("System animation total length exceeds budget. Expected: 500, actual: " + animatorSet.getTotalDuration());
            }
            SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 = new SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1(0);
            systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1.this$0 = systemStatusAnimationSchedulerImpl;
            VarHandle.storeStoreFence();
            animatorSet.addListener(systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1);
            animatorSet.start();
            SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl2 = this.this$0;
            StatusEvent statusEvent = this.$event;
            systemStatusAnimationSchedulerImpl2.getClass();
            String contentDescription = statusEvent.getContentDescription();
            if (contentDescription != null && statusEvent.getShouldAnnounceAccessibilityEvent()) {
                systemStatusAnimationSchedulerImpl2.chipAnimationController.announceForAccessibility(contentDescription);
            }
            this.label = 1;
            if (DelayKt.delay(3500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SystemStatusAnimationSchedulerImpl.access$runChipDisappearAnimation(this.this$0);
        return Unit.INSTANCE;
    }
}
