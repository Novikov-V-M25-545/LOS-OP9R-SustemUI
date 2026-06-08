package lineageos.app;

import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.UUID;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileGroup implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public boolean mDefaultGroup;
    public boolean mDirty;
    public Mode mLightsMode;
    public String mName;
    public Mode mRingerMode;
    public Uri mRingerOverride;
    public Mode mSoundMode;
    public Uri mSoundOverride;
    public UUID mUuid;
    public Mode mVibrateMode;

    /* JADX INFO: renamed from: lineageos.app.ProfileGroup$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ProfileGroup profileGroup = new ProfileGroup();
            profileGroup.mSoundOverride = RingtoneManager.getDefaultUri(2);
            profileGroup.mRingerOverride = RingtoneManager.getDefaultUri(1);
            Mode mode = Mode.DEFAULT;
            profileGroup.mSoundMode = mode;
            profileGroup.mRingerMode = mode;
            profileGroup.mVibrateMode = mode;
            profileGroup.mLightsMode = mode;
            profileGroup.mDefaultGroup = false;
            profileGroup.mName = parcel.readString();
            profileGroup.mUuid = ((ParcelUuid) ParcelUuid.CREATOR.createFromParcel(parcel)).getUuid();
            profileGroup.mDefaultGroup = parcel.readInt() != 0;
            profileGroup.mDirty = parcel.readInt() != 0;
            profileGroup.mSoundOverride = (Uri) parcel.readParcelable(null);
            profileGroup.mRingerOverride = (Uri) parcel.readParcelable(null);
            profileGroup.mSoundMode = (Mode) Enum.valueOf(Mode.class, parcel.readString());
            profileGroup.mRingerMode = (Mode) Enum.valueOf(Mode.class, parcel.readString());
            profileGroup.mVibrateMode = (Mode) Enum.valueOf(Mode.class, parcel.readString());
            profileGroup.mLightsMode = (Mode) Enum.valueOf(Mode.class, parcel.readString());
            return profileGroup;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ProfileGroup[i];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Mode {
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode DEFAULT;

        /* JADX INFO: Fake field, exist only in values array */
        Mode EF0;

        static {
            Mode mode = new Mode("SUPPRESS", 0);
            Mode mode2 = new Mode("DEFAULT", 1);
            DEFAULT = mode2;
            $VALUES = new Mode[]{mode, mode2, new Mode("OVERRIDE", 2)};
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mName);
        new ParcelUuid(this.mUuid).writeToParcel(parcel, 0);
        parcel.writeInt(this.mDefaultGroup ? 1 : 0);
        parcel.writeInt(this.mDirty ? 1 : 0);
        parcel.writeParcelable(this.mSoundOverride, i);
        parcel.writeParcelable(this.mRingerOverride, i);
        parcel.writeString(this.mSoundMode.name());
        parcel.writeString(this.mRingerMode.name());
        parcel.writeString(this.mVibrateMode.name());
        parcel.writeString(this.mLightsMode.name());
    }
}
