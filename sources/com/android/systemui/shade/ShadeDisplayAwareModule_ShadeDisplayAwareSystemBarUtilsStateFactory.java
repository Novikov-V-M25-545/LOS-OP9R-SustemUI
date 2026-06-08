package com.android.systemui.shade;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ShadeDisplayAwareSystemBarUtilsStateFactory implements Provider {
    public static SystemBarUtilsState shadeDisplayAwareSystemBarUtilsState(Context context, ConfigurationController configurationController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass94 anonymousClass94) {
        return anonymousClass94.create(context, configurationController);
    }
}
