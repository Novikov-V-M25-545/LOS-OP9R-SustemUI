package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppHandleRepositoryFactory implements Provider {
    public static WindowDecorCaptionRepository provideAppHandleRepository() {
        WindowDecorCaptionRepository windowDecorCaptionRepository = new WindowDecorCaptionRepository();
        SharedFlowImpl sharedFlowImplMutableSharedFlow = SharedFlowKt.MutableSharedFlow(2, 5, BufferOverflow.DROP_OLDEST);
        windowDecorCaptionRepository._captionStateFlow = sharedFlowImplMutableSharedFlow;
        windowDecorCaptionRepository.captionStateFlow = sharedFlowImplMutableSharedFlow;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        windowDecorCaptionRepository._appToWebUsageFlow = sharedFlowImplMutableSharedFlow$default;
        windowDecorCaptionRepository.appToWebUsageFlow = sharedFlowImplMutableSharedFlow$default;
        VarHandle.storeStoreFence();
        return windowDecorCaptionRepository;
    }
}
