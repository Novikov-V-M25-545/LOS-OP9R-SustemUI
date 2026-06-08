package com.android.systemui.statusbar.phone.dagger;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.statusbar.core.StatusBarInitializerImpl;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationControllerStore;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPhoneModule_Companion_StatusBarInitializerImplFactory implements Provider {
    public static StatusBarInitializerImpl statusBarInitializerImpl(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass147 anonymousClass147, StatusBarWindowControllerStore statusBarWindowControllerStore, StatusBarModeRepositoryStore statusBarModeRepositoryStore, StatusBarConfigurationControllerStore statusBarConfigurationControllerStore, PerDisplayRepository perDisplayRepository) {
        Object obj = perDisplayRepository.get(0);
        obj.getClass();
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) obj;
        return anonymousClass147.create((StatusBarWindowController) statusBarWindowControllerStore.getDefaultDisplay(), (StatusBarModePerDisplayRepository) statusBarModeRepositoryStore.getDefaultDisplay(), (StatusBarConfigurationController) statusBarConfigurationControllerStore.getDefaultDisplay(), referenceSysUIDisplaySubcomponent.getStatusBarFragmentProvider(), referenceSysUIDisplaySubcomponent.getStatusBarRootFactory(), referenceSysUIDisplaySubcomponent.getHomeStatusBarComponentFactory());
    }
}
