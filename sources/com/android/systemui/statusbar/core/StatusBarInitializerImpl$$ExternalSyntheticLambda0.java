package com.android.systemui.statusbar.core;

import android.view.ViewGroup;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.wm.shell.R;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarInitializerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ StatusBarInitializerImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarInitializerImpl statusBarInitializerImpl = this.f$0;
        HomeStatusBarComponent homeStatusBarComponentCreate = statusBarInitializerImpl.componentFactory.create((PhoneStatusBarView) ((ViewGroup) obj).findViewById(R.id.status_bar), statusBarInitializerImpl.statusBarConfigurationController, statusBarInitializerImpl.statusBarWindowController);
        DaggerReferenceGlobalRootComponent.HomeStatusBarComponentImpl homeStatusBarComponentImpl = (DaggerReferenceGlobalRootComponent.HomeStatusBarComponentImpl) homeStatusBarComponentCreate;
        homeStatusBarComponentImpl.init();
        StatusBarInitializer.OnStatusBarViewUpdatedListener onStatusBarViewUpdatedListener = statusBarInitializerImpl.statusBarViewUpdatedListener;
        if (onStatusBarViewUpdatedListener != null) {
            onStatusBarViewUpdatedListener.onStatusBarViewUpdated(homeStatusBarComponentImpl.getPhoneStatusBarViewController(), homeStatusBarComponentImpl.getPhoneStatusBarTransitions());
        }
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            ((StatusBarModePerDisplayRepositoryImpl) statusBarInitializerImpl.statusBarModePerDisplayRepository).onStatusBarViewInitialized(homeStatusBarComponentCreate);
        }
        Iterator it = statusBarInitializerImpl.lifecycleListeners.iterator();
        while (it.hasNext()) {
            ((StatusBarInitializer.StatusBarViewLifecycleListener) it.next()).onStatusBarViewInitialized(homeStatusBarComponentCreate);
        }
        statusBarInitializerImpl.component = homeStatusBarComponentCreate;
        return Unit.INSTANCE;
    }
}
