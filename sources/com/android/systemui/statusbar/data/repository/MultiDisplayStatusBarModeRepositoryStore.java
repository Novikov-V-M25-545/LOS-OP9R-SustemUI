package com.android.systemui.statusbar.data.repository;

import android.view.View;
import android.window.DesktopExperienceFlags;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider$layoutListener$1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarModeRepositoryStore extends StatusBarPerDisplayStoreImpl implements StatusBarModeRepositoryStore {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass17 factory;
    public final Class instanceClass;

    public MultiDisplayStatusBarModeRepositoryStore(CoroutineScope coroutineScope, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass17 anonymousClass17, DisplayRepositoryImpl displayRepositoryImpl) {
        super(coroutineScope, displayRepositoryImpl);
        this.factory = anonymousClass17;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.".toString());
        }
        this.instanceClass = StatusBarModePerDisplayRepository.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarModePerDisplayRepositoryImpl statusBarModePerDisplayRepositoryImplCreate = this.factory.create(i);
        statusBarModePerDisplayRepositoryImplCreate.start();
        return statusBarModePerDisplayRepositoryImplCreate;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        StatusBarModePerDisplayRepositoryImpl statusBarModePerDisplayRepositoryImpl = (StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) obj);
        statusBarModePerDisplayRepositoryImpl.isStarted = false;
        StatusBarBoundsProvider statusBarBoundsProvider = statusBarModePerDisplayRepositoryImpl.statusBarBoundsProvider;
        if (statusBarBoundsProvider != null) {
            statusBarBoundsProvider.isStarted = false;
            View view = statusBarBoundsProvider.startSideContent;
            StatusBarBoundsProvider$layoutListener$1 statusBarBoundsProvider$layoutListener$1 = statusBarBoundsProvider.layoutListener;
            view.removeOnLayoutChangeListener(statusBarBoundsProvider$layoutListener$1);
            statusBarBoundsProvider.endSideContent.removeOnLayoutChangeListener(statusBarBoundsProvider$layoutListener$1);
        }
        statusBarModePerDisplayRepositoryImpl.commandQueue.removeCallback((CommandQueue.Callbacks) statusBarModePerDisplayRepositoryImpl.commandQueueCallback);
    }
}
