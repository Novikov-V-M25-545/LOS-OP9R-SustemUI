package com.android.systemui.animation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DialogCuj {
    public final int cujType;
    public final String tag;

    public DialogCuj(int i, String str) {
        this.cujType = i;
        this.tag = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogCuj)) {
            return false;
        }
        DialogCuj dialogCuj = (DialogCuj) obj;
        return this.cujType == dialogCuj.cujType && Intrinsics.areEqual(this.tag, dialogCuj.tag);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.cujType) * 31;
        String str = this.tag;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "DialogCuj(cujType=" + this.cujType + ", tag=" + this.tag + ")";
    }
}
