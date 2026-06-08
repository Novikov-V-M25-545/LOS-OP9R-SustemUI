package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderGutsKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderGutsViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
                Modifier modifier = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                BundleHeaderGutsKt.ContentRow(bundleHeaderGutsViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                BundleHeaderGutsViewModel bundleHeaderGutsViewModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                BundleHeaderGutsKt.BottomRow(bundleHeaderGutsViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                BundleHeaderGutsViewModel bundleHeaderGutsViewModel3 = this.f$0;
                Modifier modifier3 = this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).getClass();
                BundleHeaderGutsKt.TopRow(bundleHeaderGutsViewModel3, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
