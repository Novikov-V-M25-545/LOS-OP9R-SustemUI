package com.android.systemui.kairos;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmptyEvents extends Events {
    public static final EmptyEvents INSTANCE = new EmptyEvents();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof EmptyEvents);
    }

    public final int hashCode() {
        return -1174985670;
    }

    public final String toString() {
        return "EmptyEvents";
    }
}
