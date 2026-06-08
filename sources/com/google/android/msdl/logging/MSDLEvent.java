package com.google.android.msdl.logging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MSDLEvent {
    public String properties;
    public String timeStamp;
    public String tokenName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MSDLEvent)) {
            return false;
        }
        MSDLEvent mSDLEvent = (MSDLEvent) obj;
        return Intrinsics.areEqual(this.tokenName, mSDLEvent.tokenName) && Intrinsics.areEqual(this.properties, mSDLEvent.properties) && Intrinsics.areEqual(this.timeStamp, mSDLEvent.timeStamp);
    }

    public final int hashCode() {
        int iHashCode = this.tokenName.hashCode() * 31;
        String str = this.properties;
        return this.timeStamp.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return this.timeStamp + " | token: " + this.tokenName + " | properties: " + this.properties;
    }
}
