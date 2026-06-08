package com.android.systemui.process.domain.interactor;

import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProcessInteractor {
    public final Flow processUserReady;
    public final ProcessWrapper processWrapper;

    public ProcessInteractor(UserRepositoryImpl userRepositoryImpl, ProcessWrapper processWrapper, CoroutineDispatcher coroutineDispatcher) {
        this.processWrapper = processWrapper;
        this.processUserReady = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(userRepositoryImpl.userInfos, new ProcessInteractor$processUserReady$1(this, null)), coroutineDispatcher);
    }
}
