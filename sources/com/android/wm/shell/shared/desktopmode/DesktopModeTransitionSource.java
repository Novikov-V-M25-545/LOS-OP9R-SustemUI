package com.android.wm.shell.shared.desktopmode;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeTransitionSource implements Parcelable {
    public static final /* synthetic */ DesktopModeTransitionSource[] $VALUES;
    public static final DesktopModeTransitionSource ADB_COMMAND;
    public static final DesktopModeTransitionSource APP_HANDLE_MENU_BUTTON;
    public static final Parcelable.Creator CREATOR;
    public static final DesktopModeTransitionSource KEYBOARD_SHORTCUT;
    public static final DesktopModeTransitionSource OVERVIEW_TASK_MENU;
    public static final DesktopModeTransitionSource TASK_DRAG;
    public static final DesktopModeTransitionSource UNKNOWN;

    static {
        DesktopModeTransitionSource desktopModeTransitionSource = new DesktopModeTransitionSource("ADB_COMMAND", 0);
        ADB_COMMAND = desktopModeTransitionSource;
        DesktopModeTransitionSource desktopModeTransitionSource2 = new DesktopModeTransitionSource("TASK_DRAG", 1);
        TASK_DRAG = desktopModeTransitionSource2;
        DesktopModeTransitionSource desktopModeTransitionSource3 = new DesktopModeTransitionSource("OVERVIEW_TASK_MENU", 2);
        OVERVIEW_TASK_MENU = desktopModeTransitionSource3;
        DesktopModeTransitionSource desktopModeTransitionSource4 = new DesktopModeTransitionSource("APP_HANDLE_MENU_BUTTON", 3);
        APP_HANDLE_MENU_BUTTON = desktopModeTransitionSource4;
        DesktopModeTransitionSource desktopModeTransitionSource5 = new DesktopModeTransitionSource("KEYBOARD_SHORTCUT", 4);
        KEYBOARD_SHORTCUT = desktopModeTransitionSource5;
        DesktopModeTransitionSource desktopModeTransitionSource6 = new DesktopModeTransitionSource("RECENTS", 5);
        DesktopModeTransitionSource desktopModeTransitionSource7 = new DesktopModeTransitionSource("TASKBAR", 6);
        DesktopModeTransitionSource desktopModeTransitionSource8 = new DesktopModeTransitionSource("UNKNOWN", 7);
        UNKNOWN = desktopModeTransitionSource8;
        DesktopModeTransitionSource[] desktopModeTransitionSourceArr = {desktopModeTransitionSource, desktopModeTransitionSource2, desktopModeTransitionSource3, desktopModeTransitionSource4, desktopModeTransitionSource5, desktopModeTransitionSource6, desktopModeTransitionSource7, desktopModeTransitionSource8};
        $VALUES = desktopModeTransitionSourceArr;
        EnumEntriesKt.enumEntries(desktopModeTransitionSourceArr);
        CREATOR = new DesktopModeTransitionSource$Companion$CREATOR$1();
    }

    public static DesktopModeTransitionSource valueOf(String str) {
        return (DesktopModeTransitionSource) Enum.valueOf(DesktopModeTransitionSource.class, str);
    }

    public static DesktopModeTransitionSource[] values() {
        return (DesktopModeTransitionSource[]) $VALUES.clone();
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
