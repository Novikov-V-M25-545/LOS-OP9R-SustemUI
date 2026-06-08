package com.android.systemui.keyboard.shortcut.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyCombination {
    public Integer keyCode;
    public int modifiers;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyCombination)) {
            return false;
        }
        KeyCombination keyCombination = (KeyCombination) obj;
        return this.modifiers == keyCombination.modifiers && Intrinsics.areEqual(this.keyCode, keyCombination.keyCode);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.modifiers) * 31;
        Integer num = this.keyCode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "KeyCombination(modifiers=" + this.modifiers + ", keyCode=" + this.keyCode + ")";
    }
}
