package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModeTileGridKt$$ExternalSyntheticLambda3 implements Function4 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z = this.f$0;
        MutableState mutableState = this.f$1;
        int iIntValue = ((Integer) obj2).intValue();
        Composer composer = (Composer) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= composer.changed(iIntValue) ? 32 : 16;
        }
        if (composer.shouldExecute((iIntValue2 & 145) != 144, iIntValue2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTileGrid.<anonymous>.<anonymous>.<anonymous> (ModeTileGrid.kt:103)");
            }
            ModeTileViewModel modeTileViewModel = (ModeTileViewModel) ((List) mutableState.getValue()).get(iIntValue);
            int size = ((List) mutableState.getValue()).size();
            ModeTileKt.ModeTile(modeTileViewModel, null, z ? size == 1 ? ModeTileType.ONLY_TILE : iIntValue == 0 ? ModeTileType.START_TILE : iIntValue == size - 1 ? ModeTileType.END_TILE : ModeTileType.MIDDLE_TILE : ModeTileType.DEFAULT, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
