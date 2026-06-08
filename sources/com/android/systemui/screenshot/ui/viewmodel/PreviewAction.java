package com.android.systemui.screenshot.ui.viewmodel;

import com.android.systemui.screenshot.DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PreviewAction {
    public CharSequence contentDescription;
    public DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 onClick;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewAction)) {
            return false;
        }
        PreviewAction previewAction = (PreviewAction) obj;
        return Intrinsics.areEqual(this.contentDescription, previewAction.contentDescription) && this.onClick.equals(previewAction.onClick);
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.contentDescription.hashCode() * 31);
    }

    public final String toString() {
        CharSequence charSequence = this.contentDescription;
        return "PreviewAction(contentDescription=" + ((Object) charSequence) + ", onClick=" + this.onClick + ")";
    }
}
