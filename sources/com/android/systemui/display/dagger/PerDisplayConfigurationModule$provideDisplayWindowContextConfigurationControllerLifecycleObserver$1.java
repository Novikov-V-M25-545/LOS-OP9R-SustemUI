package com.android.systemui.display.dagger;

import com.android.systemui.common.ui.WindowContextConfigurationControllerImpl;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PerDisplayConfigurationModule$provideDisplayWindowContextConfigurationControllerLifecycleObserver$1 implements SystemUIDisplaySubcomponent$LifecycleListener {
    public /* synthetic */ Lazy $displayConfigurationController;
    public /* synthetic */ int $displayId;

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener
    public final void start() {
        if (this.$displayId != 0) {
            WindowContextConfigurationControllerImpl windowContextConfigurationControllerImpl = (WindowContextConfigurationControllerImpl) this.$displayConfigurationController.get();
            windowContextConfigurationControllerImpl.windowContext.registerComponentCallbacks(windowContextConfigurationControllerImpl.componentCallback);
        }
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener
    public final void stop() {
        if (this.$displayId != 0) {
            WindowContextConfigurationControllerImpl windowContextConfigurationControllerImpl = (WindowContextConfigurationControllerImpl) this.$displayConfigurationController.get();
            windowContextConfigurationControllerImpl.windowContext.unregisterComponentCallbacks(windowContextConfigurationControllerImpl.componentCallback);
        }
    }
}
