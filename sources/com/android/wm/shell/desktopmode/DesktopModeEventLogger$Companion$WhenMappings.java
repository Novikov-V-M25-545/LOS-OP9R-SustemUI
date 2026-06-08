package com.android.wm.shell.desktopmode;

import android.os.Parcelable;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class DesktopModeEventLogger$Companion$WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[DesktopModeTransitionSource.values().length];
        try {
            Parcelable.Creator creator = DesktopModeTransitionSource.CREATOR;
            iArr[3] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            Parcelable.Creator creator2 = DesktopModeTransitionSource.CREATOR;
            iArr[2] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            Parcelable.Creator creator3 = DesktopModeTransitionSource.CREATOR;
            iArr[4] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            Parcelable.Creator creator4 = DesktopModeTransitionSource.CREATOR;
            iArr[5] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            Parcelable.Creator creator5 = DesktopModeTransitionSource.CREATOR;
            iArr[1] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            Parcelable.Creator creator6 = DesktopModeTransitionSource.CREATOR;
            iArr[0] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            Parcelable.Creator creator7 = DesktopModeTransitionSource.CREATOR;
            iArr[6] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
