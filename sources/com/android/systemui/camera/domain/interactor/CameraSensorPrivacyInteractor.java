package com.android.systemui.camera.domain.interactor;

import com.android.systemui.camera.data.repository.CameraSensorPrivacyRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraSensorPrivacyInteractor {
    public final ChannelFlowTransformLatest isEnabled;

    public CameraSensorPrivacyInteractor(CameraSensorPrivacyRepository cameraSensorPrivacyRepository, SelectedUserInteractor selectedUserInteractor) {
        this.isEnabled = FlowKt.transformLatest(selectedUserInteractor.selectedUserInfo, new CameraSensorPrivacyInteractor$special$$inlined$flatMapLatest$1(null, cameraSensorPrivacyRepository));
    }
}
