package com.android.systemui.statusbar.policy.profile.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.statusbar.policy.profile.data.repository.impl.ManagedProfileRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ManagedProfileInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 currentProfileInfo;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 shouldShowProfileInfo;

    public ManagedProfileInteractor(ManagedProfileRepositoryImpl managedProfileRepositoryImpl, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(deviceEntryInteractor.isDeviceEntered(), keyguardTransitionInteractor.currentKeyguardState, new ManagedProfileInteractor$shouldShowProfileInfo$1(3, null));
        this.shouldShowProfileInfo = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.currentProfileInfo = FlowKt.flowCombine(managedProfileRepositoryImpl.currentProfileInfo, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new ManagedProfileInteractor$currentProfileInfo$1(3, null));
    }
}
