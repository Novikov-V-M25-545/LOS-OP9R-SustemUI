package lineageos.profiles;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AirplaneModeSettings implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public boolean mDirty;
    public boolean mOverride;
    public int mValue;

    /* JADX INFO: renamed from: lineageos.profiles.AirplaneModeSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            AirplaneModeSettings airplaneModeSettings = new AirplaneModeSettings();
            airplaneModeSettings.mOverride = parcel.readInt() != 0;
            airplaneModeSettings.mValue = parcel.readInt();
            airplaneModeSettings.mDirty = parcel.readInt() != 0;
            return airplaneModeSettings;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new AirplaneModeSettings[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mOverride ? 1 : 0);
        parcel.writeInt(this.mValue);
        parcel.writeInt(this.mDirty ? 1 : 0);
    }
}
