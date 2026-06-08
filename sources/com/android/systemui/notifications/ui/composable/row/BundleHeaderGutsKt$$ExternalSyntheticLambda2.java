package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderGutsKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 2);
        SemanticsPropertiesKt.setToggleableState(semanticsConfiguration, bundleHeaderGutsViewModel.getSwitchState() ? ToggleableState.On : ToggleableState.Off);
        return Unit.INSTANCE;
    }
}
