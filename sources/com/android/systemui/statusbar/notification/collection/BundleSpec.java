package com.android.systemui.statusbar.notification.collection;

import android.R;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleSpec {
    public final int bucket;
    public final int bundleType;
    public final int icon;
    public final String key;
    public final int summaryText;
    public final int titleText;
    public static final BundleSpec PROMOTIONS = new BundleSpec(R.string.relationTypeRelative, com.android.wm.shell.R.string.notification_guts_promotions_summary, com.android.wm.shell.R.drawable.ic_promotions, 13, 1, "android.app.promotions");
    public static final BundleSpec SOCIAL_MEDIA = new BundleSpec(R.string.status_bar_sensors_off, com.android.wm.shell.R.string.notification_guts_social_summary, com.android.wm.shell.R.drawable.ic_social, 11, 2, "android.app.social");
    public static final BundleSpec NEWS = new BundleSpec(R.string.notification_app_name_system, com.android.wm.shell.R.string.notification_guts_news_summary, com.android.wm.shell.R.drawable.ic_news, 10, 3, "android.app.news");
    public static final BundleSpec RECOMMENDED = new BundleSpec(R.string.resolver_turn_on_work_apps, com.android.wm.shell.R.string.notification_guts_recs_summary, com.android.wm.shell.R.drawable.ic_recs, 12, 4, "android.app.recs");

    public BundleSpec(int i, int i2, int i3, int i4, int i5, String str) {
        this.key = str;
        this.titleText = i;
        this.summaryText = i2;
        this.icon = i3;
        this.bucket = i4;
        this.bundleType = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BundleSpec)) {
            return false;
        }
        BundleSpec bundleSpec = (BundleSpec) obj;
        return this.key.equals(bundleSpec.key) && this.titleText == bundleSpec.titleText && this.summaryText == bundleSpec.summaryText && this.icon == bundleSpec.icon && this.bucket == bundleSpec.bucket && this.bundleType == bundleSpec.bundleType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bundleType) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bucket, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.icon, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.summaryText, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.titleText, this.key.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.titleText, "BundleSpec(key=", this.key, ", titleText=", ", summaryText=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM791m, this.summaryText, ", icon=", this.icon, ", bucket=");
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(sbM791m, this.bucket, ", bundleType=", this.bundleType, ")");
    }
}
