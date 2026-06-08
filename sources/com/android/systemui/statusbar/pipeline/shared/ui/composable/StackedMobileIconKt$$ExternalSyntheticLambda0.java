package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackedMobileIconViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                StackedMobileIconViewModel stackedMobileIconViewModel = this.f$0;
                Modifier modifier = this.f$1;
                int i = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                StackedMobileIconKt.StackedMobileIcon(stackedMobileIconViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                StackedMobileIconViewModel stackedMobileIconViewModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                int i3 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).getClass();
                StackedMobileIconKt.StackedMobileIcon(stackedMobileIconViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
