package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextContextMenuToolbarProvider_androidKt$platformTextContextMenuToolbarProvider$lambda$10$lambda$9$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ AndroidTextContextMenuToolbarProvider $provider$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = this.$provider$inlined;
        SnapshotStateObserver snapshotStateObserver = androidTextContextMenuToolbarProvider.snapshotStateObserver;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = snapshotStateObserver.applyUnsubscribe;
        if (snapshot$Companion$$ExternalSyntheticLambda0 != null) {
            snapshot$Companion$$ExternalSyntheticLambda0.dispose();
        }
        snapshotStateObserver.clear();
        ActionMode actionMode = androidTextContextMenuToolbarProvider.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        androidTextContextMenuToolbarProvider.actionMode = null;
    }
}
