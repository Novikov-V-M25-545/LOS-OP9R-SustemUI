package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenUserActionsViewModel extends UserActionsViewModel {
    public CommunalInteractor communalInteractor;
    public DeviceEntryInteractor deviceEntryInteractor;
    public ShadeInteractor shadeInteractor;
    public ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenUserActionsViewModel$hydrateActions$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ UserActionsViewModel$$ExternalSyntheticLambda0 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public final Object hydrateActions(UserActionsViewModel$$ExternalSyntheticLambda0 userActionsViewModel$$ExternalSyntheticLambda0, Continuation continuation) {
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(((ShadeInteractorImpl) this.shadeInteractor).isShadeTouchable, new LockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1(null, this));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = userActionsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Object objCollect = channelFlowTransformLatestTransformLatest.collect(anonymousClass3, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
