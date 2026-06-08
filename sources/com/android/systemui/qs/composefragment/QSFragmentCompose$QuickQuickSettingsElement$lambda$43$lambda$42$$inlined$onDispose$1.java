package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.DisposableEffectResult;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ QSFragmentCompose this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        StateFlowImpl stateFlowImpl = this.this$0.qqsVisible;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }
}
