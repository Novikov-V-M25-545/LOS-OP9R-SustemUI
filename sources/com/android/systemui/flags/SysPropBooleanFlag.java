package com.android.systemui.flags;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SysPropBooleanFlag implements Flag {

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public boolean f26default;
    public String name;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SysPropBooleanFlag)) {
            return false;
        }
        SysPropBooleanFlag sysPropBooleanFlag = (SysPropBooleanFlag) obj;
        return this.name.equals(sysPropBooleanFlag.name) && "systemui".equals("systemui") && this.f26default == sysPropBooleanFlag.f26default;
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
        return Boolean.hashCode(this.f26default) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, "systemui", 31);
    }

    public final String toString() {
        return "SysPropBooleanFlag(name=" + this.name + ", namespace=systemui, default=" + this.f26default + ")";
    }
}
