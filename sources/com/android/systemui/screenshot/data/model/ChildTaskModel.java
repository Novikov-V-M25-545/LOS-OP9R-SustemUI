package com.android.systemui.screenshot.data.model;

import android.graphics.Rect;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChildTaskModel {
    public Rect bounds;
    public int id;
    public String name;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChildTaskModel)) {
            return false;
        }
        ChildTaskModel childTaskModel = (ChildTaskModel) obj;
        return this.id == childTaskModel.id && Intrinsics.areEqual(this.name, childTaskModel.name) && Intrinsics.areEqual(this.bounds, childTaskModel.bounds) && this.userId == childTaskModel.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + ((this.bounds.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.id) * 31, this.name, 31)) * 31);
    }

    public final String toString() {
        int i = this.id;
        String str = this.name;
        Rect rect = this.bounds;
        int i2 = this.userId;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "ChildTaskModel(id=", ", name=", str, ", bounds=");
        sbM.append(rect);
        sbM.append(", userId=");
        sbM.append(i2);
        sbM.append(")");
        return sbM.toString();
    }
}
