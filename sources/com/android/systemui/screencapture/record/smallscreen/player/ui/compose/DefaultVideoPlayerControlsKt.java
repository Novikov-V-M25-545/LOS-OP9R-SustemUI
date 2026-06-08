package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.text.format.DateUtils;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DefaultVideoPlayerControlsKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0314  */
    /* JADX INFO: renamed from: DefaultVideoPlayerControls-eaDK9VM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2553DefaultVideoPlayerControlseaDK9VM(com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel r31, androidx.compose.ui.Modifier r32, long r33, long r35, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instruction units count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.compose.DefaultVideoPlayerControlsKt.m2553DefaultVideoPlayerControlseaDK9VM(com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel, androidx.compose.ui.Modifier, long, long, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: renamed from: ElapsedTimeText-cf5BqRc, reason: not valid java name */
    public static final void m2554ElapsedTimeTextcf5BqRc(int i, int i2, long j, Modifier modifier, Composer composer, int i3) {
        int i4;
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1673796255);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i5 = i4 | 3072;
        if (composerStartRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.player.ui.compose.ElapsedTimeText (DefaultVideoPlayerControls.kt:165)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.screen_record_video_preview_elapsed_time_template, new Object[]{DateUtils.formatElapsedTime(((long) i) / 1000), DateUtils.formatElapsedTime(((long) i2) / 1000)}, composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            modifier2 = companion;
            TextKt.m310TextNvy7gAk(strStringResource, modifier2, j, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, TextStyle.m683copyp1EtxEg$default(typography.labelMedium, 0L, 0L, null, null, 0L, 0L, null, 16777215), composer2, ((i5 >> 6) & 112) | (i5 & 896), 0, 130040);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda9 defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9 = new DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda9();
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9.f$0 = i;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9.f$1 = i2;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9.f$2 = j;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9.f$3 = modifier2;
            defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9.f$4 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultVideoPlayerControlsKt$$ExternalSyntheticLambda9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00df  */
    /* JADX INFO: renamed from: PlayerButton-cd68TDI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2555PlayerButtoncd68TDI(com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel r23, boolean r24, kotlin.jvm.functions.Function1 r25, int r26, int r27, long r28, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.compose.DefaultVideoPlayerControlsKt.m2555PlayerButtoncd68TDI(com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel, boolean, kotlin.jvm.functions.Function1, int, int, long, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
