package com.android.systemui.controls.management;

import com.android.systemui.controls.management.ControlsListingController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppAdapter$callback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ Executor $backgroundExecutor;
    public /* synthetic */ Executor $uiExecutor;
    public /* synthetic */ AppAdapter this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        Executor executor = this.$backgroundExecutor;
        AppAdapter appAdapter = this.this$0;
        Executor executor2 = this.$uiExecutor;
        AppAdapter$callback$1$onServicesUpdated$1 appAdapter$callback$1$onServicesUpdated$1 = new AppAdapter$callback$1$onServicesUpdated$1();
        appAdapter$callback$1$onServicesUpdated$1.this$0 = appAdapter;
        appAdapter$callback$1$onServicesUpdated$1.$serviceInfos = list;
        appAdapter$callback$1$onServicesUpdated$1.$uiExecutor = executor2;
        VarHandle.storeStoreFence();
        executor.execute(appAdapter$callback$1$onServicesUpdated$1);
    }
}
