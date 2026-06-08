package com.android.systemui.statusbar.phone;

import android.content.Context;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayAutoHideControllerStore extends StatusBarPerDisplayStoreImpl implements AutoHideControllerStore {
    public final AutoHideControllerImpl.Factory autoHideControllerFactory;
    public final DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;
    public final Class instanceClass;

    public MultiDisplayAutoHideControllerStore(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl, AutoHideControllerImpl.Factory factory) {
        super(coroutineScope, displayRepositoryImpl);
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepositoryImpl;
        this.autoHideControllerFactory = factory;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        this.instanceClass = AutoHideController.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
        if (displayWindowProperties == null) {
            return null;
        }
        Context context = displayWindowProperties.context;
        AutoHideControllerImpl.Factory factory = this.autoHideControllerFactory;
        return new AutoHideControllerImpl(context, factory.mHandler, factory.mIWindowManager);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        AutoHideControllerImpl autoHideControllerImpl = (AutoHideControllerImpl) ((AutoHideController) obj);
        autoHideControllerImpl.mHandler.removeCallbacks(autoHideControllerImpl.mAutoHide);
    }
}
