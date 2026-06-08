package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ComposableSingletons$EditTileKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ EditModeHeaderState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EditModeHeaderState editModeHeaderState = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1196673478.<anonymous>.<anonymous> (EditTile.kt:625)");
            }
            int iOrdinal = editModeHeaderState.ordinal();
            if (iOrdinal == 0) {
                composer.startReplaceGroup(1374276835);
                EditTileKt.EditGridCenteredText(StringResources_androidKt.stringResource(composer, R.string.tap_to_position_tile), null, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (iOrdinal != 1) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 321424544);
                }
                composer.startReplaceGroup(1374441104);
                EditTileKt.EditGridCenteredText(StringResources_androidKt.stringResource(composer, R.string.select_to_rearrange_tiles), null, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
