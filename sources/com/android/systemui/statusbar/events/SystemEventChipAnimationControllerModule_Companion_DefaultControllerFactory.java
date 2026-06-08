package com.android.systemui.statusbar.events;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SystemEventChipAnimationControllerModule_Companion_DefaultControllerFactory implements Provider {
    public static SystemEventChipAnimationControllerImpl defaultController(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass176 anonymousClass176, Context context, StatusBarWindowControllerStore statusBarWindowControllerStore, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore) {
        return anonymousClass176.create(context, (StatusBarWindowController) statusBarWindowControllerStore.getDefaultDisplay(), (StatusBarContentInsetsProvider) statusBarContentInsetsProviderStore.getDefaultDisplay());
    }
}
