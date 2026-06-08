package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.service.ObservableServiceConnection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteHomeControlsDataSourceDelegator$callback$1 implements ObservableServiceConnection.Callback {
    public /* synthetic */ RemoteHomeControlsDataSourceDelegator this$0;

    @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
    public final void onConnected(HomeControlsRemoteProxy homeControlsRemoteProxy) {
        RemoteHomeControlsDataSourceDelegator remoteHomeControlsDataSourceDelegator = this.this$0;
        Logger.d$default(remoteHomeControlsDataSourceDelegator.logger, "Service connected", null, 2, null);
        remoteHomeControlsDataSourceDelegator.proxyState.setValue(homeControlsRemoteProxy);
    }

    @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
    public final void onDisconnected(int i) {
        RemoteHomeControlsDataSourceDelegator remoteHomeControlsDataSourceDelegator = this.this$0;
        DreamLogger dreamLogger = remoteHomeControlsDataSourceDelegator.logger;
        RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0 remoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0 = new RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, remoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        dreamLogger.getBuffer().commit(logMessageObtain);
        remoteHomeControlsDataSourceDelegator.proxyState.setValue(null);
    }
}
