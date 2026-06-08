package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RecordDetailsMarkupColorSelectorKt {
    public static final void RecordDetailsMarkupColorSelector(Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1685973892);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsMarkupColorSelector (RecordDetailsMarkupColorSelector.kt:21)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsMarkupColorSelectorKt$$ExternalSyntheticLambda0 recordDetailsMarkupColorSelectorKt$$ExternalSyntheticLambda0 = new RecordDetailsMarkupColorSelectorKt$$ExternalSyntheticLambda0();
            recordDetailsMarkupColorSelectorKt$$ExternalSyntheticLambda0.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsMarkupColorSelectorKt$$ExternalSyntheticLambda0);
        }
    }
}
