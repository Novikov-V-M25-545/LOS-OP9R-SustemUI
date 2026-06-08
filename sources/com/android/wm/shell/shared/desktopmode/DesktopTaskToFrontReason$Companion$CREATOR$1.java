package com.android.wm.shell.shared.desktopmode;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTaskToFrontReason$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        DesktopTaskToFrontReason desktopTaskToFrontReasonValueOf;
        String string = parcel.readString();
        return (string == null || (desktopTaskToFrontReasonValueOf = DesktopTaskToFrontReason.valueOf(string)) == null) ? DesktopTaskToFrontReason.UNKNOWN : desktopTaskToFrontReasonValueOf;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new DesktopTaskToFrontReason[i];
    }
}
