package com.android.wm.shell.windowdecor.viewholder;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleIdentifier implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    public final int displayId;
    public final Rect rect;
    public final int taskId;
    public final AppHandleWindowingMode windowingMode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppHandleWindowingMode {
        public static final /* synthetic */ AppHandleWindowingMode[] $VALUES;
        public static final AppHandleWindowingMode APP_HANDLE_WINDOWING_MODE_FULLSCREEN;
        public static final AppHandleWindowingMode APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN;

        static {
            AppHandleWindowingMode appHandleWindowingMode = new AppHandleWindowingMode("APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN", 0);
            APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN = appHandleWindowingMode;
            AppHandleWindowingMode appHandleWindowingMode2 = new AppHandleWindowingMode("APP_HANDLE_WINDOWING_MODE_BUBBLE", 1);
            AppHandleWindowingMode appHandleWindowingMode3 = new AppHandleWindowingMode("APP_HANDLE_WINDOWING_MODE_FULLSCREEN", 2);
            APP_HANDLE_WINDOWING_MODE_FULLSCREEN = appHandleWindowingMode3;
            AppHandleWindowingMode[] appHandleWindowingModeArr = {appHandleWindowingMode, appHandleWindowingMode2, appHandleWindowingMode3};
            $VALUES = appHandleWindowingModeArr;
            EnumEntriesKt.enumEntries(appHandleWindowingModeArr);
        }

        public static AppHandleWindowingMode valueOf(String str) {
            return (AppHandleWindowingMode) Enum.valueOf(AppHandleWindowingMode.class, str);
        }

        public static AppHandleWindowingMode[] values() {
            return (AppHandleWindowingMode[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
            if (rect == null) {
                rect = new Rect();
            }
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string = parcel.readString();
            if (string == null) {
                string = "APP_HANDLE_WINDOWING_MODE_FULLSCREEN";
            }
            return new AppHandleIdentifier(rect, i, i2, AppHandleWindowingMode.valueOf(string));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new AppHandleIdentifier[i];
        }
    }

    public AppHandleIdentifier(Rect rect, int i, int i2, AppHandleWindowingMode appHandleWindowingMode) {
        this.rect = rect;
        this.displayId = i;
        this.taskId = i2;
        this.windowingMode = appHandleWindowingMode;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppHandleIdentifier)) {
            return false;
        }
        AppHandleIdentifier appHandleIdentifier = (AppHandleIdentifier) obj;
        return Intrinsics.areEqual(this.rect, appHandleIdentifier.rect) && this.displayId == appHandleIdentifier.displayId && this.taskId == appHandleIdentifier.taskId && this.windowingMode == appHandleIdentifier.windowingMode;
    }

    public final int hashCode() {
        return this.windowingMode.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, this.rect.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "AppHandleIdentifier(rect=" + this.rect + ", displayId=" + this.displayId + ", taskId=" + this.taskId + ", windowingMode=" + this.windowingMode + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedObject(this.rect, i);
        parcel.writeInt(this.displayId);
        parcel.writeInt(this.taskId);
        parcel.writeString(this.windowingMode.name());
    }
}
