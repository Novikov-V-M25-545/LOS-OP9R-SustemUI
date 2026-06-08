package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda6 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderViewModel f$0;

    public /* synthetic */ BundleHeaderKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                BundleHeaderViewModel bundleHeaderViewModel = this.f$0;
                ContentScope contentScope = (ContentScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(contentScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.BundleHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BundleHeader.kt:158)");
                    }
                    BundleHeaderKt.BundleHeaderContent(contentScope, bundleHeaderViewModel, true, null, composer, (iIntValue & 14) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                BundleHeaderViewModel bundleHeaderViewModel2 = this.f$0;
                ContentScope contentScope2 = (ContentScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(contentScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.BundleHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BundleHeader.kt:161)");
                    }
                    BundleHeaderKt.BundleHeaderContent(contentScope2, bundleHeaderViewModel2, false, null, composer2, (iIntValue2 & 14) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
