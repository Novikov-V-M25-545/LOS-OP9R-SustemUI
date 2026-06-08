package com.android.compose.grid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GridsKt {
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX INFO: renamed from: Grid-nSlTg7c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m852GridnSlTg7c(int r16, androidx.compose.ui.Modifier r17, float r18, float r19, kotlin.jvm.functions.Function2 r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.grid.GridsKt.m852GridnSlTg7c(int, androidx.compose.ui.Modifier, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: renamed from: VerticalGrid-vz2T9sI, reason: not valid java name */
    public static final void m853VerticalGridvz2T9sI(int i, Modifier modifier, float f, float f2, Function2 function2, Composer composer, int i2) {
        int i3;
        int i4;
        Modifier modifier2;
        float f3;
        float f4;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(420445518);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.grid.VerticalGrid (Grids.kt:44)");
            }
            int i5 = (i3 & 14) | 48;
            int i6 = i3 << 3;
            i4 = i;
            modifier2 = modifier;
            f3 = f;
            f4 = f2;
            function22 = function2;
            m852GridnSlTg7c(i4, modifier2, f3, f4, function22, composerStartRestartGroup, i5 | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (i6 & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i4 = i;
            modifier2 = modifier;
            f3 = f;
            f4 = f2;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            GridsKt$$ExternalSyntheticLambda0 gridsKt$$ExternalSyntheticLambda0 = new GridsKt$$ExternalSyntheticLambda0(0);
            gridsKt$$ExternalSyntheticLambda0.f$0 = i4;
            gridsKt$$ExternalSyntheticLambda0.f$1 = modifier2;
            gridsKt$$ExternalSyntheticLambda0.f$2 = f3;
            gridsKt$$ExternalSyntheticLambda0.f$3 = f4;
            gridsKt$$ExternalSyntheticLambda0.f$4 = function22;
            gridsKt$$ExternalSyntheticLambda0.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(gridsKt$$ExternalSyntheticLambda0);
        }
    }
}
