package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.chips.ui.model.ColorsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ ColorsModel f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                OngoingActivityChipModel.ChipIcon chipIcon = (OngoingActivityChipModel.ChipIcon) this.f$0;
                NotificationIconContainerViewBinder.IconViewStore iconViewStore = (NotificationIconContainerViewBinder.IconViewStore) this.f$1;
                ColorsModel colorsModel = this.f$2;
                Modifier modifier = this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                OngoingActivityChipKt.ChipIcon(chipIcon, iconViewStore, colorsModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ColorsModel colorsModel2 = this.f$2;
                String str = (String) this.f$0;
                Modifier modifier2 = this.f$3;
                Function0 function0 = (Function0) this.f$1;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                OngoingActivityChipKt.StatusBarIcon(colorsModel2, str, modifier2, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
