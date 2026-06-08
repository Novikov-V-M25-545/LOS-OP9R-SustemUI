package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1(0);
    public long mActions;
    public long mActiveItemId;
    public long mBufferedPosition;
    public List mCustomActions;
    public int mErrorCode;
    public CharSequence mErrorMessage;
    public Bundle mExtras;
    public long mPosition;
    public float mSpeed;
    public int mState;
    public long mUpdateTime;

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$1, reason: invalid class name */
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
                    PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat();
                    playbackStateCompat.mState = parcel.readInt();
                    playbackStateCompat.mPosition = parcel.readLong();
                    playbackStateCompat.mSpeed = parcel.readFloat();
                    playbackStateCompat.mUpdateTime = parcel.readLong();
                    playbackStateCompat.mBufferedPosition = parcel.readLong();
                    playbackStateCompat.mActions = parcel.readLong();
                    playbackStateCompat.mErrorMessage = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                    playbackStateCompat.mCustomActions = parcel.createTypedArrayList(CustomAction.CREATOR);
                    playbackStateCompat.mActiveItemId = parcel.readLong();
                    playbackStateCompat.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
                    playbackStateCompat.mErrorCode = parcel.readInt();
                    VarHandle.storeStoreFence();
                    return playbackStateCompat;
                default:
                    CustomAction customAction = new CustomAction();
                    customAction.mAction = parcel.readString();
                    customAction.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                    customAction.mIcon = parcel.readInt();
                    customAction.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
                    VarHandle.storeStoreFence();
                    return customAction;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            switch (this.$r8$classId) {
                case 0:
                    return new PlaybackStateCompat[i];
                default:
                    return new CustomAction[i];
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CustomAction implements Parcelable {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1(1);
        public String mAction;
        public Bundle mExtras;
        public int mIcon;
        public CharSequence mName;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.mName) + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, parcel, i);
            parcel.writeInt(this.mIcon);
            parcel.writeBundle(this.mExtras);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.mState);
        sb.append(", position=");
        sb.append(this.mPosition);
        sb.append(", buffered position=");
        sb.append(this.mBufferedPosition);
        sb.append(", speed=");
        sb.append(this.mSpeed);
        sb.append(", updated=");
        sb.append(this.mUpdateTime);
        sb.append(", actions=");
        sb.append(this.mActions);
        sb.append(", error code=");
        sb.append(this.mErrorCode);
        sb.append(", error message=");
        sb.append(this.mErrorMessage);
        sb.append(", custom actions=");
        sb.append(this.mCustomActions);
        sb.append(", active item id=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.mActiveItemId, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mState);
        parcel.writeLong(this.mPosition);
        parcel.writeFloat(this.mSpeed);
        parcel.writeLong(this.mUpdateTime);
        parcel.writeLong(this.mBufferedPosition);
        parcel.writeLong(this.mActions);
        TextUtils.writeToParcel(this.mErrorMessage, parcel, i);
        parcel.writeTypedList(this.mCustomActions);
        parcel.writeLong(this.mActiveItemId);
        parcel.writeBundle(this.mExtras);
        parcel.writeInt(this.mErrorCode);
    }
}
