package com.android.systemui.statusbar.dagger;

import android.content.Context;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarModule_Companion_ContentInsetsProviderFactory implements Provider {
    public static StatusBarContentInsetsProviderImpl contentInsetsProvider(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass10 anonymousClass10, Context context, ConfigurationController configurationController, PerDisplayRepository perDisplayRepository) {
        Object obj = perDisplayRepository.get(0);
        obj.getClass();
        return anonymousClass10.create(context, configurationController, ((ReferenceSysUIDisplaySubcomponent) obj).getSysUICutoutProvider());
    }
}
