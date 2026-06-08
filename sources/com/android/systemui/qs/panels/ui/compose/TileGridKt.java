package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticLambda2;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.ui.viewmodel.TileGridViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TileGridKt {
    public static final void TileGrid(ContentScope contentScope, TileGridViewModel tileGridViewModel, Modifier modifier, Function0 function0, Composer composer, int i, int i2) {
        ContentScope contentScope2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1861744476);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(tileGridViewModel) ? 32 : 16;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i2 & 8) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(false) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (i5 != 0) {
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new TriggerBasedInvalidationTracker$$ExternalSyntheticLambda2();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function0 = (Function0) objRememberedValue;
            }
            Function0 function02 = function0;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.TileGrid (TileGrid.kt:34)");
            }
            GridLayout gridLayout = (GridLayout) tileGridViewModel.gridLayout$delegate.getValue();
            List<TileModel> list = (List) tileGridViewModel.tileModels$delegate.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (TileModel tileModel : list) {
                arrayList.add(new TileViewModel(tileModel.tile, tileModel.spec));
            }
            contentScope2 = contentScope;
            gridLayout.TileGrid(contentScope2, arrayList, modifier2, function02, false, composerStartRestartGroup, i3 & 65422);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
            function0 = function02;
        } else {
            contentScope2 = contentScope;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TileGridKt$$ExternalSyntheticLambda0 tileGridKt$$ExternalSyntheticLambda0 = new TileGridKt$$ExternalSyntheticLambda0();
            tileGridKt$$ExternalSyntheticLambda0.f$0 = contentScope2;
            tileGridKt$$ExternalSyntheticLambda0.f$1 = tileGridViewModel;
            tileGridKt$$ExternalSyntheticLambda0.f$2 = modifier;
            tileGridKt$$ExternalSyntheticLambda0.f$3 = function0;
            tileGridKt$$ExternalSyntheticLambda0.f$5 = i;
            tileGridKt$$ExternalSyntheticLambda0.f$6 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tileGridKt$$ExternalSyntheticLambda0);
        }
    }
}
