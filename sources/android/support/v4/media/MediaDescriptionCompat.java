package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = new AnonymousClass1();
    public CharSequence mDescription;
    public MediaDescription mDescriptionFwk;
    public Bundle mExtras;
    public Bitmap mIcon;
    public Uri mIconUri;
    public String mMediaId;
    public Uri mMediaUri;
    public CharSequence mSubtitle;
    public CharSequence mTitle;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
            Parcelable.Creator creator = MediaDescriptionCompat.CREATOR;
            Bundle bundle = null;
            if (objCreateFromParcel == null) {
                return null;
            }
            MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
            String mediaId = Api21Impl.getMediaId(mediaDescription);
            CharSequence title = Api21Impl.getTitle(mediaDescription);
            CharSequence subtitle = Api21Impl.getSubtitle(mediaDescription);
            CharSequence description = Api21Impl.getDescription(mediaDescription);
            Bitmap iconBitmap = Api21Impl.getIconBitmap(mediaDescription);
            Uri iconUri = Api21Impl.getIconUri(mediaDescription);
            Bundle extras = Api21Impl.getExtras(mediaDescription);
            if (extras != null) {
                extras = MediaSessionCompat.unparcelWithClassLoader(extras);
            }
            Uri mediaUri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
            if (mediaUri == null) {
                bundle = extras;
            } else if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
                extras.remove("android.support.v4.media.description.MEDIA_URI");
                extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                bundle = extras;
            }
            if (mediaUri == null) {
                mediaUri = Api23Impl.getMediaUri(mediaDescription);
            }
            MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat();
            mediaDescriptionCompat.mMediaId = mediaId;
            mediaDescriptionCompat.mTitle = title;
            mediaDescriptionCompat.mSubtitle = subtitle;
            mediaDescriptionCompat.mDescription = description;
            mediaDescriptionCompat.mIcon = iconBitmap;
            mediaDescriptionCompat.mIconUri = iconUri;
            mediaDescriptionCompat.mExtras = bundle;
            mediaDescriptionCompat.mMediaUri = mediaUri;
            VarHandle.storeStoreFence();
            mediaDescriptionCompat.mDescriptionFwk = mediaDescription;
            return mediaDescriptionCompat;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Api21Impl {
        public static MediaDescription build(MediaDescription.Builder builder) {
            return builder.build();
        }

        public static MediaDescription.Builder createBuilder() {
            return new MediaDescription.Builder();
        }

        public static CharSequence getDescription(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        public static Bundle getExtras(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        public static Bitmap getIconBitmap(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        public static Uri getIconUri(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        public static String getMediaId(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        public static CharSequence getSubtitle(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        public static CharSequence getTitle(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        public static void setDescription(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        public static void setExtras(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static void setIconBitmap(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        public static void setIconUri(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        public static void setMediaId(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        public static void setSubtitle(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        public static void setTitle(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Api23Impl {
        public static Uri getMediaUri(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        public static void setMediaUri(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.mTitle) + ", " + ((Object) this.mSubtitle) + ", " + ((Object) this.mDescription);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionBuild = this.mDescriptionFwk;
        if (mediaDescriptionBuild == null) {
            MediaDescription.Builder builderCreateBuilder = Api21Impl.createBuilder();
            Api21Impl.setMediaId(builderCreateBuilder, this.mMediaId);
            Api21Impl.setTitle(builderCreateBuilder, this.mTitle);
            Api21Impl.setSubtitle(builderCreateBuilder, this.mSubtitle);
            Api21Impl.setDescription(builderCreateBuilder, this.mDescription);
            Api21Impl.setIconBitmap(builderCreateBuilder, this.mIcon);
            Api21Impl.setIconUri(builderCreateBuilder, this.mIconUri);
            Api21Impl.setExtras(builderCreateBuilder, this.mExtras);
            Api23Impl.setMediaUri(builderCreateBuilder, this.mMediaUri);
            mediaDescriptionBuild = Api21Impl.build(builderCreateBuilder);
            this.mDescriptionFwk = mediaDescriptionBuild;
        }
        mediaDescriptionBuild.writeToParcel(parcel, i);
    }
}
