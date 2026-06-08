package com.android.systemui.flags;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ResourceBooleanFlag implements Flag {
    public String name;
    public int resourceId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceBooleanFlag)) {
            return false;
        }
        ResourceBooleanFlag resourceBooleanFlag = (ResourceBooleanFlag) obj;
        return this.name.equals(resourceBooleanFlag.name) && "systemui".equals("systemui") && this.resourceId == resourceBooleanFlag.resourceId;
    }

    @Override // com.android.systemui.flags.Flag
    public final String getName() {
        return this.name;
    }

    @Override // com.android.systemui.flags.Flag
    public final String getNamespace() {
        return "systemui";
    }

    @Override // com.android.systemui.flags.Flag
    public final boolean getTeamfood() {
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.resourceId) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, "systemui", 31);
    }

    public final String toString() {
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(this.resourceId, "ResourceBooleanFlag(name=", this.name, ", namespace=systemui, resourceId=", ")");
    }
}
