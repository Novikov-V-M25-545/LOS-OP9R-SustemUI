package com.android.systemui.statusbar.notification.promoted;

import android.R;
import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.statusbar.notification.row.RowImageInflaterImpl$useForContentModel$1;
import com.android.systemui.statusbar.notification.row.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageSizeClass;
import com.android.systemui.statusbar.notification.row.shared.SkeletonImageTransform;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PromotedNotificationContentExtractorImpl implements PromotedNotificationContentExtractor {
    public final AppIconProvider appIconProvider;
    public final PromotedNotificationLogger logger;
    public final NotificationIconStyleProvider notificationIconStyleProvider;
    public final SkeletonImageTransform skeletonImageTransform;
    public final SystemClock systemClock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InflationIdentity {
        public float density;
        public int layout;
        public float scale;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InflationIdentity)) {
                return false;
            }
            InflationIdentity inflationIdentity = (InflationIdentity) obj;
            return this.layout == inflationIdentity.layout && Float.compare(this.density, inflationIdentity.density) == 0 && Float.compare(this.scale, inflationIdentity.scale) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.scale) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Integer.hashCode(this.layout) * 31, this.density, 31);
        }

        public final String toString() {
            int i = this.layout;
            float f = this.density;
            float f2 = this.scale;
            StringBuilder sb = new StringBuilder("InflationIdentity(layout=");
            sb.append(i);
            sb.append(", density=");
            sb.append(f);
            sb.append(", scale=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(sb, f2, ")");
        }
    }

    public PromotedNotificationContentExtractorImpl(NotificationIconStyleProvider notificationIconStyleProvider, AppIconProvider appIconProvider, SkeletonImageTransform skeletonImageTransform, SystemClock systemClock, PromotedNotificationLogger promotedNotificationLogger) {
        this.notificationIconStyleProvider = notificationIconStyleProvider;
        this.appIconProvider = appIconProvider;
        this.skeletonImageTransform = skeletonImageTransform;
        this.systemClock = systemClock;
        this.logger = promotedNotificationLogger;
    }

    public static void copyNonSensitiveFields(PromotedNotificationContentModel promotedNotificationContentModel, PromotedNotificationContentModel.Builder builder) {
        builder.skeletonNotifIcon = promotedNotificationContentModel.skeletonNotifIcon;
        builder.iconLevel = promotedNotificationContentModel.iconLevel;
        builder.appName = promotedNotificationContentModel.appName;
        builder.time = promotedNotificationContentModel.time;
        builder.lastAudiblyAlertedMs = promotedNotificationContentModel.lastAudiblyAlertedMs;
        builder.profileBadgeBitmap = promotedNotificationContentModel.profileBadgeBitmap;
        builder.colors = promotedNotificationContentModel.colors;
    }

    public static void inflateNotificationView(PromotedNotificationContentModel.Builder builder, Context context) {
        Integer numValueOf;
        PromotedNotificationContentModel.Style style = builder.style;
        if (style == null) {
            return;
        }
        switch (style.ordinal()) {
            case 0:
                numValueOf = Integer.valueOf(R.layout.notification_2025_template_expanded_base);
                break;
            case 1:
                numValueOf = Integer.valueOf(R.layout.notification_2025_right_icon);
                break;
            case 2:
                numValueOf = Integer.valueOf(R.layout.notification_2025_template_expanded_big_picture);
                break;
            case 3:
                numValueOf = Integer.valueOf(R.layout.notification_2025_template_expanded_big_text);
                break;
            case 4:
                numValueOf = Integer.valueOf(R.layout.notification_2025_template_expanded_call);
                break;
            case 5:
                numValueOf = Integer.valueOf(R.layout.notification_2025_template_collapsed_base);
                break;
            case 6:
                numValueOf = Integer.valueOf(R.layout.notification_2025_template_header);
                break;
            case 7:
                numValueOf = null;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Trace.beginSection("AODPromotedNotification#inflate");
            try {
                builder.notificationView = LayoutInflater.from(context).inflate(iIntValue, (ViewGroup) null);
                float f = context.getResources().getDisplayMetrics().density;
                float f2 = context.getResources().getDisplayMetrics().scaledDensity;
                InflationIdentity inflationIdentity = new InflationIdentity();
                inflationIdentity.layout = iIntValue;
                inflationIdentity.density = f;
                inflationIdentity.scale = f2;
                VarHandle.storeStoreFence();
                View view = builder.notificationView;
                if (view != null) {
                    view.setTag(com.android.wm.shell.R.id.aod_promoted_notification_inflation_identity, inflationIdentity);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public static CharSequence title(Notification notification, Class cls, boolean z) {
        CharSequence name;
        CharSequence charSequenceAccess$getCharSequenceExtraUnlessEmpty = null;
        if (Intrinsics.areEqual(cls, Notification.BigTextStyle.class) || Intrinsics.areEqual(cls, Notification.BigPictureStyle.class) || Intrinsics.areEqual(cls, Notification.InboxStyle.class)) {
            if (z) {
                charSequenceAccess$getCharSequenceExtraUnlessEmpty = PromotedNotificationContentExtractorKt.access$getCharSequenceExtraUnlessEmpty(notification, "android.title.big");
            }
        } else if (Intrinsics.areEqual(cls, Notification.CallStyle.class)) {
            Bundle bundle = notification.extras;
            Person person = bundle != null ? (Person) bundle.getParcelable("android.callPerson", Person.class) : null;
            if (person != null && (name = person.getName()) != null && name.length() != 0) {
                charSequenceAccess$getCharSequenceExtraUnlessEmpty = name;
            }
        }
        return charSequenceAccess$getCharSequenceExtraUnlessEmpty == null ? PromotedNotificationContentExtractorKt.access$getCharSequenceExtraUnlessEmpty(notification, "android.title") : charSequenceAccess$getCharSequenceExtraUnlessEmpty;
    }

    public final void extractCallStyleContent(Notification notification, PromotedNotificationContentModel.Builder builder, RowImageInflaterImpl$useForContentModel$1 rowImageInflaterImpl$useForContentModel$1) {
        Icon icon = (Icon) notification.extras.getParcelable("android.verificationIcon", Icon.class);
        builder.verificationIcon = icon != null ? rowImageInflaterImpl$useForContentModel$1.getImageModel(icon, ImageModelProvider$ImageSizeClass.SmallSquare, this.skeletonImageTransform) : null;
        builder.verificationText = PromotedNotificationContentExtractorKt.access$getCharSequenceExtraUnlessEmpty(notification, "android.verificationText");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    @Override // com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels extractContent(com.android.systemui.statusbar.notification.collection.NotificationEntry r18, android.app.Notification.Builder r19, int r20, com.android.systemui.statusbar.notification.row.RowImageInflaterImpl$useForContentModel$1 r21, android.content.Context r22, android.content.Context r23) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractorImpl.extractContent(com.android.systemui.statusbar.notification.collection.NotificationEntry, android.app.Notification$Builder, int, com.android.systemui.statusbar.notification.row.RowImageInflaterImpl$useForContentModel$1, android.content.Context, android.content.Context):com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels");
    }
}
