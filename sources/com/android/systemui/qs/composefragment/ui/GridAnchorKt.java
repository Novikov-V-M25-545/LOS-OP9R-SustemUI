package com.android.systemui.qs.composefragment.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GridAnchorKt {
    public static final void GridAnchor(ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Composer composerStartRestartGroup = composer.startRestartGroup(548119371);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.ui.GridAnchor (GridAnchor.kt:28)");
            }
            contentScope2 = contentScope;
            contentScope2.Element(QuickSettings$Elements.GridAnchor, companion, ComposableSingletons$GridAnchorKt.f44lambda$49419677, composerStartRestartGroup, (i3 & 112) | 384 | ((i3 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = companion;
        } else {
            contentScope2 = contentScope;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            GridAnchorKt$$ExternalSyntheticLambda0 gridAnchorKt$$ExternalSyntheticLambda0 = new GridAnchorKt$$ExternalSyntheticLambda0();
            gridAnchorKt$$ExternalSyntheticLambda0.f$0 = contentScope2;
            gridAnchorKt$$ExternalSyntheticLambda0.f$1 = modifier;
            gridAnchorKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(gridAnchorKt$$ExternalSyntheticLambda0);
        }
    }
}
