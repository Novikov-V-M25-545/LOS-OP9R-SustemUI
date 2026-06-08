package com.android.systemui.shade;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationPanelUnfoldAnimationController this$0;

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ NotificationPanelUnfoldAnimationController this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((ScopedUnfoldTransitionProgressProvider) this.this$0.scopedProgressProvider$delegate.getValue()).setReadyToHandleTransition(((Number) obj).intValue() == 0);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1(NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationPanelUnfoldAnimationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((NotificationPanelUnfoldAnimationController$listenForShadeDisplayChanges$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        ((ScopedUnfoldTransitionProgressProvider) this.this$0.scopedProgressProvider$delegate.getValue()).setReadyToHandleTransition(((Number) ((ShadeDisplaysInteractorImpl) this.this$0.shadeDisplaysInteractor.get()).displayId.getValue()).intValue() == 0);
        StateFlowImpl stateFlowImpl = ((ShadeDisplaysInteractorImpl) this.this$0.shadeDisplaysInteractor.get()).displayId;
        NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = notificationPanelUnfoldAnimationController;
        VarHandle.storeStoreFence();
        this.label = 1;
        stateFlowImpl.collect(anonymousClass1, this);
        return coroutineSingletons;
    }
}
