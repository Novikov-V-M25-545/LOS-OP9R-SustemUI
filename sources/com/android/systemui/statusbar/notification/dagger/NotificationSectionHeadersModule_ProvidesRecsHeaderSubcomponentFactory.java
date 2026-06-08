package com.android.systemui.statusbar.notification.dagger;

import android.R;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationSectionHeadersModule_ProvidesRecsHeaderSubcomponentFactory implements Provider {
    public static DaggerReferenceGlobalRootComponent.SectionHeaderControllerSubcomponentImpl providesRecsHeaderSubcomponent(Provider provider) {
        DaggerReferenceGlobalRootComponent.SectionHeaderControllerSubcomponentBuilder sectionHeaderControllerSubcomponentBuilder = (DaggerReferenceGlobalRootComponent.SectionHeaderControllerSubcomponentBuilder) provider.get();
        sectionHeaderControllerSubcomponentBuilder.getClass();
        sectionHeaderControllerSubcomponentBuilder.nodeLabel = "recs header";
        sectionHeaderControllerSubcomponentBuilder.headerText = Integer.valueOf(R.string.resolver_turn_on_work_apps);
        sectionHeaderControllerSubcomponentBuilder.clickIntentAction = "android.settings.NOTIFICATION_SETTINGS";
        return (DaggerReferenceGlobalRootComponent.SectionHeaderControllerSubcomponentImpl) sectionHeaderControllerSubcomponentBuilder.build();
    }
}
