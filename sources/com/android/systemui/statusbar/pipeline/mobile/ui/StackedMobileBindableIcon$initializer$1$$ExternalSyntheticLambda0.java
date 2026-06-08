package com.android.systemui.statusbar.pipeline.mobile.ui;

import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileBindableIcon$initializer$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SingleBindableStatusBarComposeIconView f$0;
    public /* synthetic */ MobileIconsViewModel f$1;
    public /* synthetic */ StackedMobileIconViewModelImpl.Factory f$2;
    public /* synthetic */ StackedMobileIconViewModelKairos.Factory f$3;
    public /* synthetic */ KairosNetwork f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return StackedMobileIconBinder.bind(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
