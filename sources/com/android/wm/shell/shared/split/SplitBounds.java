package com.android.wm.shell.shared.split;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitBounds implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public boolean appsStackedVertically;
    public float dividerHeightPercent;
    public float dividerWidthPercent;
    public boolean initiatedFromSeascape;
    public float leftTaskPercent;
    public Rect leftTopBounds;
    public int leftTopTaskId;
    public List leftTopTaskIds;
    public Rect rightBottomBounds;
    public int rightBottomTaskId;
    public List rightBottomTaskIds;
    public int snapPosition;
    public float topTaskPercent;
    public Rect visualDividerBounds;

    /* JADX INFO: renamed from: com.android.wm.shell.shared.split.SplitBounds$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            SplitBounds splitBounds = new SplitBounds();
            Parcelable.Creator creator = Rect.CREATOR;
            splitBounds.leftTopBounds = (Rect) parcel.readTypedObject(creator);
            splitBounds.rightBottomBounds = (Rect) parcel.readTypedObject(creator);
            splitBounds.visualDividerBounds = (Rect) parcel.readTypedObject(creator);
            splitBounds.topTaskPercent = parcel.readFloat();
            splitBounds.leftTaskPercent = parcel.readFloat();
            splitBounds.appsStackedVertically = parcel.readBoolean();
            splitBounds.initiatedFromSeascape = parcel.readBoolean();
            splitBounds.dividerWidthPercent = parcel.readFloat();
            splitBounds.dividerHeightPercent = parcel.readFloat();
            splitBounds.snapPosition = parcel.readInt();
            splitBounds.leftTopTaskId = parcel.readInt();
            splitBounds.rightBottomTaskId = parcel.readInt();
            int i = parcel.readInt();
            splitBounds.leftTopTaskIds = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                splitBounds.leftTopTaskIds.add(Integer.valueOf(parcel.readInt()));
            }
            int i3 = parcel.readInt();
            splitBounds.rightBottomTaskIds = new ArrayList();
            for (int i4 = 0; i4 < i3; i4++) {
                splitBounds.rightBottomTaskIds.add(Integer.valueOf(parcel.readInt()));
            }
            VarHandle.storeStoreFence();
            return splitBounds;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SplitBounds[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SplitBounds)) {
            return false;
        }
        SplitBounds splitBounds = (SplitBounds) obj;
        return Objects.equals(this.leftTopBounds, splitBounds.leftTopBounds) && Objects.equals(this.rightBottomBounds, splitBounds.rightBottomBounds) && this.leftTopTaskIds.equals(splitBounds.leftTopTaskIds) && this.rightBottomTaskIds.equals(splitBounds.rightBottomTaskIds) && this.snapPosition == splitBounds.snapPosition;
    }

    public final int hashCode() {
        return Objects.hash(this.leftTopBounds, this.rightBottomBounds, Integer.valueOf(this.leftTopTaskId), Integer.valueOf(this.rightBottomTaskId), this.leftTopTaskIds, this.rightBottomTaskIds);
    }

    public final String toString() {
        return "LeftTop: " + this.leftTopBounds + " taskId: " + this.leftTopTaskId + ", taskIds: " + this.leftTopTaskIds + "\nRightBottom: " + this.rightBottomBounds + " taskId: " + this.rightBottomTaskId + ", taskIds: " + this.rightBottomTaskIds + "\nDivider: " + this.visualDividerBounds + "\nAppsVertical? " + this.appsStackedVertically + "\nsnapPosition: " + this.snapPosition;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedObject(this.leftTopBounds, i);
        parcel.writeTypedObject(this.rightBottomBounds, i);
        parcel.writeTypedObject(this.visualDividerBounds, i);
        parcel.writeFloat(this.topTaskPercent);
        parcel.writeFloat(this.leftTaskPercent);
        parcel.writeBoolean(this.appsStackedVertically);
        parcel.writeBoolean(this.initiatedFromSeascape);
        parcel.writeFloat(this.dividerWidthPercent);
        parcel.writeFloat(this.dividerHeightPercent);
        parcel.writeInt(this.snapPosition);
        parcel.writeInt(this.leftTopTaskId);
        parcel.writeInt(this.rightBottomTaskId);
        parcel.writeInt(this.leftTopTaskIds.size());
        Iterator it = this.leftTopTaskIds.iterator();
        while (it.hasNext()) {
            parcel.writeInt(((Integer) it.next()).intValue());
        }
        parcel.writeInt(this.rightBottomTaskIds.size());
        Iterator it2 = this.rightBottomTaskIds.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(((Integer) it2.next()).intValue());
        }
    }
}
