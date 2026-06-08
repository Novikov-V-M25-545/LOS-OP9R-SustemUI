package androidx.compose.ui.focus;

import androidx.collection.MutableScatterSet;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FocusInvalidationManager {
    public MutableScatterSet focusEventNodes;
    public FocusOwnerImpl focusOwner;
    public MutableScatterSet focusTargetNodes;
    public boolean isInvalidationScheduled;
    public AndroidComposeView owner;

    public final void scheduleInvalidation$2() {
        if (this.isInvalidationScheduled) {
            return;
        }
        AndroidComposeView androidComposeView = this.owner;
        FocusInvalidationManager$scheduleInvalidation$1 focusInvalidationManager$scheduleInvalidation$1 = new FocusInvalidationManager$scheduleInvalidation$1(0, this, FocusInvalidationManager.class, "invalidateNodes", "invalidateNodes()V", 0);
        if (androidComposeView.endApplyChangesListeners.indexOf(focusInvalidationManager$scheduleInvalidation$1) < 0) {
            androidComposeView.endApplyChangesListeners.add(focusInvalidationManager$scheduleInvalidation$1);
        }
        this.isInvalidationScheduled = true;
    }
}
