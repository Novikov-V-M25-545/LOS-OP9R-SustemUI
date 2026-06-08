package lineageos.profiles;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamSettings implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public boolean mDirty;
    public boolean mOverride;
    public int mStreamId;
    public int mValue;

    /* JADX INFO: renamed from: lineageos.profiles.StreamSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            StreamSettings streamSettings = new StreamSettings();
            streamSettings.mStreamId = parcel.readInt();
            streamSettings.mOverride = parcel.readInt() != 0;
            streamSettings.mValue = parcel.readInt();
            streamSettings.mDirty = parcel.readInt() != 0;
            return streamSettings;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new StreamSettings[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mStreamId);
        parcel.writeInt(this.mOverride ? 1 : 0);
        parcel.writeInt(this.mValue);
        parcel.writeInt(this.mDirty ? 1 : 0);
    }
}
