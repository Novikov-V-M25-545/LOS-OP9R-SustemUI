package com.android.systemui.controls.management;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StructureContainer {
    public AllModel model;
    public CharSequence structureName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StructureContainer)) {
            return false;
        }
        StructureContainer structureContainer = (StructureContainer) obj;
        return Intrinsics.areEqual(this.structureName, structureContainer.structureName) && this.model.equals(structureContainer.model);
    }

    public final int hashCode() {
        return this.model.hashCode() + (this.structureName.hashCode() * 31);
    }

    public final String toString() {
        CharSequence charSequence = this.structureName;
        return "StructureContainer(structureName=" + ((Object) charSequence) + ", model=" + this.model + ")";
    }
}
