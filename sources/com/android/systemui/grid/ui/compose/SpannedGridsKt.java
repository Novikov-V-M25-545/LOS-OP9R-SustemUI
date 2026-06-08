package com.android.systemui.grid.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpannedGridsKt {
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0131  */
    /* JADX INFO: renamed from: SpannedGrid-eWuZFaY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2295SpannedGrideWuZFaY(int r27, float r28, float r29, java.util.List r30, androidx.compose.ui.Modifier r31, kotlin.jvm.functions.Function1 r32, kotlin.jvm.functions.Function7 r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instruction units count: 1131
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.grid.ui.compose.SpannedGridsKt.m2295SpannedGrideWuZFaY(int, float, float, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function7, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: renamed from: VerticalSpannedGrid-KhTvWYU, reason: not valid java name */
    public static final void m2296VerticalSpannedGridKhTvWYU(int i, float f, float f2, List list, Modifier modifier, Function1 function1, Function7 function7, Composer composer, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1342815023);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function7) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.grid.ui.compose.VerticalSpannedGrid (SpannedGrids.kt:117)");
            }
            int i4 = (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168);
            int i5 = i3 << 3;
            m2295SpannedGrideWuZFaY(i, f, f2, list, modifier, function1, function7, composerStartRestartGroup, i4 | (458752 & i5) | (3670016 & i5) | (i5 & 29360128));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SpannedGridsKt$$ExternalSyntheticLambda0 spannedGridsKt$$ExternalSyntheticLambda0 = new SpannedGridsKt$$ExternalSyntheticLambda0(0);
            spannedGridsKt$$ExternalSyntheticLambda0.f$0 = i;
            spannedGridsKt$$ExternalSyntheticLambda0.f$1 = f;
            spannedGridsKt$$ExternalSyntheticLambda0.f$2 = f2;
            spannedGridsKt$$ExternalSyntheticLambda0.f$3 = list;
            spannedGridsKt$$ExternalSyntheticLambda0.f$4 = modifier;
            spannedGridsKt$$ExternalSyntheticLambda0.f$5 = function1;
            spannedGridsKt$$ExternalSyntheticLambda0.f$6 = function7;
            spannedGridsKt$$ExternalSyntheticLambda0.f$7 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(spannedGridsKt$$ExternalSyntheticLambda0);
        }
    }
}
