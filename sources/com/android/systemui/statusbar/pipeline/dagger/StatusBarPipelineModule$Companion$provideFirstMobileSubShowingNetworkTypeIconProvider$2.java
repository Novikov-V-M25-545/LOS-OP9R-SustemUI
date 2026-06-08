package com.android.systemui.statusbar.pipeline.dagger;

import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import java.util.function.Supplier;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2 implements Supplier {
    public /* synthetic */ Provider $mobileIconsViewModel;

    @Override // java.util.function.Supplier
    public final Object get() {
        return ((MobileIconsViewModel) this.$mobileIconsViewModel.get()).firstMobileSubShowingNetworkTypeIcon;
    }
}
