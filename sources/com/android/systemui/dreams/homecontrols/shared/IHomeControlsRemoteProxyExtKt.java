package com.android.systemui.dreams.homecontrols.shared;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IHomeControlsRemoteProxyExtKt {
    public static final Flow getControlsSettings(IHomeControlsRemoteProxy iHomeControlsRemoteProxy) {
        return FlowConflatedKt.conflatedCallbackFlow(new IHomeControlsRemoteProxyExtKt$controlsSettings$1(iHomeControlsRemoteProxy, null));
    }
}
