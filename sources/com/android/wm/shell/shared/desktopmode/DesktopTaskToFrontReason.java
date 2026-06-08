package com.android.wm.shell.shared.desktopmode;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTaskToFrontReason implements Parcelable {
    public static final /* synthetic */ DesktopTaskToFrontReason[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final DesktopTaskToFrontReason UNKNOWN;

    static {
        DesktopTaskToFrontReason desktopTaskToFrontReason = new DesktopTaskToFrontReason("UNKNOWN", 0);
        UNKNOWN = desktopTaskToFrontReason;
        DesktopTaskToFrontReason[] desktopTaskToFrontReasonArr = {desktopTaskToFrontReason, new DesktopTaskToFrontReason("TASKBAR_TAP", 1), new DesktopTaskToFrontReason("ALT_TAB", 2), new DesktopTaskToFrontReason("TASKBAR_MANAGE_WINDOW", 3)};
        $VALUES = desktopTaskToFrontReasonArr;
        EnumEntriesKt.enumEntries(desktopTaskToFrontReasonArr);
        CREATOR = new DesktopTaskToFrontReason$Companion$CREATOR$1();
    }

    public static DesktopTaskToFrontReason valueOf(String str) {
        return (DesktopTaskToFrontReason) Enum.valueOf(DesktopTaskToFrontReason.class, str);
    }

    public static DesktopTaskToFrontReason[] values() {
        return (DesktopTaskToFrontReason[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
