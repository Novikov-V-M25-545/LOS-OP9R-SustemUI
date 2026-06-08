package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.util.kotlin.Utils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SharedNotificationContainerViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SharedNotificationContainerViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SharedNotificationContainerViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowExtKt.traceAs(FlowKt.combine(sharedNotificationContainerViewModel.isOnLockscreenWithoutShade, (StateFlow) sharedNotificationContainerViewModel.keyguardInteractor.notificationContainerBounds$delegate.getValue(), sharedNotificationContainerViewModel.paddingTopDimen, FlowKt.onStart(Utils.Companion.sample(sharedNotificationContainerViewModel.interactor.topPosition, sharedNotificationContainerViewModel.keyguardTransitionInteractor.isInTransition, ((ShadeInteractorImpl) sharedNotificationContainerViewModel.shadeInteractor).baseShadeInteractor.getQsExpansion()), new SharedNotificationContainerViewModel$bounds$2$1(2, null)), new SharedNotificationContainerViewModel$bounds$2$2(5, null)), "bounds"), coroutineScope, SharingStarted.Companion.Lazily, new NotificationContainerBounds());
                sharedNotificationContainerViewModel.dumpValue("bounds", readonlyStateFlowStateIn);
                return readonlyStateFlowStateIn;
            default:
                SharedNotificationContainerViewModel sharedNotificationContainerViewModel2 = this.f$0;
                sharedNotificationContainerViewModel2.mediaDataManager.removeListener((SharedNotificationContainerViewModel$hasActiveMedia$1$listener$1) this.f$1);
                return Unit.INSTANCE;
        }
    }
}
