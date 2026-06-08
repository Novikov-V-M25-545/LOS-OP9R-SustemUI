package com.android.systemui.controls.management;

import android.content.ComponentName;
import com.android.systemui.controls.ControlsServiceInfo;
import java.lang.invoke.VarHandle;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppAdapter$callback$1$onServicesUpdated$1 implements Runnable {
    public /* synthetic */ List $serviceInfos;
    public /* synthetic */ Executor $uiExecutor;
    public /* synthetic */ AppAdapter this$0;

    /* JADX INFO: renamed from: com.android.systemui.controls.management.AppAdapter$callback$1$onServicesUpdated$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements Runnable {
        public /* synthetic */ AppAdapter $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$tmp0.notifyDataSetChanged();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Collator collator = Collator.getInstance(this.this$0.resources.getConfiguration().getLocales().get(0));
        collator.getClass();
        AppAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1 appAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1 = new AppAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1();
        appAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1.$comparator = collator;
        VarHandle.storeStoreFence();
        AppAdapter appAdapter = this.this$0;
        List list = this.$serviceInfos;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ComponentName componentName = ((ControlsServiceInfo) obj).panelActivity;
            if (componentName != null) {
                if (!CollectionsKt.contains(appAdapter.authorizedPanels, componentName != null ? componentName.getPackageName() : null)) {
                }
            }
            arrayList.add(obj);
        }
        appAdapter.listOfServices = CollectionsKt.sortedWith(arrayList, appAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1);
        Executor executor = this.$uiExecutor;
        AppAdapter appAdapter2 = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = appAdapter2;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass2);
    }
}
