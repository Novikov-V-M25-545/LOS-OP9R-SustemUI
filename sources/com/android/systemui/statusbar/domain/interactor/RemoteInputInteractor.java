package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.RemoteInputRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputInteractor {
    public final Flow isRemoteInputActive;
    public final RemoteInputRepositoryImpl remoteInputRepository;
    public final RemoteInputInteractor$special$$inlined$mapNotNull$1 remoteInputRowBottomBound;

    public RemoteInputInteractor(RemoteInputRepositoryImpl remoteInputRepositoryImpl) {
        this.remoteInputRepository = remoteInputRepositoryImpl;
        this.isRemoteInputActive = remoteInputRepositoryImpl.isRemoteInputActive;
        StateFlowImpl stateFlowImpl = remoteInputRepositoryImpl.remoteInputRowBottomBound;
        RemoteInputInteractor$special$$inlined$mapNotNull$1 remoteInputInteractor$special$$inlined$mapNotNull$1 = new RemoteInputInteractor$special$$inlined$mapNotNull$1();
        remoteInputInteractor$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.remoteInputRowBottomBound = remoteInputInteractor$special$$inlined$mapNotNull$1;
    }
}
