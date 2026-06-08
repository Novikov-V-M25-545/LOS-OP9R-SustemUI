package com.android.systemui.util.service;

import com.android.systemui.util.service.ObservableServiceConnection;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ObservableServiceConnection observableServiceConnection = this.f$0;
        ObservableServiceConnection.Callback callback = (ObservableServiceConnection.Callback) obj;
        switch (i) {
            case 0:
                callback.onConnected(observableServiceConnection.mProxy);
                break;
            default:
                callback.onDisconnected(((Integer) observableServiceConnection.mLastDisconnectReason.get()).intValue());
                break;
        }
    }
}
