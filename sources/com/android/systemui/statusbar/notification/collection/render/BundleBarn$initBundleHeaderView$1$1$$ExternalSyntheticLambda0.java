package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ BundleHeaderViewModel.Factory f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        BundleHeaderViewModel.Factory factory = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.notification.collection.render.BundleBarn.initBundleHeaderView.<anonymous>.<anonymous>.<anonymous> (BundleBarn.kt:125)");
            }
            boolean zChangedInstance = composer.changedInstance(factory);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                BundleBarn$initBundleHeaderView$1$1$1$1$1 bundleBarn$initBundleHeaderView$1$1$1$1$1 = new BundleBarn$initBundleHeaderView$1$1$1$1$1(0, factory, BundleHeaderViewModel.Factory.class, "create", "create()Lcom/android/systemui/statusbar/notification/row/ui/viewmodel/BundleHeaderViewModel;", 0);
                composer.updateRememberedValue(bundleBarn$initBundleHeaderView$1$1$1$1$1);
                objRememberedValue = bundleBarn$initBundleHeaderView$1$1$1$1$1;
            }
            BundleBarnKt.HeaderComposeViewContent(expandableNotificationRow, (Function0) ((FunctionReference) objRememberedValue), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
