package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.AbstractComposeView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheetDialogLayout extends AbstractComposeView {
    public ParcelableSnapshotMutableState content$delegate;
    public boolean shouldCreateCompositionOnAttachedToWindow;

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void Content(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(576708319);
        int i2 = i | (composerStartRestartGroup.changedInstance(this) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.ModalBottomSheetDialogLayout.Content (ModalBottomSheet.android.kt:393)");
            }
            ((Function2) this.content$delegate.getValue()).invoke(composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ModalBottomSheetDialogLayout$$ExternalSyntheticLambda0 modalBottomSheetDialogLayout$$ExternalSyntheticLambda0 = new ModalBottomSheetDialogLayout$$ExternalSyntheticLambda0();
            modalBottomSheetDialogLayout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(modalBottomSheetDialogLayout$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }
}
