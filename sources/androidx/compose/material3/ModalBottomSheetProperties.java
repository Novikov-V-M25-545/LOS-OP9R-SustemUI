package androidx.compose.material3;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.ui.window.SecureFlagPolicy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheetProperties {
    public SecureFlagPolicy securePolicy;
    public boolean shouldDismissOnBackPress;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ModalBottomSheetProperties) && this.securePolicy == ((ModalBottomSheetProperties) obj).securePolicy;
    }

    public final int hashCode() {
        return TransitionData$$ExternalSyntheticOutline0.m(this.securePolicy.hashCode() * 31, 961, this.shouldDismissOnBackPress);
    }
}
