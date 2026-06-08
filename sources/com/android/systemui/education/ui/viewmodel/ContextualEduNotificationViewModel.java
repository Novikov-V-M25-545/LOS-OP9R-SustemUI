package com.android.systemui.education.ui.viewmodel;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContextualEduNotificationViewModel extends ContextualEduContentViewModel {
    public GestureType gestureType;
    public String message;
    public String title;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContextualEduNotificationViewModel)) {
            return false;
        }
        ContextualEduNotificationViewModel contextualEduNotificationViewModel = (ContextualEduNotificationViewModel) obj;
        return Intrinsics.areEqual(this.title, contextualEduNotificationViewModel.title) && Intrinsics.areEqual(this.message, contextualEduNotificationViewModel.message) && this.gestureType == contextualEduNotificationViewModel.gestureType && this.userId == contextualEduNotificationViewModel.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + ((this.gestureType.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, this.message, 31)) * 31);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.message;
        GestureType gestureType = this.gestureType;
        int i = this.userId;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("ContextualEduNotificationViewModel(title=", str, ", message=", str2, ", gestureType=");
        sbM.append(gestureType);
        sbM.append(", userId=");
        sbM.append(i);
        sbM.append(")");
        return sbM.toString();
    }
}
