package com.android.systemui.statusbar.data.repository;

import com.android.systemui.CoreStartable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarModeRepositoryImpl implements StatusBarModeRepositoryStore, CoreStartable, StatusBarInitializer.StatusBarViewLifecycleListener {
    public final StatusBarModePerDisplayRepositoryImpl defaultDisplay;

    public StatusBarModeRepositoryImpl(int i, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass17 anonymousClass17) {
        this.defaultDisplay = anonymousClass17.create(i);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        this.defaultDisplay.dump(printWriter, strArr);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        return this.defaultDisplay;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object getDefaultDisplay() {
        return this.defaultDisplay;
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public final void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent) {
        this.defaultDisplay.onStatusBarViewInitialized(homeStatusBarComponent);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.defaultDisplay.start();
    }
}
