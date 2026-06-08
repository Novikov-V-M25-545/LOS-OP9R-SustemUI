package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.data.repository.DeviceStateRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RearDisplayStateInteractorImpl {
    public final Flow state;

    public RearDisplayStateInteractorImpl(DisplayRepositoryImpl displayRepositoryImpl, DeviceStateRepositoryImpl deviceStateRepositoryImpl, CoroutineDispatcher coroutineDispatcher) {
        this.state = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.flow(new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1(new Flow[]{deviceStateRepositoryImpl.state, displayRepositoryImpl.displayRepositoryFromLib.getDisplays()}, null, new RearDisplayStateInteractorImpl$state$1(4, null)))), coroutineDispatcher);
    }
}
