package com.android.systemui.statusbar.notification.promoted.shared.model;

import android.graphics.Bitmap;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.internal.widget.NotificationProgressModel;
import com.android.systemui.statusbar.notification.row.ImageResult;
import com.android.systemui.statusbar.notification.row.LazyImage;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageSizeClass;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PromotedNotificationContentModel {
    public CharSequence appName;
    public Colors colors;
    public int iconLevel;
    public Identity identity;
    public long lastAudiblyAlertedMs;
    public NotificationProgressModel newProgress;
    public View notificationView;
    public OldProgress oldProgress;
    public Bitmap profileBadgeBitmap;
    public String shortCriticalText;
    public LazyImage skeletonLargeIcon;
    public When skeletonNotifIcon;
    public Style style;
    public CharSequence subText;
    public CharSequence text;
    public When time;
    public CharSequence title;
    public LazyImage verificationIcon;
    public CharSequence verificationText;
    public boolean wasPromotedAutomatically;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public CharSequence appName;
        public int iconLevel;
        public final String key;
        public long lastAudiblyAlertedMs;
        public NotificationProgressModel newProgress;
        public View notificationView;
        public OldProgress oldProgress;
        public Bitmap profileBadgeBitmap;
        public String shortCriticalText;
        public LazyImage skeletonLargeIcon;
        public When skeletonNotifIcon;
        public CharSequence subText;
        public CharSequence text;
        public When time;
        public CharSequence title;
        public LazyImage verificationIcon;
        public CharSequence verificationText;
        public boolean wasPromotedAutomatically;
        public Style style = Style.Ineligible;
        public Colors colors = new Colors(0, 0);

        public Builder(String str) {
            this.key = str;
        }

        public final PromotedNotificationContentModel build() {
            Style style = this.style;
            Identity identity = new Identity();
            identity.key = this.key;
            identity.style = style;
            VarHandle.storeStoreFence();
            boolean z = this.wasPromotedAutomatically;
            When when = this.skeletonNotifIcon;
            int i = this.iconLevel;
            CharSequence charSequence = this.appName;
            CharSequence charSequence2 = this.subText;
            String str = this.shortCriticalText;
            When when2 = this.time;
            long j = this.lastAudiblyAlertedMs;
            Bitmap bitmap = this.profileBadgeBitmap;
            CharSequence charSequence3 = this.title;
            CharSequence charSequence4 = this.text;
            LazyImage lazyImage = this.skeletonLargeIcon;
            OldProgress oldProgress = this.oldProgress;
            Colors colors = this.colors;
            LazyImage lazyImage2 = this.verificationIcon;
            CharSequence charSequence5 = this.verificationText;
            NotificationProgressModel notificationProgressModel = this.newProgress;
            View view = this.notificationView;
            PromotedNotificationContentModel promotedNotificationContentModel = new PromotedNotificationContentModel();
            promotedNotificationContentModel.identity = identity;
            promotedNotificationContentModel.wasPromotedAutomatically = z;
            promotedNotificationContentModel.skeletonNotifIcon = when;
            promotedNotificationContentModel.iconLevel = i;
            promotedNotificationContentModel.appName = charSequence;
            promotedNotificationContentModel.subText = charSequence2;
            promotedNotificationContentModel.shortCriticalText = str;
            promotedNotificationContentModel.time = when2;
            promotedNotificationContentModel.lastAudiblyAlertedMs = j;
            promotedNotificationContentModel.profileBadgeBitmap = bitmap;
            promotedNotificationContentModel.title = charSequence3;
            promotedNotificationContentModel.text = charSequence4;
            promotedNotificationContentModel.skeletonLargeIcon = lazyImage;
            promotedNotificationContentModel.oldProgress = oldProgress;
            promotedNotificationContentModel.colors = colors;
            promotedNotificationContentModel.style = style;
            promotedNotificationContentModel.verificationIcon = lazyImage2;
            promotedNotificationContentModel.verificationText = charSequence5;
            promotedNotificationContentModel.newProgress = notificationProgressModel;
            promotedNotificationContentModel.notificationView = view;
            VarHandle.storeStoreFence();
            return promotedNotificationContentModel;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Colors {
        public final int backgroundColor;
        public final int primaryTextColor;

        public Colors(int i, int i2) {
            this.backgroundColor = i;
            this.primaryTextColor = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Colors)) {
                return false;
            }
            Colors colors = (Colors) obj;
            return this.backgroundColor == colors.backgroundColor && this.primaryTextColor == colors.primaryTextColor;
        }

        public final int hashCode() {
            return Integer.hashCode(this.primaryTextColor) + (Integer.hashCode(this.backgroundColor) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.backgroundColor, this.primaryTextColor, "Colors(backgroundColor=", ", primaryTextColor=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Identity {
        public String key;
        public Style style;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Identity)) {
                return false;
            }
            Identity identity = (Identity) obj;
            return Intrinsics.areEqual(this.key, identity.key) && this.style == identity.style;
        }

        public final int hashCode() {
            return this.style.hashCode() + (this.key.hashCode() * 31);
        }

        public final String toString() {
            return "Identity(key=" + this.key + ", style=" + this.style + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OldProgress {
        public boolean isIndeterminate;
        public int max;
        public int progress;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OldProgress)) {
                return false;
            }
            OldProgress oldProgress = (OldProgress) obj;
            return this.progress == oldProgress.progress && this.max == oldProgress.max && this.isIndeterminate == oldProgress.isIndeterminate;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isIndeterminate) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.max, Integer.hashCode(this.progress) * 31, 31);
        }

        public final String toString() {
            int i = this.progress;
            int i2 = this.max;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "OldProgress(progress=", ", max=", ", isIndeterminate="), this.isIndeterminate, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Style {
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style Base;
        public static final Style BigPicture;
        public static final Style BigText;
        public static final Style Call;
        public static final Style CollapsedBase;
        public static final Style CollapsedCall;
        public static final Style Ineligible;
        public static final Style Progress;

        static {
            Style style = new Style("Base", 0);
            Base = style;
            Style style2 = new Style("CollapsedBase", 1);
            CollapsedBase = style2;
            Style style3 = new Style("BigPicture", 2);
            BigPicture = style3;
            Style style4 = new Style("BigText", 3);
            BigText = style4;
            Style style5 = new Style("Call", 4);
            Call = style5;
            Style style6 = new Style("CollapsedCall", 5);
            CollapsedCall = style6;
            Style style7 = new Style("Progress", 6);
            Progress = style7;
            Style style8 = new Style("Ineligible", 7);
            Ineligible = style8;
            Style[] styleArr = {style, style2, style3, style4, style5, style6, style7, style8};
            $VALUES = styleArr;
            EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class When {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Chronometer extends When {
            public long elapsedRealtimeMillis;
            public boolean isCountDown;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Chronometer)) {
                    return false;
                }
                Chronometer chronometer = (Chronometer) obj;
                return this.elapsedRealtimeMillis == chronometer.elapsedRealtimeMillis && this.isCountDown == chronometer.isCountDown;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.isCountDown) + (Long.hashCode(this.elapsedRealtimeMillis) * 31);
            }

            public final String toString() {
                return "Chronometer(elapsedRealtimeMillis=" + this.elapsedRealtimeMillis + ", isCountDown=" + this.isCountDown + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Time extends When {
            public long currentTimeMillis;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Time) && this.currentTimeMillis == ((Time) obj).currentTimeMillis;
            }

            public final int hashCode() {
                return Long.hashCode(this.currentTimeMillis);
            }

            public final String toString() {
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("Time(currentTimeMillis=", ")", this.currentTimeMillis);
            }
        }
    }

    public static String toRedactedString$1(LazyImage lazyImage) {
        String strM;
        if (lazyImage == null) {
            return lazyImage.toString();
        }
        String simpleName = lazyImage.icon.getClass().getSimpleName();
        ImageModelProvider$ImageSizeClass imageModelProvider$ImageSizeClass = lazyImage.sizeClass;
        ImageModelProvider$ImageTransform imageModelProvider$ImageTransform = lazyImage.transform;
        ImageResult imageResult = lazyImage.result;
        if (imageResult == null) {
            strM = null;
        } else if (imageResult instanceof ImageResult.Empty) {
            strM = ((ImageResult.Empty) imageResult).toString();
        } else {
            if (!(imageResult instanceof ImageResult.Image)) {
                throw new NoWhenBranchMatchedException();
            }
            strM = ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Image(drawable=[", ((ImageResult.Image) imageResult).drawable.getClass().getSimpleName(), "])");
        }
        return "LazyImage(icon=[" + simpleName + "], sizeClass=" + imageModelProvider$ImageSizeClass + ", transform=" + imageModelProvider$ImageTransform + ", result=" + strM + ")";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotedNotificationContentModel)) {
            return false;
        }
        PromotedNotificationContentModel promotedNotificationContentModel = (PromotedNotificationContentModel) obj;
        return Intrinsics.areEqual(this.identity, promotedNotificationContentModel.identity) && this.wasPromotedAutomatically == promotedNotificationContentModel.wasPromotedAutomatically && Intrinsics.areEqual(this.skeletonNotifIcon, promotedNotificationContentModel.skeletonNotifIcon) && this.iconLevel == promotedNotificationContentModel.iconLevel && Intrinsics.areEqual(this.appName, promotedNotificationContentModel.appName) && Intrinsics.areEqual(this.subText, promotedNotificationContentModel.subText) && Intrinsics.areEqual(this.shortCriticalText, promotedNotificationContentModel.shortCriticalText) && Intrinsics.areEqual(this.time, promotedNotificationContentModel.time) && this.lastAudiblyAlertedMs == promotedNotificationContentModel.lastAudiblyAlertedMs && Intrinsics.areEqual(this.profileBadgeBitmap, promotedNotificationContentModel.profileBadgeBitmap) && Intrinsics.areEqual(this.title, promotedNotificationContentModel.title) && Intrinsics.areEqual(this.text, promotedNotificationContentModel.text) && Intrinsics.areEqual(this.skeletonLargeIcon, promotedNotificationContentModel.skeletonLargeIcon) && Intrinsics.areEqual(this.oldProgress, promotedNotificationContentModel.oldProgress) && Intrinsics.areEqual(this.colors, promotedNotificationContentModel.colors) && this.style == promotedNotificationContentModel.style && Intrinsics.areEqual(this.verificationIcon, promotedNotificationContentModel.verificationIcon) && Intrinsics.areEqual(this.verificationText, promotedNotificationContentModel.verificationText) && Intrinsics.areEqual(this.newProgress, promotedNotificationContentModel.newProgress) && Intrinsics.areEqual(this.notificationView, promotedNotificationContentModel.notificationView);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(this.identity.hashCode() * 31, 31, this.wasPromotedAutomatically);
        When when = this.skeletonNotifIcon;
        int iM2 = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconLevel, (iM + (when == null ? 0 : when.hashCode())) * 31, 31);
        CharSequence charSequence = this.appName;
        int iHashCode = (iM2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.subText;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str = this.shortCriticalText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        When when2 = this.time;
        int iM3 = Scale$$ExternalSyntheticOutline0.m((iHashCode3 + (when2 == null ? 0 : when2.hashCode())) * 31, 31, this.lastAudiblyAlertedMs);
        Bitmap bitmap = this.profileBadgeBitmap;
        int iHashCode4 = (iM3 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        CharSequence charSequence3 = this.title;
        int iHashCode5 = (iHashCode4 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.text;
        int iHashCode6 = (iHashCode5 + (charSequence4 == null ? 0 : charSequence4.hashCode())) * 31;
        LazyImage lazyImage = this.skeletonLargeIcon;
        int iHashCode7 = (iHashCode6 + (lazyImage == null ? 0 : lazyImage.hashCode())) * 31;
        OldProgress oldProgress = this.oldProgress;
        int iHashCode8 = (this.style.hashCode() + ((this.colors.hashCode() + ((iHashCode7 + (oldProgress == null ? 0 : oldProgress.hashCode())) * 31)) * 31)) * 31;
        LazyImage lazyImage2 = this.verificationIcon;
        int iHashCode9 = (iHashCode8 + (lazyImage2 == null ? 0 : lazyImage2.hashCode())) * 31;
        CharSequence charSequence5 = this.verificationText;
        int iHashCode10 = (iHashCode9 + (charSequence5 == null ? 0 : charSequence5.hashCode())) * 31;
        NotificationProgressModel notificationProgressModel = this.newProgress;
        int iHashCode11 = (iHashCode10 + (notificationProgressModel == null ? 0 : notificationProgressModel.hashCode())) * 31;
        View view = this.notificationView;
        return iHashCode11 + (view != null ? view.hashCode() : 0);
    }

    public final String toRedactedString() {
        String strM;
        Identity identity = this.identity;
        boolean z = this.wasPromotedAutomatically;
        When when = this.skeletonNotifIcon;
        if (when == null) {
            strM = null;
        } else if (when instanceof PromotedNotificationContentModel$NotifIcon$SmallIcon) {
            strM = ContentInViewNode$Request$$ExternalSyntheticOutline0.m("SmallIcon(", toRedactedString$1(((PromotedNotificationContentModel$NotifIcon$SmallIcon) when).imageModel), ")");
        } else {
            if (!(when instanceof PromotedNotificationContentModel$NotifIcon$AppIcon)) {
                throw new NoWhenBranchMatchedException();
            }
            strM = ContentInViewNode$Request$$ExternalSyntheticOutline0.m("AppIcon([", ((PromotedNotificationContentModel$NotifIcon$AppIcon) when).drawable.getClass().getSimpleName(), "])");
        }
        CharSequence charSequence = this.appName;
        CharSequence charSequence2 = this.subText;
        String redactedString = charSequence2 != null ? toRedactedString(charSequence2) : null;
        String str = this.shortCriticalText;
        When when2 = this.time;
        long j = this.lastAudiblyAlertedMs;
        Bitmap bitmap = this.profileBadgeBitmap;
        CharSequence charSequence3 = this.title;
        String redactedString2 = charSequence3 != null ? toRedactedString(charSequence3) : null;
        CharSequence charSequence4 = this.text;
        String redactedString3 = charSequence4 != null ? toRedactedString(charSequence4) : null;
        LazyImage lazyImage = this.skeletonLargeIcon;
        String redactedString$1 = lazyImage != null ? toRedactedString$1(lazyImage) : null;
        OldProgress oldProgress = this.oldProgress;
        Colors colors = this.colors;
        Style style = this.style;
        LazyImage lazyImage2 = this.verificationIcon;
        CharSequence charSequence5 = this.verificationText;
        NotificationProgressModel notificationProgressModel = this.newProgress;
        StringBuilder sb = new StringBuilder("PromotedNotificationContentModel(identity=");
        sb.append(identity);
        sb.append(", wasPromotedAutomatically=");
        sb.append(z);
        sb.append(", skeletonNotifIcon=");
        sb.append(strM);
        sb.append(", appName=");
        sb.append((Object) charSequence);
        sb.append(", subText=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, redactedString, ", shortCriticalText=", str, ", time=");
        sb.append(when2);
        sb.append(", lastAudiblyAlertedMs=");
        sb.append(j);
        sb.append(", profileBadgeBitmap=");
        sb.append(bitmap);
        sb.append(", title=");
        sb.append(redactedString2);
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, ", text=", redactedString3, ", skeletonLargeIcon=", redactedString$1);
        sb.append(", oldProgress=");
        sb.append(oldProgress);
        sb.append(", colors=");
        sb.append(colors);
        sb.append(", style=");
        sb.append(style);
        sb.append(", verificationIcon=");
        sb.append(lazyImage2);
        sb.append(", verificationText=");
        sb.append((Object) charSequence5);
        sb.append(", newProgress=");
        sb.append(notificationProgressModel);
        sb.append(")");
        return sb.toString();
    }

    public final String toString() {
        Identity identity = this.identity;
        boolean z = this.wasPromotedAutomatically;
        When when = this.skeletonNotifIcon;
        int i = this.iconLevel;
        CharSequence charSequence = this.appName;
        CharSequence charSequence2 = this.subText;
        String str = this.shortCriticalText;
        When when2 = this.time;
        long j = this.lastAudiblyAlertedMs;
        Bitmap bitmap = this.profileBadgeBitmap;
        CharSequence charSequence3 = this.title;
        CharSequence charSequence4 = this.text;
        LazyImage lazyImage = this.skeletonLargeIcon;
        OldProgress oldProgress = this.oldProgress;
        Colors colors = this.colors;
        Style style = this.style;
        LazyImage lazyImage2 = this.verificationIcon;
        CharSequence charSequence5 = this.verificationText;
        return "PromotedNotificationContentModel(identity=" + identity + ", wasPromotedAutomatically=" + z + ", skeletonNotifIcon=" + when + ", iconLevel=" + i + ", appName=" + ((Object) charSequence) + ", subText=" + ((Object) charSequence2) + ", shortCriticalText=" + str + ", time=" + when2 + ", lastAudiblyAlertedMs=" + j + ", profileBadgeBitmap=" + bitmap + ", title=" + ((Object) charSequence3) + ", text=" + ((Object) charSequence4) + ", skeletonLargeIcon=" + lazyImage + ", oldProgress=" + oldProgress + ", colors=" + colors + ", style=" + style + ", verificationIcon=" + lazyImage2 + ", verificationText=" + ((Object) charSequence5) + ", newProgress=" + this.newProgress + ", notificationView=" + this.notificationView + ")";
    }

    public static String toRedactedString(CharSequence charSequence) {
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(charSequence.length(), "[", "]");
    }
}
