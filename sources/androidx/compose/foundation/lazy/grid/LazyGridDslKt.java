package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyGridDslKt {
    public static final void LazyHorizontalGrid(GridCells$Fixed gridCells$Fixed, Modifier modifier, LazyGridState lazyGridState, PaddingValuesImpl paddingValuesImpl, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, FlingBehavior flingBehavior, boolean z, OverscrollEffect overscrollEffect, Function1 function1, Composer composer, int i) {
        LazyGridState lazyGridState2 = lazyGridState;
        Composer composerStartRestartGroup = composer.startRestartGroup(635941664);
        int i2 = i | (composerStartRestartGroup.changed(gridCells$Fixed) ? 4 : 2) | (composerStartRestartGroup.changed(lazyGridState2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(paddingValuesImpl) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | 24576 | (composerStartRestartGroup.changed(horizontal) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changed(vertical) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) | (composerStartRestartGroup.changed(flingBehavior) ? 8388608 : 4194304) | (composerStartRestartGroup.changed(z) ? 67108864 : 33554432) | (composerStartRestartGroup.changed(overscrollEffect) ? 536870912 : 268435456);
        int i3 = composerStartRestartGroup.changedInstance(function1) ? 4 : 2;
        if (composerStartRestartGroup.shouldExecute(((306783379 & i2) == 306783378 && (i3 & 3) == 2) ? false : true, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.lazy.grid.LazyHorizontalGrid (LazyGridDsl.kt:168)");
            }
            int i4 = i2 >> 15;
            int i5 = (i2 & 14) | (i4 & 112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.lazy.grid.rememberRowHeightSums (LazyGridDsl.kt:245)");
            }
            boolean z2 = ((((i5 & 14) ^ 6) > 4 && composerStartRestartGroup.changed(gridCells$Fixed)) || (i5 & 6) == 4) | ((((i5 & 112) ^ 48) > 32 && composerStartRestartGroup.changed(vertical)) || (i5 & 48) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                LazyGridDslKt$$ExternalSyntheticLambda1 lazyGridDslKt$$ExternalSyntheticLambda1 = new LazyGridDslKt$$ExternalSyntheticLambda1(1);
                lazyGridDslKt$$ExternalSyntheticLambda1.f$0 = gridCells$Fixed;
                lazyGridDslKt$$ExternalSyntheticLambda1.f$1 = vertical;
                VarHandle.storeStoreFence();
                objRememberedValue = new GridSlotCache(lazyGridDslKt$$ExternalSyntheticLambda1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            GridSlotCache gridSlotCache = (GridSlotCache) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            int i6 = i2 >> 3;
            int i7 = (i6 & 112) | 196614 | (i2 & 7168) | 24576 | (3670016 & i6) | (29360128 & i6);
            lazyGridState2 = lazyGridState;
            LazyGridKt.LazyGrid(modifier, lazyGridState2, gridSlotCache, paddingValuesImpl, false, flingBehavior, z, overscrollEffect, vertical, horizontal, function1, composerStartRestartGroup, ((i2 << 9) & 1879048192) | (i6 & 234881024) | i7, (i4 & 14) | ((i3 << 3) & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LazyGridDslKt$$ExternalSyntheticLambda2 lazyGridDslKt$$ExternalSyntheticLambda2 = new LazyGridDslKt$$ExternalSyntheticLambda2();
            lazyGridDslKt$$ExternalSyntheticLambda2.f$0 = gridCells$Fixed;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$1 = modifier;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$2 = lazyGridState2;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$3 = paddingValuesImpl;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$5 = horizontal;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$6 = vertical;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$7 = flingBehavior;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$8 = z;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$9 = overscrollEffect;
            lazyGridDslKt$$ExternalSyntheticLambda2.f$10 = function1;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lazyGridDslKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void LazyVerticalGrid(androidx.compose.foundation.lazy.grid.GridCells$Fixed r21, androidx.compose.ui.Modifier r22, androidx.compose.foundation.lazy.grid.LazyGridState r23, androidx.compose.foundation.layout.PaddingValues r24, androidx.compose.foundation.layout.Arrangement.Vertical r25, androidx.compose.foundation.layout.Arrangement.Horizontal r26, androidx.compose.foundation.gestures.FlingBehavior r27, boolean r28, androidx.compose.foundation.OverscrollEffect r29, kotlin.jvm.functions.Function1 r30, androidx.compose.runtime.Composer r31, int r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridDslKt.LazyVerticalGrid(androidx.compose.foundation.lazy.grid.GridCells$Fixed, androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.gestures.FlingBehavior, boolean, androidx.compose.foundation.OverscrollEffect, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
