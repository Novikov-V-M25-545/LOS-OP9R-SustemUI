package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextMenuScope {
    public SnapshotStateList composables;
    public Function8 itemUi;

    public static void item$default(ContextMenuScope contextMenuScope, Function2 function2, ComposableLambda composableLambda, Function0 function0, int i) {
        Modifier.Companion companion = Modifier.Companion;
        if ((i & 8) != 0) {
            composableLambda = null;
        }
        SnapshotStateList snapshotStateList = contextMenuScope.composables;
        ContextMenuScope$item$1 contextMenuScope$item$1 = new ContextMenuScope$item$1();
        contextMenuScope$item$1.$label = function2;
        contextMenuScope$item$1.this$0 = contextMenuScope;
        contextMenuScope$item$1.$modifier = companion;
        contextMenuScope$item$1.$leadingIcon = composableLambda;
        contextMenuScope$item$1.$onClick = function0;
        VarHandle.storeStoreFence();
        snapshotStateList.add(ComposableLambdaKt.composableLambdaInstance(-1789283891, true, contextMenuScope$item$1));
    }

    public final void Content$foundation(ContextMenuColors contextMenuColors, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-798501095);
        int i2 = i | (composerStartRestartGroup.changed(contextMenuColors) ? 4 : 2) | (composerStartRestartGroup.changed(this) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.kt:255)");
            }
            SnapshotStateList snapshotStateList = this.composables;
            int size = snapshotStateList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Function3) snapshotStateList.get(i3)).invoke(contextMenuColors, composerStartRestartGroup, Integer.valueOf(i2 & 14));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ContextMenuScope$$ExternalSyntheticLambda0 contextMenuScope$$ExternalSyntheticLambda0 = new ContextMenuScope$$ExternalSyntheticLambda0();
            contextMenuScope$$ExternalSyntheticLambda0.f$0 = this;
            contextMenuScope$$ExternalSyntheticLambda0.f$1 = contextMenuColors;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(contextMenuScope$$ExternalSyntheticLambda0);
        }
    }
}
