package com.android.launcher3.icons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.ClockDrawableWrapper;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.PlaceHolderDrawableDelegate;
import com.android.launcher3.icons.cache.CacheLookupFlag;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BitmapInfo {
    public static final Bitmap LOW_RES_ICON;
    public static final BitmapInfo LOW_RES_INFO;
    public final int color;
    public final IconShape defaultIconShape;
    public final FastBitmapDrawableDelegate.DelegateFactory delegateFactory;
    public final int flags;
    public final Bitmap icon;
    public final ThemedBitmap themedBitmap;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BadgeDrawableInfo extends Record {
        public final int colorRes;
        public final int drawableRes;

        public BadgeDrawableInfo(int i, int i2) {
            this.drawableRes = i;
            this.colorRes = i2;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BadgeDrawableInfo)) {
                return false;
            }
            BadgeDrawableInfo badgeDrawableInfo = (BadgeDrawableInfo) obj;
            return this.drawableRes == badgeDrawableInfo.drawableRes && this.colorRes == badgeDrawableInfo.colorRes;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return Integer.hashCode(this.colorRes) + (Integer.hashCode(this.drawableRes) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.drawableRes, this.colorRes, "BadgeDrawableInfo(drawableRes=", ", colorRes=", ")");
        }
    }

    static {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
        LOW_RES_ICON = bitmapCreateBitmap;
        int i = 0;
        LOW_RES_INFO = new BitmapInfo(bitmapCreateBitmap, i, 0, IconShape.EMPTY, 116);
    }

    public BitmapInfo(Bitmap bitmap, int i, int i2, IconShape iconShape, ThemedBitmap themedBitmap, FastBitmapDrawableDelegate.DelegateFactory delegateFactory) {
        this.icon = bitmap;
        this.color = i;
        this.flags = i2;
        this.defaultIconShape = iconShape;
        this.themedBitmap = themedBitmap;
        this.delegateFactory = delegateFactory;
    }

    public static BitmapInfo copy$default(BitmapInfo bitmapInfo, ThemedBitmap themedBitmap, ClockDrawableWrapper.ClockAnimationInfo clockAnimationInfo, int i) {
        Bitmap bitmap = bitmapInfo.icon;
        int i2 = bitmapInfo.color;
        int i3 = bitmapInfo.flags;
        IconShape iconShape = bitmapInfo.defaultIconShape;
        if ((i & 16) != 0) {
            themedBitmap = bitmapInfo.themedBitmap;
        }
        ThemedBitmap themedBitmap2 = themedBitmap;
        FastBitmapDrawableDelegate.DelegateFactory delegateFactory = clockAnimationInfo;
        if ((i & 64) != 0) {
            delegateFactory = bitmapInfo.delegateFactory;
        }
        return new BitmapInfo(bitmap, i2, i3, iconShape, themedBitmap2, delegateFactory);
    }

    public static FastBitmapDrawable newIcon$default(BitmapInfo bitmapInfo, Context context, int i, int i2) throws Exception {
        FastBitmapDrawableDelegate.DelegateFactory delegateFactoryNewDelegateFactory;
        int i3 = (i2 & 2) != 0 ? 0 : i;
        ThemedBitmap themedBitmap = bitmapInfo.themedBitmap;
        IconShape iconShape = bitmapInfo.defaultIconShape;
        CacheLookupFlag[] cacheLookupFlagArr = CacheLookupFlag.flagCache;
        boolean zAreEqual = Intrinsics.areEqual(LOW_RES_ICON, bitmapInfo.icon);
        CacheLookupFlag[] cacheLookupFlagArr2 = CacheLookupFlag.flagCache;
        CacheLookupFlag cacheLookupFlag = zAreEqual ? cacheLookupFlagArr2[1] : cacheLookupFlagArr2[0];
        boolean z = themedBitmap != null;
        int i4 = cacheLookupFlag.flag;
        if (((z ? cacheLookupFlagArr2[i4 | 8] : cacheLookupFlagArr2[i4 & (-9)]).flag & 1) != 0) {
            PlaceHolderDrawableDelegate.PlaceHolderDelegateFactory placeHolderDelegateFactory = new PlaceHolderDrawableDelegate.PlaceHolderDelegateFactory();
            GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.loadingIconColor});
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.close();
                placeHolderDelegateFactory.loadingColor = color;
                VarHandle.storeStoreFence();
                delegateFactoryNewDelegateFactory = placeHolderDelegateFactory;
            } finally {
            }
        } else {
            delegateFactoryNewDelegateFactory = ((i3 & 1) == 0 || themedBitmap == null || themedBitmap == ThemedBitmap.NOT_SUPPORTED) ? bitmapInfo.delegateFactory : themedBitmap.newDelegateFactory(bitmapInfo, context);
        }
        FastBitmapDrawableDelegate.DelegateFactory delegateFactory = delegateFactoryNewDelegateFactory;
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$12 = GraphicsUtils.sOnNewBitmapRunnable;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(new int[]{R.attr.disabledIconAlpha});
        try {
            float f = typedArrayObtainStyledAttributes2.getFloat(0, 1.0f);
            typedArrayObtainStyledAttributes2.close();
            UserBadgeDrawable userBadgeDrawable = null;
            if ((i3 & 2) == 0) {
                boolean z2 = (i3 & 1) != 0;
                if (!((i3 & 4) != 0)) {
                    int i5 = bitmapInfo.flags;
                    BadgeDrawableInfo badgeDrawableInfo = (i5 & 2) != 0 ? new BadgeDrawableInfo(R.drawable.ic_instant_app_badge, R.color.badge_tint_instant) : (i5 & 1) != 0 ? new BadgeDrawableInfo(R.drawable.ic_work_app_badge, R.color.badge_tint_work) : (i5 & 4) != 0 ? new BadgeDrawableInfo(R.drawable.ic_clone_app_badge, R.color.badge_tint_clone) : (i5 & 8) != 0 ? new BadgeDrawableInfo(R.drawable.ic_private_profile_app_badge, R.color.badge_tint_private) : null;
                    if (badgeDrawableInfo != null) {
                        int i6 = badgeDrawableInfo.drawableRes;
                        int i7 = badgeDrawableInfo.colorRes;
                        userBadgeDrawable = new UserBadgeDrawable(context.getDrawable(i6));
                        userBadgeDrawable.mPaint = new Paint(1);
                        userBadgeDrawable.mShouldDrawBackground = true;
                        userBadgeDrawable.mIsThemed = z2;
                        if (z2) {
                            userBadgeDrawable.mutate();
                            userBadgeDrawable.mBaseColor = context.getColor(R.color.themed_badge_icon_color);
                            userBadgeDrawable.mBgColor = context.getColor(R.color.themed_badge_icon_background_color);
                        } else {
                            userBadgeDrawable.mBaseColor = context.getColor(i7);
                            userBadgeDrawable.mBgColor = -1;
                        }
                        userBadgeDrawable.setTint(userBadgeDrawable.mBaseColor);
                        VarHandle.storeStoreFence();
                    }
                }
            }
            return new FastBitmapDrawable(bitmapInfo, iconShape, delegateFactory, i3, f, userBadgeDrawable);
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapInfo)) {
            return false;
        }
        BitmapInfo bitmapInfo = (BitmapInfo) obj;
        return Intrinsics.areEqual(this.icon, bitmapInfo.icon) && this.color == bitmapInfo.color && this.flags == bitmapInfo.flags && Intrinsics.areEqual(this.defaultIconShape, bitmapInfo.defaultIconShape) && Intrinsics.areEqual(this.themedBitmap, bitmapInfo.themedBitmap) && Intrinsics.areEqual(this.delegateFactory, bitmapInfo.delegateFactory);
    }

    public final int hashCode() {
        int iHashCode = (this.defaultIconShape.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.flags, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.color, this.icon.hashCode() * 31, 31), 31)) * 31;
        ThemedBitmap themedBitmap = this.themedBitmap;
        return this.delegateFactory.hashCode() + ((iHashCode + (themedBitmap == null ? 0 : themedBitmap.hashCode())) * 961);
    }

    public final String toString() {
        return "BitmapInfo(icon=" + this.icon + ", color=" + this.color + ", flags=" + this.flags + ", defaultIconShape=" + this.defaultIconShape + ", themedBitmap=" + this.themedBitmap + ", badgeInfo=null, delegateFactory=" + this.delegateFactory + ")";
    }

    public /* synthetic */ BitmapInfo(Bitmap bitmap, int i, int i2, IconShape iconShape, int i3) {
        this(bitmap, i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? IconShape.EMPTY : iconShape, null, FastBitmapDrawableDelegate.SimpleDelegateFactory.INSTANCE);
    }
}
