package com.android.settingslib.wifi;

import android.net.ScoredNetwork;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TimestampedScoredNetwork implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public ScoredNetwork mScore;
    public long mUpdatedTimestampMillis;

    /* JADX INFO: renamed from: com.android.settingslib.wifi.TimestampedScoredNetwork$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            TimestampedScoredNetwork timestampedScoredNetwork = new TimestampedScoredNetwork();
            timestampedScoredNetwork.mScore = parcel.readParcelable(ScoredNetwork.class.getClassLoader());
            timestampedScoredNetwork.mUpdatedTimestampMillis = parcel.readLong();
            return timestampedScoredNetwork;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new TimestampedScoredNetwork[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mScore, i);
        parcel.writeLong(this.mUpdatedTimestampMillis);
    }
}
