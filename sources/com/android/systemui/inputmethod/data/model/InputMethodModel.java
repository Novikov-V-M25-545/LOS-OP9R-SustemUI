package com.android.systemui.inputmethod.data.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodModel {
    public String imeId;
    public List subtypes;
    public int userId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Subtype {
        public boolean isAuxiliary;
        public int subtypeId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtype)) {
                return false;
            }
            Subtype subtype = (Subtype) obj;
            return this.subtypeId == subtype.subtypeId && this.isAuxiliary == subtype.isAuxiliary;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isAuxiliary) + (Integer.hashCode(this.subtypeId) * 31);
        }

        public final String toString() {
            return "Subtype(subtypeId=" + this.subtypeId + ", isAuxiliary=" + this.isAuxiliary + ")";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputMethodModel)) {
            return false;
        }
        InputMethodModel inputMethodModel = (InputMethodModel) obj;
        return this.userId == inputMethodModel.userId && Intrinsics.areEqual(this.imeId, inputMethodModel.imeId) && Intrinsics.areEqual(this.subtypes, inputMethodModel.subtypes);
    }

    public final int hashCode() {
        return this.subtypes.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, this.imeId, 31);
    }

    public final String toString() {
        int i = this.userId;
        String str = this.imeId;
        List list = this.subtypes;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "InputMethodModel(userId=", ", imeId=", str, ", subtypes=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }
}
