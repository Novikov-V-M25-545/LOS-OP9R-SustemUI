package com.android.systemui.screencapture.common;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FallbackModule$Companion$provideScreenCaptureContent$1 implements ScreenCaptureContent {
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    public final void Content(Composer composer, int i) {
        composer.startReplaceGroup(-635539731);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.common.FallbackModule.Companion.provideScreenCaptureContent.<no name provided>.Content (FallbackModule.kt:34)");
        }
        throw new IllegalStateException("FallbackModule must be replaced with actual implementation");
    }
}
