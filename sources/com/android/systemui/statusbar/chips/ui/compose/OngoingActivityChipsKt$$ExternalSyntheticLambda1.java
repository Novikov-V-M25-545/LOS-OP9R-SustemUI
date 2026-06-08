package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipsKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ OngoingActivityChipModel.Active f$0;
    public /* synthetic */ NotificationIconContainerViewBinder.IconViewStore f$1;
    public /* synthetic */ Modifier f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OngoingActivityChipModel.Active active = this.f$0;
        NotificationIconContainerViewBinder.IconViewStore iconViewStore = this.f$1;
        Modifier modifier = this.f$2;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChips.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OngoingActivityChips.kt:94)");
        }
        OngoingActivityChipKt.OngoingActivityChip(active, iconViewStore, modifier, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
