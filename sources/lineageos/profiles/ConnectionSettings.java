package lineageos.profiles;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectionSettings implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public int mConnectionId;
    public boolean mDirty;
    public boolean mOverride;
    public int mSubId;
    public int mValue;

    /* JADX INFO: renamed from: lineageos.profiles.ConnectionSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ConnectionSettings connectionSettings = new ConnectionSettings();
            connectionSettings.mSubId = -1;
            connectionSettings.mConnectionId = parcel.readInt();
            connectionSettings.mOverride = parcel.readInt() != 0;
            connectionSettings.mValue = parcel.readInt();
            connectionSettings.mDirty = parcel.readInt() != 0;
            if (connectionSettings.mConnectionId == 9) {
                connectionSettings.mSubId = parcel.readInt();
            }
            return connectionSettings;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ConnectionSettings[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mConnectionId);
        parcel.writeInt(this.mOverride ? 1 : 0);
        parcel.writeInt(this.mValue);
        parcel.writeInt(this.mDirty ? 1 : 0);
        if (this.mConnectionId == 9) {
            parcel.writeInt(this.mSubId);
        }
    }
}
