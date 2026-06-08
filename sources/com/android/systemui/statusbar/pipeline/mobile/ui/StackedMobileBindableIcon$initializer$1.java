package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileBindableIcon$initializer$1 implements ModernStatusBarViewCreator {
    public /* synthetic */ KairosNetwork $kairosNetwork;
    public /* synthetic */ StackedMobileIconViewModelKairos.Factory $kairosViewModelFactory;
    public /* synthetic */ MobileIconsViewModel $mobileIconsViewModel;
    public /* synthetic */ StackedMobileIconViewModelImpl.Factory $viewModelFactory;
    public /* synthetic */ StackedMobileBindableIcon this$0;

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator
    public final ModernStatusBarView createAndBind(Context context) {
        int i = SingleBindableStatusBarComposeIconView.$r8$clinit;
        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = (SingleBindableStatusBarComposeIconView) LayoutInflater.from(context).inflate(R.layout.bindable_status_bar_compose_icon, (ViewGroup) null);
        StackedMobileBindableIcon stackedMobileBindableIcon = this.this$0;
        MobileIconsViewModel mobileIconsViewModel = this.$mobileIconsViewModel;
        StackedMobileIconViewModelImpl.Factory factory = this.$viewModelFactory;
        StackedMobileIconViewModelKairos.Factory factory2 = this.$kairosViewModelFactory;
        KairosNetwork kairosNetwork = this.$kairosNetwork;
        String str = stackedMobileBindableIcon.slot;
        StackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0 stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0 = new StackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0();
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$0 = singleBindableStatusBarComposeIconView;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$1 = mobileIconsViewModel;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$2 = factory;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$3 = factory2;
        stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$4 = kairosNetwork;
        VarHandle.storeStoreFence();
        singleBindableStatusBarComposeIconView.initView(str, stackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0);
        return singleBindableStatusBarComposeIconView;
    }
}
