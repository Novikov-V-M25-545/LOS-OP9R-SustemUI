package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationContainerInteractor extends ExclusiveActivatable {
    public final HeadsUpNotificationInteractor headsUpNotificationInteractor;
    public final ShadeInteractor shadeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.domain.interactor.NotificationContainerInteractor$onActivated$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ NotificationContainerInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.headsUpNotificationInteractor.headsUpRepository.unpinAll();
            return Unit.INSTANCE;
        }
    }

    public NotificationContainerInteractor(ShadeInteractor shadeInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor) {
        this.shadeInteractor = shadeInteractor;
        this.headsUpNotificationInteractor = headsUpNotificationInteractor;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public final Object onActivated(Continuation continuation) throws Throwable {
        SafeFlow safeFlowPairwise = FlowKt.pairwise(((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.isAnyExpanded());
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        NotificationContainerInteractor$onActivated$$inlined$filter$1$2 notificationContainerInteractor$onActivated$$inlined$filter$1$2 = new NotificationContainerInteractor$onActivated$$inlined$filter$1$2();
        notificationContainerInteractor$onActivated$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass3;
        VarHandle.storeStoreFence();
        Object objCollect = safeFlowPairwise.collect(notificationContainerInteractor$onActivated$$inlined$filter$1$2, continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? objCollect : unit;
    }
}
