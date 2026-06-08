package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.R;
import android.content.Context;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileBindableIcon implements BindableIcon {
    public final StackedMobileBindableIcon$initializer$1 initializer;
    public final boolean shouldBindIcon;
    public final String slot;

    public StackedMobileBindableIcon(Context context, MobileIconsViewModel mobileIconsViewModel, StackedMobileIconViewModelImpl.Factory factory, StackedMobileIconViewModelKairos.Factory factory2, KairosNetwork kairosNetwork) {
        this.slot = context.getString(R.string.test_harness_mode_notification_title);
        StackedMobileBindableIcon$initializer$1 stackedMobileBindableIcon$initializer$1 = new StackedMobileBindableIcon$initializer$1();
        stackedMobileBindableIcon$initializer$1.this$0 = this;
        stackedMobileBindableIcon$initializer$1.$mobileIconsViewModel = mobileIconsViewModel;
        stackedMobileBindableIcon$initializer$1.$viewModelFactory = factory;
        stackedMobileBindableIcon$initializer$1.$kairosViewModelFactory = factory2;
        stackedMobileBindableIcon$initializer$1.$kairosNetwork = kairosNetwork;
        VarHandle.storeStoreFence();
        this.initializer = stackedMobileBindableIcon$initializer$1;
        this.shouldBindIcon = true;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public final ModernStatusBarViewCreator getInitializer() {
        return this.initializer;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public final boolean getShouldBindIcon() {
        return this.shouldBindIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public final String getSlot() {
        return this.slot;
    }
}
