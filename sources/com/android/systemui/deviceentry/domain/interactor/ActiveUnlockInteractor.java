package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.TrustInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActiveUnlockInteractor {
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 activeUnlockAllowed;
    public final ReadonlyStateFlow canRunActiveUnlock;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 currentUserActiveUnlockEnabled;

    public ActiveUnlockInteractor(CoroutineScope coroutineScope, SelectedUserInteractor selectedUserInteractor, DeviceUnlockedInteractor deviceUnlockedInteractor, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, TrustInteractor trustInteractor) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = trustInteractor.isCurrentUserActiveUnlockEnabled;
        this.currentUserActiveUnlockEnabled = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        this.activeUnlockAllowed = FlowKt.combine(selectedUserInteractor.isUserSwitching, deviceUnlockedInteractor.deviceUnlockStatus, deviceEntryBiometricsAllowedInteractor.isFingerprintAuthCurrentlyAllowed, new ActiveUnlockInteractor$activeUnlockAllowed$1(4, null));
        this.canRunActiveUnlock = FlowKt.stateIn(FlowKt.transformLatest(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1, new ActiveUnlockInteractor$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
    }
}
