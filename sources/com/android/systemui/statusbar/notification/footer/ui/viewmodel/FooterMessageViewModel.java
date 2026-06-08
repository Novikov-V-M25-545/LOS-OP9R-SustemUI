package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterMessageViewModel {
    public final Flow isVisible;

    public FooterMessageViewModel(Flow flow) {
        this.isVisible = flow;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FooterMessageViewModel) && Intrinsics.areEqual(this.isVisible, ((FooterMessageViewModel) obj).isVisible);
    }

    public final int hashCode() {
        return this.isVisible.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.drawable.ic_friction_lock_closed, Integer.hashCode(R.string.unlock_to_see_notif_text) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(R.string.unlock_to_see_notif_text, R.drawable.ic_friction_lock_closed, "FooterMessageViewModel(messageId=", ", iconId=", ", isVisible=");
        sbM.append(this.isVisible);
        sbM.append(")");
        return sbM.toString();
    }
}
