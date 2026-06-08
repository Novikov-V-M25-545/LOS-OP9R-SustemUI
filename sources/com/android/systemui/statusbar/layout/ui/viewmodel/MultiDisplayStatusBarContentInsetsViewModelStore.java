package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarContentInsetsViewModelStore extends StatusBarPerDisplayStoreImpl implements StatusBarContentInsetsViewModelStore {
    public final Class instanceClass;
    public final StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore;

    public MultiDisplayStatusBarContentInsetsViewModelStore(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore) {
        super(coroutineScope, displayRepositoryImpl);
        this.statusBarContentInsetsProviderStore = statusBarContentInsetsProviderStore;
        this.instanceClass = StatusBarContentInsetsViewModel.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = (StatusBarContentInsetsProvider) this.statusBarContentInsetsProviderStore.forDisplay(i);
        if (statusBarContentInsetsProvider == null) {
            return null;
        }
        return new StatusBarContentInsetsViewModel(statusBarContentInsetsProvider);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }
}
