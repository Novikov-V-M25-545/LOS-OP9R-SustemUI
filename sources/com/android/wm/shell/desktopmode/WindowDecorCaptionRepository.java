package com.android.wm.shell.desktopmode;

import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorCaptionRepository {
    public SharedFlowImpl _appToWebUsageFlow;
    public SharedFlowImpl _captionStateFlow;
    public SharedFlowImpl appToWebUsageFlow;
    public SharedFlowImpl captionStateFlow;

    public final void notifyCaptionChanged(CaptionState captionState) {
        this._captionStateFlow.tryEmit(captionState);
    }
}
