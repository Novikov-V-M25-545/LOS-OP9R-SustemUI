package com.android.systemui.screencapture.cast.ui.compose;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureCastContent implements ScreenCaptureContent {
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    public final void Content(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(614032293);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.cast.ui.compose.ScreenCaptureCastContent.Content (ScreenCaptureCastContent.kt:26)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk("Not yet implemented", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureCastContent$$ExternalSyntheticLambda0 screenCaptureCastContent$$ExternalSyntheticLambda0 = new ScreenCaptureCastContent$$ExternalSyntheticLambda0();
            screenCaptureCastContent$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureCastContent$$ExternalSyntheticLambda0);
        }
    }
}
