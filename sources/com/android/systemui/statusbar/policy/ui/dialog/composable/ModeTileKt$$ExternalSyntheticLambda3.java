package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModeTileKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ModeTileViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ModeTileViewModel modeTileViewModel = this.f$0;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, modeTileViewModel.stateDescription);
                break;
            default:
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, modeTileViewModel.subtextDescription);
                break;
        }
        return Unit.INSTANCE;
    }
}
