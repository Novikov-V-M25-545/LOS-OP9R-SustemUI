package com.android.systemui.statusbar.notification.row;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
        BundleHeaderGutsContent$$ExternalSyntheticLambda1 bundleHeaderGutsContent$$ExternalSyntheticLambda1 = new BundleHeaderGutsContent$$ExternalSyntheticLambda1(1);
        bundleHeaderGutsContent$$ExternalSyntheticLambda1.f$0 = bundleHeaderGutsViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onLongClick((SemanticsConfiguration) obj, null, bundleHeaderGutsContent$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}
