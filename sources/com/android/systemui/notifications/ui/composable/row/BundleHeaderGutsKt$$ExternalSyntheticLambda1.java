package com.android.systemui.notifications.ui.composable.row;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderGutsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
        switch (i) {
            case 0:
                bundleHeaderGutsViewModel.switchState$delegate.setValue(Boolean.valueOf(!bundleHeaderGutsViewModel.getSwitchState()));
                break;
            case 1:
                bundleHeaderGutsViewModel.closeGuts.invoke();
                bundleHeaderGutsViewModel.onDismissClicked.invoke();
                break;
            default:
                bundleHeaderGutsViewModel.closeGuts.invoke();
                if (!bundleHeaderGutsViewModel.getSwitchState()) {
                    bundleHeaderGutsViewModel.disableBundle.invoke();
                }
                return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
