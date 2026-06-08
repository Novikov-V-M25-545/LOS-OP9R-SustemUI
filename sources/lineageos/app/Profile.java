package lineageos.app;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import lineageos.profiles.AirplaneModeSettings;
import lineageos.profiles.BrightnessSettings;
import lineageos.profiles.ConnectionSettings;
import lineageos.profiles.LockSettings;
import lineageos.profiles.RingModeSettings;
import lineageos.profiles.StreamSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Profile implements Parcelable, Comparable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1(0);
    public Map connections;
    public AirplaneModeSettings mAirplaneMode;
    public BrightnessSettings mBrightness;
    public boolean mDirty;
    public int mDozeMode;
    public String mName;
    public int mNameResId;
    public int mNotificationLightMode;
    public int mProfileType;
    public RingModeSettings mRingMode;
    public LockSettings mScreenLockMode;
    public ArrayList mSecondaryUuids;
    public boolean mStatusBarIndicator;
    public Map mTriggers;
    public UUID mUuid;
    public Map networkConnectionSubIds;
    public Map profileGroups;
    public Map streams;

    /* JADX INFO: renamed from: lineageos.app.Profile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            switch (this.$r8$classId) {
                case 0:
                    Profile profile = new Profile();
                    profile.mSecondaryUuids = new ArrayList();
                    profile.profileGroups = new HashMap();
                    profile.mStatusBarIndicator = false;
                    profile.streams = new HashMap();
                    profile.mTriggers = new HashMap();
                    profile.connections = new HashMap();
                    profile.networkConnectionSubIds = new HashMap();
                    RingModeSettings ringModeSettings = new RingModeSettings();
                    ringModeSettings.mValue = "normal";
                    ringModeSettings.mOverride = false;
                    ringModeSettings.mDirty = false;
                    profile.mRingMode = ringModeSettings;
                    AirplaneModeSettings airplaneModeSettings = new AirplaneModeSettings();
                    airplaneModeSettings.mValue = 0;
                    airplaneModeSettings.mOverride = false;
                    airplaneModeSettings.mDirty = false;
                    profile.mAirplaneMode = airplaneModeSettings;
                    BrightnessSettings brightnessSettings = new BrightnessSettings();
                    brightnessSettings.mValue = 0;
                    brightnessSettings.mOverride = false;
                    brightnessSettings.mDirty = false;
                    profile.mBrightness = brightnessSettings;
                    LockSettings lockSettings = new LockSettings();
                    lockSettings.mValue = 0;
                    lockSettings.mDirty = false;
                    profile.mScreenLockMode = lockSettings;
                    profile.mDozeMode = 0;
                    profile.mNotificationLightMode = 0;
                    if (parcel.readInt() != 0) {
                        profile.mName = parcel.readString();
                    }
                    if (parcel.readInt() != 0) {
                        profile.mNameResId = parcel.readInt();
                    }
                    if (parcel.readInt() != 0) {
                        profile.mUuid = ((ParcelUuid) ParcelUuid.CREATOR.createFromParcel(parcel)).getUuid();
                    }
                    if (parcel.readInt() != 0) {
                        for (Parcelable parcelable : parcel.readParcelableArray(null)) {
                            profile.mSecondaryUuids.add(((ParcelUuid) parcelable).getUuid());
                        }
                    }
                    profile.mStatusBarIndicator = parcel.readInt() == 1;
                    profile.mProfileType = parcel.readInt();
                    profile.mDirty = parcel.readInt() == 1;
                    if (parcel.readInt() != 0) {
                        for (ProfileGroup profileGroup : (ProfileGroup[]) parcel.createTypedArray(ProfileGroup.CREATOR)) {
                            profile.profileGroups.put(profileGroup.mUuid, profileGroup);
                        }
                    }
                    if (parcel.readInt() != 0) {
                        for (StreamSettings streamSettings : (StreamSettings[]) parcel.createTypedArray(StreamSettings.CREATOR)) {
                            profile.streams.put(Integer.valueOf(streamSettings.mStreamId), streamSettings);
                        }
                    }
                    if (parcel.readInt() != 0) {
                        for (ConnectionSettings connectionSettings : (ConnectionSettings[]) parcel.createTypedArray(ConnectionSettings.CREATOR)) {
                            profile.connections.put(Integer.valueOf(connectionSettings.mConnectionId), connectionSettings);
                        }
                    }
                    if (parcel.readInt() != 0) {
                        profile.mRingMode = (RingModeSettings) RingModeSettings.CREATOR.createFromParcel(parcel);
                    }
                    if (parcel.readInt() != 0) {
                        profile.mAirplaneMode = (AirplaneModeSettings) AirplaneModeSettings.CREATOR.createFromParcel(parcel);
                    }
                    if (parcel.readInt() != 0) {
                        profile.mBrightness = (BrightnessSettings) BrightnessSettings.CREATOR.createFromParcel(parcel);
                    }
                    if (parcel.readInt() != 0) {
                        profile.mScreenLockMode = (LockSettings) LockSettings.CREATOR.createFromParcel(parcel);
                    }
                    for (ProfileTrigger profileTrigger : (ProfileTrigger[]) parcel.createTypedArray(ProfileTrigger.CREATOR)) {
                        profile.mTriggers.put(profileTrigger.mId, profileTrigger);
                    }
                    profile.mDozeMode = parcel.readInt();
                    profile.mNotificationLightMode = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        for (ConnectionSettings connectionSettings2 : (ConnectionSettings[]) parcel.createTypedArray(ConnectionSettings.CREATOR)) {
                            profile.networkConnectionSubIds.put(Integer.valueOf(connectionSettings2.mSubId), connectionSettings2);
                        }
                    }
                    return profile;
                default:
                    ProfileTrigger profileTrigger2 = new ProfileTrigger();
                    profileTrigger2.mType = parcel.readInt();
                    profileTrigger2.mId = parcel.readString();
                    profileTrigger2.mState = parcel.readInt();
                    profileTrigger2.mName = parcel.readString();
                    return profileTrigger2;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new Profile[i];
                default:
                    return new ProfileTrigger[i];
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProfileTrigger implements Parcelable {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1(1);
        public String mId;
        public String mName;
        public int mState;
        public int mType;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mType);
            parcel.writeString(this.mId);
            parcel.writeInt(this.mState);
            parcel.writeString(this.mName);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Profile profile = (Profile) obj;
        if (this.mName.compareTo(profile.mName) < 0) {
            return -1;
        }
        return this.mName.compareTo(profile.mName) > 0 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (TextUtils.isEmpty(this.mName)) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(this.mName);
        }
        if (this.mNameResId != 0) {
            parcel.writeInt(1);
            parcel.writeInt(this.mNameResId);
        } else {
            parcel.writeInt(0);
        }
        if (this.mUuid != null) {
            parcel.writeInt(1);
            new ParcelUuid(this.mUuid).writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        ArrayList arrayList = this.mSecondaryUuids;
        if (arrayList == null || arrayList.isEmpty()) {
            parcel.writeInt(0);
        } else {
            ArrayList arrayList2 = new ArrayList(this.mSecondaryUuids.size());
            ArrayList arrayList3 = this.mSecondaryUuids;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                arrayList2.add(new ParcelUuid((UUID) obj));
            }
            parcel.writeInt(1);
            parcel.writeParcelableArray((Parcelable[]) arrayList2.toArray(new Parcelable[0]), i);
        }
        parcel.writeInt(this.mStatusBarIndicator ? 1 : 0);
        parcel.writeInt(this.mProfileType);
        parcel.writeInt(this.mDirty ? 1 : 0);
        Map map = this.profileGroups;
        if (map == null || map.isEmpty()) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeTypedArray((ProfileGroup[]) this.profileGroups.values().toArray(new ProfileGroup[0]), i);
        }
        Map map2 = this.streams;
        if (map2 == null || map2.isEmpty()) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeTypedArray((StreamSettings[]) this.streams.values().toArray(new StreamSettings[0]), i);
        }
        Map map3 = this.connections;
        if (map3 == null || map3.isEmpty()) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeTypedArray((ConnectionSettings[]) this.connections.values().toArray(new ConnectionSettings[0]), i);
        }
        if (this.mRingMode != null) {
            parcel.writeInt(1);
            this.mRingMode.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        if (this.mAirplaneMode != null) {
            parcel.writeInt(1);
            this.mAirplaneMode.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        if (this.mBrightness != null) {
            parcel.writeInt(1);
            this.mBrightness.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        if (this.mScreenLockMode != null) {
            parcel.writeInt(1);
            this.mScreenLockMode.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeTypedArray((ProfileTrigger[]) this.mTriggers.values().toArray(new ProfileTrigger[0]), i);
        parcel.writeInt(this.mDozeMode);
        parcel.writeInt(this.mNotificationLightMode);
        Map map4 = this.networkConnectionSubIds;
        if (map4 == null || map4.isEmpty()) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeTypedArray((ConnectionSettings[]) this.networkConnectionSubIds.values().toArray(new ConnectionSettings[0]), i);
        }
    }
}
