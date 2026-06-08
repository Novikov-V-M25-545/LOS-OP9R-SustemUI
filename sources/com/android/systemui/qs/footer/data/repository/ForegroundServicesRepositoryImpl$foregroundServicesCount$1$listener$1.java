package com.android.systemui.qs.footer.data.repository;

import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onNumberOfPackagesChanged(int i) {
        ForegroundServicesRepositoryImpl$foregroundServicesCount$1.invokeSuspend$updateState(this.$$this$conflatedCallbackFlow, i);
    }
}
