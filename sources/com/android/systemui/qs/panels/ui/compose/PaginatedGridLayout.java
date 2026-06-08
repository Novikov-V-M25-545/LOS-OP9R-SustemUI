package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.InfiniteGridLayout;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PaginatedGridLayout implements GridLayout {
    public InfiniteGridLayout delegateGridLayout;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass63 viewModelFactory;

    @Override // com.android.systemui.qs.panels.ui.compose.GridLayout
    public final void EditTileGrid(List list, Modifier modifier, Function2 function2, Function1 function1, Function1 function12, Function0 function0, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1967745697);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changedInstance(function12) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changed(this) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout.EditTileGrid (PaginatedGridLayout.kt:0)");
            }
            this.delegateGridLayout.EditTileGrid(list, modifier, function2, function1, function12, function0, composerStartRestartGroup, 524286 & i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PaginatedGridLayout$$ExternalSyntheticLambda0 paginatedGridLayout$$ExternalSyntheticLambda0 = new PaginatedGridLayout$$ExternalSyntheticLambda0();
            paginatedGridLayout$$ExternalSyntheticLambda0.f$0 = this;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$1 = list;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$2 = modifier;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$3 = function2;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$4 = function1;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$5 = function12;
            paginatedGridLayout$$ExternalSyntheticLambda0.f$6 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(paginatedGridLayout$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0197  */
    @Override // com.android.systemui.qs.panels.ui.compose.GridLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void TileGrid(com.android.compose.animation.scene.ContentScope r32, java.util.List r33, androidx.compose.ui.Modifier r34, kotlin.jvm.functions.Function0 r35, boolean r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instruction units count: 1263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout.TileGrid(com.android.compose.animation.scene.ContentScope, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int):void");
    }
}
