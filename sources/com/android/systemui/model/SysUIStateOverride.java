package com.android.systemui.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SysUIStateOverride extends SysUiStateImpl {
    public SysUiState defaultDisplayState;
    public SysUIStateOverride$$ExternalSyntheticLambda0 defaultFlagsChangedCallback;
    public int displayId;
    public long lastSentFlags;
    public StateChange override;
    public SysUIStateDispatcher stateDispatcher;

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final void commitUpdate() {
        if (getFlags() != this.lastSentFlags) {
            this.stateDispatcher.dispatchSysUIStateChange(this.displayId, getFlags());
            this.lastSentFlags = getFlags();
        }
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final void destroy() {
        super.destroy();
        SysUIStateDispatcher sysUIStateDispatcher = this.stateDispatcher;
        sysUIStateDispatcher.listeners.remove(new SysUIStateOverride$sam$com_android_systemui_model_SysUiState_SysUiStateCallback$0(this.defaultFlagsChangedCallback));
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final long getFlags() {
        StateChange stateChange = this.override;
        return (this.defaultDisplayState.getFlags() | stateChange.flagsToSet) & (~stateChange.flagsToClear);
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final SysUiState setFlag(long j, boolean z) {
        this.override.setFlag(j, z);
        return this;
    }

    @Override // com.android.systemui.model.SysUiStateImpl
    public final void start() {
        super.start();
        SysUIStateDispatcher sysUIStateDispatcher = this.stateDispatcher;
        sysUIStateDispatcher.listeners.add(new SysUIStateOverride$sam$com_android_systemui_model_SysUiState_SysUiStateCallback$0(this.defaultFlagsChangedCallback));
    }
}
