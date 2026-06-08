package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ FunctionReferenceImpl $onResult;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
        AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl = controlsUiControllerImpl.authorizedPanelsRepository;
        Set<String> stringSet = authorizedPanelsRepositoryImpl.instantiateSharedPrefs(((UserTrackerImpl) authorizedPanelsRepositoryImpl.userTracker).getUserHandle()).getStringSet("authorized_panels", EmptySet.INSTANCE);
        stringSet.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) it.next();
            int i = controlsServiceInfo.serviceInfo.applicationInfo.uid;
            CharSequence charSequenceLoadLabel = controlsServiceInfo.loadLabel();
            Drawable drawableLoadIcon = controlsServiceInfo.loadIcon();
            ComponentName componentName = controlsServiceInfo.componentName;
            arrayList.add(new SelectionItem(charSequenceLoadLabel, "", drawableLoadIcon, componentName, i, stringSet.contains(componentName.getPackageName()) ? controlsServiceInfo.panelActivity : null));
        }
        DelayableExecutor delayableExecutor = controlsUiControllerImpl.uiExecutor;
        FunctionReferenceImpl functionReferenceImpl = this.$onResult;
        ControlsUiControllerImpl$createPanelView$1 controlsUiControllerImpl$createPanelView$1 = new ControlsUiControllerImpl$createPanelView$1(1);
        controlsUiControllerImpl$createPanelView$1.this$0 = controlsUiControllerImpl;
        controlsUiControllerImpl$createPanelView$1.$pendingIntent = arrayList;
        controlsUiControllerImpl$createPanelView$1.$container = functionReferenceImpl;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(controlsUiControllerImpl$createPanelView$1);
    }
}
