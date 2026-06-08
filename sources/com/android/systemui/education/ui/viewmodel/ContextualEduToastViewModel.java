package com.android.systemui.education.ui.viewmodel;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextualEduToastViewModel extends ContextualEduContentViewModel {
    public int icon;
    public String message;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContextualEduToastViewModel)) {
            return false;
        }
        ContextualEduToastViewModel contextualEduToastViewModel = (ContextualEduToastViewModel) obj;
        return Intrinsics.areEqual(this.message, contextualEduToastViewModel.message) && this.icon == contextualEduToastViewModel.icon && this.userId == contextualEduToastViewModel.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.icon, this.message.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.message;
        int i = this.icon;
        return FixedIntInsets$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "ContextualEduToastViewModel(message=", str, ", icon=", ", userId="), this.userId, ")");
    }
}
