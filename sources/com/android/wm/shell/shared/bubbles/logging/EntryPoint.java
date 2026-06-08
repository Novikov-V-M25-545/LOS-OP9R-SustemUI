package com.android.wm.shell.shared.bubbles.logging;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EntryPoint implements Parcelable {
    public static final /* synthetic */ EntryPoint[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final EntryPoint NOTIFICATION;
    public static final EntryPoint NOTIFICATION_BUBBLE_BUTTON;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return EntryPoint.valueOf(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new EntryPoint[i];
        }
    }

    static {
        EntryPoint entryPoint = new EntryPoint("TASKBAR_ICON_MENU", 0);
        EntryPoint entryPoint2 = new EntryPoint("LAUNCHER_ICON_MENU", 1);
        EntryPoint entryPoint3 = new EntryPoint("ALL_APPS_ICON_MENU", 2);
        EntryPoint entryPoint4 = new EntryPoint("HOTSEAT_ICON_MENU", 3);
        EntryPoint entryPoint5 = new EntryPoint("TASKBAR_ICON_DRAG", 4);
        EntryPoint entryPoint6 = new EntryPoint("ALL_APPS_ICON_DRAG", 5);
        EntryPoint entryPoint7 = new EntryPoint("NOTIFICATION", 6);
        NOTIFICATION = entryPoint7;
        EntryPoint entryPoint8 = new EntryPoint("NOTIFICATION_BUBBLE_BUTTON", 7);
        NOTIFICATION_BUBBLE_BUTTON = entryPoint8;
        EntryPoint[] entryPointArr = {entryPoint, entryPoint2, entryPoint3, entryPoint4, entryPoint5, entryPoint6, entryPoint7, entryPoint8};
        $VALUES = entryPointArr;
        EnumEntriesKt.enumEntries(entryPointArr);
        CREATOR = new Creator();
    }

    public static EntryPoint valueOf(String str) {
        return (EntryPoint) Enum.valueOf(EntryPoint.class, str);
    }

    public static EntryPoint[] values() {
        return (EntryPoint[]) $VALUES.clone();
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
