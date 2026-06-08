package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FlowLayoutKt {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        Alignment.Companion companion = Alignment.Companion;
        companion.getTop();
        companion.getStart();
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlowRow(androidx.compose.ui.Modifier r17, androidx.compose.foundation.layout.Arrangement.Horizontal r18, androidx.compose.foundation.layout.Arrangement.Vertical r19, androidx.compose.ui.Alignment.Vertical r20, androidx.compose.foundation.layout.FlowRowOverflow r21, kotlin.jvm.functions.Function3 r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowRow(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Vertical, androidx.compose.foundation.layout.FlowRowOverflow, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final void FlowRow(Modifier modifier, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, int i, int i2, Function3 function3, Composer composer, int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1303174015);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(horizontal) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(vertical) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(vertical2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i5 = i4 | 221184;
        if ((i3 & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i5) != 599186, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
            }
            FlowRow(modifier, horizontal, vertical, vertical2, FlowRowOverflow.Clip, function3, composerStartRestartGroup, (i5 & 14) | 1572864 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | ((i5 << 3) & 29360128));
            composerStartRestartGroup = composerStartRestartGroup;
            function3 = function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i = Integer.MAX_VALUE;
            i2 = Integer.MAX_VALUE;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            FlowLayoutKt$$ExternalSyntheticLambda1 flowLayoutKt$$ExternalSyntheticLambda1 = new FlowLayoutKt$$ExternalSyntheticLambda1();
            flowLayoutKt$$ExternalSyntheticLambda1.f$0 = modifier;
            flowLayoutKt$$ExternalSyntheticLambda1.f$1 = horizontal;
            flowLayoutKt$$ExternalSyntheticLambda1.f$2 = vertical;
            flowLayoutKt$$ExternalSyntheticLambda1.f$3 = vertical2;
            flowLayoutKt$$ExternalSyntheticLambda1.f$4 = i;
            flowLayoutKt$$ExternalSyntheticLambda1.f$5 = i2;
            flowLayoutKt$$ExternalSyntheticLambda1.f$6 = function3;
            flowLayoutKt$$ExternalSyntheticLambda1.f$7 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(flowLayoutKt$$ExternalSyntheticLambda1);
        }
    }
}
