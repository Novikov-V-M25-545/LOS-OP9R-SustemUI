package com.android.systemui.flags;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StringFlag$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = parcel.readString();
        String str = string3 != null ? string3 : "";
        StringFlag stringFlag = new StringFlag();
        stringFlag.name = string;
        stringFlag.namespace = string2;
        stringFlag.f25default = str;
        VarHandle.storeStoreFence();
        return stringFlag;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new StringFlag[i];
    }
}
