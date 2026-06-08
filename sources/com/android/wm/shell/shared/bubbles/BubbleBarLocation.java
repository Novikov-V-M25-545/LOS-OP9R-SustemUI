package com.android.wm.shell.shared.bubbles;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleBarLocation implements Parcelable {
    public static final /* synthetic */ BubbleBarLocation[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    public static final BubbleBarLocation DEFAULT;
    public static final BubbleBarLocation LEFT;
    public static final BubbleBarLocation RIGHT;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static boolean isDifferentSides(BubbleBarLocation bubbleBarLocation, BubbleBarLocation bubbleBarLocation2, boolean z) {
            return (bubbleBarLocation == null || bubbleBarLocation2 == null || bubbleBarLocation.isOnLeft(z) == bubbleBarLocation2.isOnLeft(z)) ? false : true;
        }
    }

    static {
        BubbleBarLocation bubbleBarLocation = new BubbleBarLocation("DEFAULT", 0);
        DEFAULT = bubbleBarLocation;
        BubbleBarLocation bubbleBarLocation2 = new BubbleBarLocation("LEFT", 1);
        LEFT = bubbleBarLocation2;
        BubbleBarLocation bubbleBarLocation3 = new BubbleBarLocation("RIGHT", 2);
        RIGHT = bubbleBarLocation3;
        BubbleBarLocation[] bubbleBarLocationArr = {bubbleBarLocation, bubbleBarLocation2, bubbleBarLocation3};
        $VALUES = bubbleBarLocationArr;
        EnumEntriesKt.enumEntries(bubbleBarLocationArr);
        Companion = new Companion();
        CREATOR = new BubbleBarLocation$Companion$CREATOR$1();
    }

    public static BubbleBarLocation valueOf(String str) {
        return (BubbleBarLocation) Enum.valueOf(BubbleBarLocation.class, str);
    }

    public static BubbleBarLocation[] values() {
        return (BubbleBarLocation[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean isOnLeft(boolean z) {
        return this == DEFAULT ? z : this == LEFT;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
