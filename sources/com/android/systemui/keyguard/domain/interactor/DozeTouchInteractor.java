package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeTouchInteractor {
    public final ChannelFlowTransformLatest deviceEntryIconLongPressEnabledInAod;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 inAodDeferment;
    public final StateFlowImpl isUnlocked;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 shouldInterceptTouches;
    public final DozeTouchInteractor$special$$inlined$map$1 toDozeTransitionModel;

    public DozeTouchInteractor(KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor) {
        Flow flow = keyguardInteractor.dozeTransitionModel;
        DozeTouchInteractor$special$$inlined$map$1 dozeTouchInteractor$special$$inlined$map$1 = new DozeTouchInteractor$special$$inlined$map$1();
        dozeTouchInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.toDozeTransitionModel = dozeTouchInteractor$special$$inlined$map$1;
        this.isUnlocked = keyguardInteractor.hasTrust;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled, new DozeTouchInteractor$special$$inlined$flatMapLatest$1(null, this, deviceEntryUdfpsInteractor));
        this.deviceEntryIconLongPressEnabledInAod = channelFlowTransformLatestTransformLatest;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(dozeTouchInteractor$special$$inlined$map$1, powerInteractor.dozeScreenState, new DozeTouchInteractor$inAodDeferment$1(3, null));
        this.inAodDeferment = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.shouldInterceptTouches = FlowKt.combine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, dozeTouchInteractor$special$$inlined$map$1, channelFlowTransformLatestTransformLatest, new DozeTouchInteractor$shouldInterceptTouches$1(4, null));
    }
}
