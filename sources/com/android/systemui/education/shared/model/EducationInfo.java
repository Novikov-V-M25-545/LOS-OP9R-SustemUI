package com.android.systemui.education.shared.model;

import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EducationInfo {
    public EducationUiType educationUiType;
    public GestureType gestureType;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EducationInfo)) {
            return false;
        }
        EducationInfo educationInfo = (EducationInfo) obj;
        return this.gestureType == educationInfo.gestureType && this.educationUiType == educationInfo.educationUiType && this.userId == educationInfo.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + ((this.educationUiType.hashCode() + (this.gestureType.hashCode() * 31)) * 31);
    }

    public final String toString() {
        GestureType gestureType = this.gestureType;
        EducationUiType educationUiType = this.educationUiType;
        int i = this.userId;
        StringBuilder sb = new StringBuilder("EducationInfo(gestureType=");
        sb.append(gestureType);
        sb.append(", educationUiType=");
        sb.append(educationUiType);
        sb.append(", userId=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i, ")");
    }
}
