package com.android.mechanics.spec;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SemanticValue {
    public SemanticKey key;
    public Object value;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticValue)) {
            return false;
        }
        SemanticValue semanticValue = (SemanticValue) obj;
        return Intrinsics.areEqual(this.key, semanticValue.key) && Intrinsics.areEqual(this.value, semanticValue.value);
    }

    public final int hashCode() {
        int iHashCode = this.key.identity.hashCode() * 31;
        Object obj = this.value;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "SemanticValue(key=" + this.key + ", value=" + this.value + ")";
    }
}
