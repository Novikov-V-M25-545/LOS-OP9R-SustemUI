package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SmallScreenCaptureRecordContentKt {
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ToggleToolbarButton(boolean r17, kotlin.jvm.functions.Function1 r18, kotlin.jvm.functions.Function3 r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.SmallScreenCaptureRecordContentKt.ToggleToolbarButton(boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ToolbarPrimaryButton(boolean z, DrawableLoaderViewModel drawableLoaderViewModel, Function0 function0, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1661280941);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.ToolbarPrimaryButton (SmallScreenCaptureRecordContent.kt:263)");
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0 smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0 = new SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0();
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0.f$0 = drawableLoaderViewModel;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0.f$1 = function0;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0.f$2 = modifier;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(boolValueOf, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1599243888, true, smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1 smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1 = new SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1(0);
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1.f$0 = z;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1.f$1 = drawableLoaderViewModel;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1.f$2 = function0;
            smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenCaptureRecordContentKt$$ExternalSyntheticLambda1);
        }
    }
}
