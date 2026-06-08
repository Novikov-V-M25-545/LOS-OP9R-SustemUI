package com.android.compose.animation.scene;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Key {
    public final String debugName;
    public final Object identity;

    public Key(Object obj, String str) {
        this.debugName = str;
        this.identity = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Key key = obj instanceof Key ? (Key) obj : null;
        return Intrinsics.areEqual(this.identity, key != null ? key.identity : null);
    }

    public final int hashCode() {
        return this.identity.hashCode();
    }

    public abstract String toString();
}
