package com.android.systemui.statusbar.data.repository;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.events.PrivacyDotWindowController;
import com.android.systemui.statusbar.events.PrivacyDotWindowController$stop$1;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotWindowControllerStoreImpl extends StatusBarPerDisplayStoreImpl {
    public DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;
    public Class instanceClass;
    public PrivacyDotViewControllerStore privacyDotViewControllerStore;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass174 windowControllerFactory;

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        PrivacyDotViewController privacyDotViewController;
        if (i == 0) {
            throw new IllegalArgumentException("This class should only be used for connected displays");
        }
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2024);
        if (displayWindowProperties == null || (privacyDotViewController = (PrivacyDotViewController) this.privacyDotViewControllerStore.forDisplay(i)) == null) {
            return null;
        }
        return this.windowControllerFactory.create(i, privacyDotViewController, displayWindowProperties.windowManager, displayWindowProperties.layoutInflater);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        PrivacyDotWindowController privacyDotWindowController = (PrivacyDotWindowController) obj;
        Executor executor = privacyDotWindowController.uiExecutor;
        PrivacyDotWindowController$stop$1 privacyDotWindowController$stop$1 = new PrivacyDotWindowController$stop$1(0);
        privacyDotWindowController$stop$1.this$0 = privacyDotWindowController;
        VarHandle.storeStoreFence();
        executor.execute(privacyDotWindowController$stop$1);
    }
}
