package com.android.systemui.kairos.internal.util;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HashStringKt {
    public static final String getHashString(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }
}
