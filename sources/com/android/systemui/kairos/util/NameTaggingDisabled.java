package com.android.systemui.kairos.util;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NameTaggingDisabled implements NameData {
    public static final NameTaggingDisabled INSTANCE = new NameTaggingDisabled();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof NameTaggingDisabled);
    }

    public final int hashCode() {
        return -1911268058;
    }

    public final String toString() {
        return "NameTaggingDisabled";
    }
}
