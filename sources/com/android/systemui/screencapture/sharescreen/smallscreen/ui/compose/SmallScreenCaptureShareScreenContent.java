package com.android.systemui.screencapture.sharescreen.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import java.lang.invoke.VarHandle;
import kotlin.NotImplementedError;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmallScreenCaptureShareScreenContent implements ScreenCaptureContent {
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    public final void Content(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-659251610);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.sharescreen.smallscreen.ui.compose.SmallScreenCaptureShareScreenContent.Content (SmallScreenCaptureShareScreenContent.kt:25)");
            }
            throw new NotImplementedError("An operation is not implemented: NOT_IMPLEMENTED");
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0 smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0 = new SmallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0();
            smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0);
        }
    }
}
