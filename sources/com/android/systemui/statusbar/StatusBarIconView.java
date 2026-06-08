package com.android.systemui.statusbar;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.FloatProperty;
import android.util.Log;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.notification.NotificationContentDescription;
import com.android.systemui.statusbar.notification.NotificationDozeHelper;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.phone.NotificationIconContainer$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconView extends AnimatedImageView implements StatusIconDisplayable {
    public static final AnonymousClass1 DOT_APPEAR_AMOUNT;
    public static final AnonymousClass1 ICON_APPEAR_AMOUNT;
    public int mAnimationStartColor;
    public final boolean mBlocked;
    public BundleEntry mBundleEntry;
    public int mCachedContrastBackgroundColor;
    public ValueAnimator mColorAnimator;
    public final StatusBarIconView$$ExternalSyntheticLambda0 mColorUpdater;
    public final Configuration mConfiguration;
    public int mContrastedDrawableColor;
    public int mCurrentSetColor;
    public int mDecorColor;
    public ObjectAnimator mDotAnimator;
    public float mDotAppearAmount;
    public final Paint mDotPaint;
    public float mDotRadius;
    public float mDozeAmount;
    public final NotificationDozeHelper mDozer;
    public int mDrawableColor;
    public StatusBarIcon mIcon;
    public float mIconAppearAmount;
    public ObjectAnimator mIconAppearAnimator;
    public int mIconColor;
    public float mIconScale;
    public boolean mIncreasedSize;
    public float[] mMatrix;
    public ColorMatrixColorFilter mMatrixColorFilter;
    int mNewStatusBarIconSize;
    public boolean mNightMode;
    public StatusBarNotification mNotification;
    int mOriginalStatusBarIconSize;
    float mScaleToFitNewIconSize;
    public boolean mShowsConversation;
    public final String mSlot;
    public int mStaticDotRadius;
    int mStatusBarIconDrawingSize;
    public int mStatusBarIconDrawingSizeIncreased;
    public float mSystemIconDefaultScale;
    public float mSystemIconDesiredHeight;
    public float mSystemIconIntrinsicHeight;
    public int mVisibleState;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.systemui.statusbar.StatusBarIconView$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.statusbar.StatusBarIconView$1] */
    static {
        final int i = 0;
        ICON_APPEAR_AMOUNT = new FloatProperty("iconAppearAmount") { // from class: com.android.systemui.statusbar.StatusBarIconView.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(((StatusBarIconView) obj).mIconAppearAmount);
                    default:
                        return Float.valueOf(((StatusBarIconView) obj).mDotAppearAmount);
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        StatusBarIconView statusBarIconView = (StatusBarIconView) obj;
                        if (statusBarIconView.mIconAppearAmount != f) {
                            statusBarIconView.mIconAppearAmount = f;
                            statusBarIconView.invalidate();
                        }
                        break;
                    default:
                        StatusBarIconView statusBarIconView2 = (StatusBarIconView) obj;
                        if (statusBarIconView2.mDotAppearAmount != f) {
                            statusBarIconView2.mDotAppearAmount = f;
                            statusBarIconView2.invalidate();
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        DOT_APPEAR_AMOUNT = new FloatProperty("dot_appear_amount") { // from class: com.android.systemui.statusbar.StatusBarIconView.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i2) {
                    case 0:
                        return Float.valueOf(((StatusBarIconView) obj).mIconAppearAmount);
                    default:
                        return Float.valueOf(((StatusBarIconView) obj).mDotAppearAmount);
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        StatusBarIconView statusBarIconView = (StatusBarIconView) obj;
                        if (statusBarIconView.mIconAppearAmount != f) {
                            statusBarIconView.mIconAppearAmount = f;
                            statusBarIconView.invalidate();
                        }
                        break;
                    default:
                        StatusBarIconView statusBarIconView2 = (StatusBarIconView) obj;
                        if (statusBarIconView2.mDotAppearAmount != f) {
                            statusBarIconView2.mDotAppearAmount = f;
                            statusBarIconView2.invalidate();
                        }
                        break;
                }
            }
        };
    }

    public StatusBarIconView(Context context, String str, StatusBarNotification statusBarNotification, boolean z) {
        super(context);
        this.mSystemIconDesiredHeight = 15.0f;
        this.mSystemIconIntrinsicHeight = 17.0f;
        this.mSystemIconDefaultScale = 0.88235295f;
        this.mStatusBarIconDrawingSizeIncreased = 1;
        this.mStatusBarIconDrawingSize = 1;
        this.mOriginalStatusBarIconSize = 1;
        this.mNewStatusBarIconSize = 1;
        this.mScaleToFitNewIconSize = 1.0f;
        this.mIconScale = 1.0f;
        this.mDotPaint = new Paint(1);
        this.mVisibleState = 0;
        this.mIconAppearAmount = 1.0f;
        this.mCurrentSetColor = 0;
        this.mAnimationStartColor = 0;
        StatusBarIconView$$ExternalSyntheticLambda0 statusBarIconView$$ExternalSyntheticLambda0 = new StatusBarIconView$$ExternalSyntheticLambda0();
        statusBarIconView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mColorUpdater = statusBarIconView$$ExternalSyntheticLambda0;
        this.mCachedContrastBackgroundColor = 0;
        NotificationDozeHelper notificationDozeHelper = new NotificationDozeHelper();
        notificationDozeHelper.mGrayscaleColorMatrix = new ColorMatrix();
        VarHandle.storeStoreFence();
        this.mDozer = notificationDozeHelper;
        this.mBlocked = z;
        this.mSlot = str;
        setNotification(statusBarNotification, statusBarNotification != null ? NotificationContentDescription.contentDescForNotification(((ImageView) this).mContext, statusBarNotification.getNotification()) : null);
        setScaleType(ImageView.ScaleType.CENTER);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        this.mConfiguration = configuration;
        this.mNightMode = (configuration.uiMode & 48) == 32;
        if (this.mNotification != null || this.mBundleEntry != null) {
            setDecorColor(getContext().getColor(this.mNightMode ? R.color.notification_secondary_text_color_light : R.color.overview_background));
        }
        reloadDimens();
        maybeUpdateIconScaleDimens();
        setCropToPadding(true);
    }

    public static String getVisibleStateString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "HIDDEN" : "DOT" : "ICON";
    }

    public final void debug(int i) {
        super.debug(i);
        Log.d("View", ImageView.debugIndent(i) + "slot=" + this.mSlot);
        Log.d("View", ImageView.debugIndent(i) + "icon=" + this.mIcon);
    }

    @Override // android.view.View
    public final void getDrawingRect(Rect rect) {
        super.getDrawingRect(rect);
        float translationX = getTranslationX();
        float translationY = getTranslationY();
        rect.left = (int) (rect.left + translationX);
        rect.right = (int) (rect.right + translationX);
        rect.top = (int) (rect.top + translationY);
        rect.bottom = (int) (rect.bottom + translationY);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0108 A[PHI: r0 r16
  0x0108: PHI (r0v10 android.graphics.drawable.Drawable) = 
  (r0v6 android.graphics.drawable.Drawable)
  (r0v6 android.graphics.drawable.Drawable)
  (r0v12 android.graphics.drawable.Drawable)
  (r0v6 android.graphics.drawable.Drawable)
  (r0v6 android.graphics.drawable.Drawable)
 binds: [B:89:0x01d5, B:87:0x01d1, B:85:0x0197, B:65:0x0115, B:60:0x0106] A[DONT_GENERATE, DONT_INLINE]
  0x0108: PHI (r16v4 long) = (r16v3 long), (r16v5 long), (r16v5 long), (r16v5 long), (r16v5 long) binds: [B:89:0x01d5, B:87:0x01d1, B:85:0x0197, B:65:0x0115, B:60:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable getIcon(com.android.internal.statusbar.StatusBarIcon r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.StatusBarIconView.getIcon(com.android.internal.statusbar.StatusBarIcon):android.graphics.drawable.Drawable");
    }

    public final float getIconScaleIncreased() {
        return this.mStatusBarIconDrawingSizeIncreased / this.mStatusBarIconDrawingSize;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final String getSlot() {
        return this.mSlot;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final int getVisibleState() {
        return this.mVisibleState;
    }

    @Override // com.android.systemui.statusbar.AnimatedImageView, android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final boolean isIconBlocked() {
        return this.mBlocked;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final boolean isIconVisible() {
        StatusBarIcon statusBarIcon = this.mIcon;
        return statusBarIcon != null && statusBarIcon.visible;
    }

    public void maybeUpdateIconScaleDimens() {
        int i;
        int i2;
        StatusBarIcon statusBarIcon;
        if (this.mNotification == null && this.mBundleEntry == null && ((statusBarIcon = this.mIcon) == null || statusBarIcon.shape != StatusBarIcon.Shape.FIXED_SPACE)) {
            float intrinsicHeight = getDrawable() != null ? getDrawable().getIntrinsicHeight() : this.mSystemIconIntrinsicHeight;
            this.mIconScale = (intrinsicHeight != 0.0f ? this.mSystemIconDesiredHeight / intrinsicHeight : this.mSystemIconDefaultScale) * this.mScaleToFitNewIconSize;
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        float fMin = 1.0f;
        if (getDrawable() != null && layoutParams != null && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth();
            float intrinsicHeight2 = getDrawable().getIntrinsicHeight();
            float fMin2 = Math.min(i / intrinsicWidth, i2 / intrinsicHeight2);
            if (fMin2 > 1.0f) {
                fMin2 = 1.0f;
            }
            float f = this.mOriginalStatusBarIconSize;
            float fMin3 = Math.min(f / (intrinsicWidth * fMin2), f / (intrinsicHeight2 * fMin2));
            fMin = fMin3 > 1.0f ? Math.min(fMin3, 1.0f / fMin2) : fMin3;
        }
        this.mIconScale = ((this.mIncreasedSize ? this.mStatusBarIconDrawingSizeIncreased : this.mStatusBarIconDrawingSize) / this.mOriginalStatusBarIconSize) * fMin * this.mScaleToFitNewIconSize;
        updatePivot();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        if ((iDiff & 1073745920) != 0) {
            updateIconDimens();
        }
        boolean z = (configuration.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
            if (this.mNotification == null && this.mBundleEntry == null) {
                return;
            }
            setDecorColor(getContext().getColor(this.mNightMode ? R.color.notification_secondary_text_color_light : R.color.overview_background));
        }
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        int tint = DarkIconDispatcher.getTint(arrayList, this, i);
        setImageTintList(ColorStateList.valueOf(tint));
        setDecorColor(tint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float fInterpolate;
        if (this.mIconAppearAmount > 0.0f) {
            canvas.save();
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            float f = this.mIconScale;
            float f2 = this.mIconAppearAmount;
            canvas.scale(f * f2, f * f2, width, height);
            super.onDraw(canvas);
            canvas.restore();
        }
        if (this.mDotAppearAmount != 0.0f) {
            float fAlpha = Color.alpha(this.mDecorColor) / 255.0f;
            float f3 = this.mDotAppearAmount;
            if (f3 <= 1.0f) {
                fInterpolate = this.mDotRadius * f3;
            } else {
                float f4 = f3 - 1.0f;
                fAlpha *= 1.0f - f4;
                fInterpolate = NotificationUtils.interpolate(this.mDotRadius, getWidth() / 4, f4);
            }
            this.mDotPaint.setAlpha((int) (fAlpha * 255.0f));
            canvas.drawCircle(this.mNewStatusBarIconSize / 2, getHeight() / 2, fInterpolate, this.mDotPaint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        StatusBarNotification statusBarNotification = this.mNotification;
        if (statusBarNotification != null) {
            accessibilityEvent.setParcelableData(statusBarNotification.getNotification());
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updatePivot();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mNotification == null && this.mBundleEntry == null) {
            setMeasuredDimension((int) (getMeasuredWidth() * this.mScaleToFitNewIconSize), getMeasuredHeight());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        updateDrawable(true);
    }

    public final void reloadDimens() {
        boolean z = this.mDotRadius == ((float) this.mStaticDotRadius);
        Resources resources = getResources();
        this.mStaticDotRadius = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.overflow_dot_radius);
        this.mOriginalStatusBarIconSize = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.status_bar_icon_size);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.status_bar_icon_size_sp);
        this.mNewStatusBarIconSize = dimensionPixelSize;
        this.mScaleToFitNewIconSize = dimensionPixelSize / this.mOriginalStatusBarIconSize;
        this.mStatusBarIconDrawingSizeIncreased = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.status_bar_icon_drawing_size_dark);
        this.mStatusBarIconDrawingSize = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.status_bar_icon_drawing_size);
        if (z) {
            this.mDotRadius = this.mStaticDotRadius;
        }
        this.mSystemIconDesiredHeight = resources.getDimension(R.dimen.text_size_subtitle_material_toolbar);
        float dimension = resources.getDimension(R.dimen.text_size_subhead_material);
        this.mSystemIconIntrinsicHeight = dimension;
        this.mSystemIconDefaultScale = this.mSystemIconDesiredHeight / dimension;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean set(com.android.internal.statusbar.StatusBarIcon r7) {
        /*
            r6 = this;
            com.android.internal.statusbar.StatusBarIcon r0 = r6.mIcon
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L52
            android.graphics.drawable.Icon r0 = r0.icon
            android.graphics.drawable.Icon r3 = r7.icon
            if (r0 != r3) goto Le
        Lc:
            r0 = r1
            goto L4e
        Le:
            int r4 = r0.getType()
            int r5 = r3.getType()
            if (r4 == r5) goto L1a
        L18:
            r0 = r2
            goto L4e
        L1a:
            int r4 = r0.getType()
            r5 = 2
            if (r4 == r5) goto L35
            r5 = 4
            if (r4 == r5) goto L28
            r5 = 6
            if (r4 == r5) goto L28
            goto L18
        L28:
            java.lang.String r0 = r0.getUriString()
            java.lang.String r3 = r3.getUriString()
            boolean r0 = r0.equals(r3)
            goto L4e
        L35:
            java.lang.String r4 = r0.getResPackage()
            java.lang.String r5 = r3.getResPackage()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L18
            int r0 = r0.getResId()
            int r3 = r3.getResId()
            if (r0 != r3) goto L18
            goto Lc
        L4e:
            if (r0 == 0) goto L52
            r0 = r1
            goto L53
        L52:
            r0 = r2
        L53:
            if (r0 == 0) goto L5f
            com.android.internal.statusbar.StatusBarIcon r3 = r6.mIcon
            int r3 = r3.iconLevel
            int r4 = r7.iconLevel
            if (r3 != r4) goto L5f
            r3 = r1
            goto L60
        L5f:
            r3 = r2
        L60:
            com.android.internal.statusbar.StatusBarIcon r4 = r6.mIcon
            if (r4 == 0) goto L6c
            boolean r4 = r4.visible
            boolean r5 = r7.visible
            if (r4 != r5) goto L6c
            r4 = r1
            goto L6d
        L6c:
            r4 = r2
        L6d:
            com.android.internal.statusbar.StatusBarIcon r5 = r7.clone()
            r6.mIcon = r5
            java.lang.CharSequence r5 = r7.contentDescription
            r6.setContentDescription(r5)
            if (r0 != 0) goto L8b
            boolean r0 = r6.updateDrawable(r2)
            if (r0 != 0) goto L81
            return r2
        L81:
            r0 = 2131362778(0x7f0a03da, float:1.8345346E38)
            r5 = 0
            r6.setTag(r0, r5)
            r6.maybeUpdateIconScaleDimens()
        L8b:
            if (r3 != 0) goto L92
            int r0 = r7.iconLevel
            r6.setImageLevel(r0)
        L92:
            com.android.internal.statusbar.StatusBarIcon$Shape r0 = r7.shape
            com.android.internal.statusbar.StatusBarIcon$Shape r3 = com.android.internal.statusbar.StatusBarIcon.Shape.FIXED_SPACE
            if (r0 != r3) goto L9d
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_CENTER
            r6.setScaleType(r0)
        L9d:
            if (r4 != 0) goto Lad
            boolean r7 = r7.visible
            if (r7 == 0) goto La8
            boolean r7 = r6.mBlocked
            if (r7 != 0) goto La8
            goto Laa
        La8:
            r2 = 8
        Laa:
            r6.setVisibility(r2)
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.StatusBarIconView.set(com.android.internal.statusbar.StatusBarIcon):boolean");
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setDecorColor(int i) {
        this.mDecorColor = i;
        updateDecorColor();
    }

    public final void setNotification(StatusBarNotification statusBarNotification, CharSequence charSequence) {
        this.mNotification = statusBarNotification;
        if (!TextUtils.isEmpty(charSequence)) {
            setContentDescription(charSequence);
        }
        maybeUpdateIconScaleDimens();
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setStaticDrawableColor(int i) {
        this.mDrawableColor = i;
        this.mCurrentSetColor = i;
        updateIconColor();
        updateContrastedStaticColor();
        this.mIconColor = i;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setVisibleState(int i) {
        setVisibleState(i, true, null);
    }

    @Override // android.view.View
    public final String toString() {
        return "StatusBarIconView(slot='" + this.mSlot + "' alpha=" + getAlpha() + " icon=" + this.mIcon + " visibleState=" + getVisibleStateString(this.mVisibleState) + " iconColor=#" + Integer.toHexString(this.mIconColor) + " staticDrawableColor=#" + Integer.toHexString(this.mDrawableColor) + " decorColor=#" + Integer.toHexString(this.mDecorColor) + " animationStartColor=#" + Integer.toHexString(this.mAnimationStartColor) + " currentSetColor=#" + Integer.toHexString(this.mCurrentSetColor) + " notification=" + this.mNotification + ')';
    }

    public final void updateContrastedStaticColor() {
        if (Color.alpha(this.mCachedContrastBackgroundColor) != 255) {
            this.mContrastedDrawableColor = this.mDrawableColor;
            return;
        }
        int iResolveContrastColor = this.mDrawableColor;
        if (!ContrastColorUtil.satisfiesTextContrast(this.mCachedContrastBackgroundColor, iResolveContrastColor)) {
            float[] fArr = new float[3];
            ColorUtils.colorToHSL(this.mDrawableColor, fArr);
            if (fArr[1] < 0.2f) {
                iResolveContrastColor = 0;
            }
            iResolveContrastColor = ContrastColorUtil.resolveContrastColor(((ImageView) this).mContext, iResolveContrastColor, this.mCachedContrastBackgroundColor, !ContrastColorUtil.isColorLight(this.mCachedContrastBackgroundColor));
        }
        this.mContrastedDrawableColor = iResolveContrastColor;
    }

    public final void updateDecorColor() {
        int iInterpolateColors = NotificationUtils.interpolateColors(this.mDecorColor, this.mDozeAmount, -1);
        if (this.mDotPaint.getColor() != iInterpolateColors) {
            this.mDotPaint.setColor(iInterpolateColors);
            if (this.mDotAppearAmount != 0.0f) {
                invalidate();
            }
        }
    }

    public final boolean updateDrawable(boolean z) {
        if (this.mIcon == null) {
            return false;
        }
        try {
            Trace.beginSection("StatusBarIconView#updateDrawable()");
            Drawable icon = getIcon(this.mIcon);
            if (icon != null) {
                if (z) {
                    setImageDrawable(null);
                }
                setImageDrawable(icon);
                getLayoutDirection();
                return true;
            }
            Log.w("StatusBarIconView", "No icon for slot " + this.mSlot + "; " + this.mIcon.icon);
            return false;
        } catch (OutOfMemoryError unused) {
            Log.w("StatusBarIconView", "OOM while inflating " + this.mIcon.icon + " for slot " + this.mSlot);
            return false;
        } finally {
            Trace.endSection();
        }
    }

    public final void updateIconColor() {
        if (this.mShowsConversation) {
            setColorFilter((ColorFilter) null);
            return;
        }
        if (this.mCurrentSetColor == 0) {
            NotificationDozeHelper notificationDozeHelper = this.mDozer;
            float f = this.mDozeAmount;
            if (f > 0.0f) {
                notificationDozeHelper.mGrayscaleColorMatrix.setSaturation(1.0f - f);
                setColorFilter(new ColorMatrixColorFilter(notificationDozeHelper.mGrayscaleColorMatrix));
                return;
            } else {
                notificationDozeHelper.getClass();
                setColorFilter((ColorFilter) null);
                return;
            }
        }
        if (this.mMatrixColorFilter == null) {
            this.mMatrix = new float[20];
            this.mMatrixColorFilter = new ColorMatrixColorFilter(this.mMatrix);
        }
        int iInterpolateColors = NotificationUtils.interpolateColors(this.mCurrentSetColor, this.mDozeAmount, -1);
        float[] fArr = this.mMatrix;
        float f2 = this.mDozeAmount * 0.67f;
        Arrays.fill(fArr, 0.0f);
        fArr[4] = Color.red(iInterpolateColors);
        fArr[9] = Color.green(iInterpolateColors);
        fArr[14] = Color.blue(iInterpolateColors);
        fArr[18] = (Color.alpha(iInterpolateColors) / 255.0f) + f2;
        this.mMatrixColorFilter.setColorMatrixArray(this.mMatrix);
        setColorFilter((ColorFilter) null);
        setColorFilter(this.mMatrixColorFilter);
    }

    public final void updateIconDimens() {
        Trace.beginSection("StatusBarIconView#updateIconDimens");
        try {
            reloadDimens();
            updateDrawable(true);
            maybeUpdateIconScaleDimens();
        } finally {
            Trace.endSection();
        }
    }

    public final void updatePivot() {
        if (isLayoutRtl()) {
            setPivotX(((this.mIconScale + 1.0f) / 2.0f) * getWidth());
        } else {
            setPivotX(((1.0f - this.mIconScale) / 2.0f) * getWidth());
        }
        setPivotY((getHeight() - (this.mIconScale * getWidth())) / 2.0f);
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setVisibleState(int i, boolean z) {
        setVisibleState(i, z, null);
    }

    public final void setVisibleState(int i, boolean z, final NotificationIconContainer$$ExternalSyntheticLambda0 notificationIconContainer$$ExternalSyntheticLambda0) {
        float f;
        Interpolator interpolator;
        boolean z2;
        boolean z3 = false;
        if (i != this.mVisibleState) {
            this.mVisibleState = i;
            ObjectAnimator objectAnimator = this.mIconAppearAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = this.mDotAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            float f2 = 1.0f;
            if (z) {
                Interpolator interpolator2 = Interpolators.FAST_OUT_LINEAR_IN;
                if (i == 0) {
                    interpolator = Interpolators.LINEAR_OUT_SLOW_IN;
                    f = 1.0f;
                } else {
                    f = 0.0f;
                    interpolator = interpolator2;
                }
                float f3 = this.mIconAppearAmount;
                if (f != f3) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, ICON_APPEAR_AMOUNT, f3, f);
                    this.mIconAppearAnimator = objectAnimatorOfFloat;
                    objectAnimatorOfFloat.setInterpolator(interpolator);
                    this.mIconAppearAnimator.setDuration(100L);
                    this.mIconAppearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.StatusBarIconView.4
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            StatusBarIconView.this.mIconAppearAnimator = null;
                            Runnable runnable = notificationIconContainer$$ExternalSyntheticLambda0;
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    });
                    this.mIconAppearAnimator.start();
                    z2 = true;
                } else {
                    z2 = false;
                }
                float f4 = i == 0 ? 2.0f : 0.0f;
                if (i == 1) {
                    interpolator2 = Interpolators.LINEAR_OUT_SLOW_IN;
                } else {
                    f2 = f4;
                }
                float f5 = this.mDotAppearAmount;
                if (f2 != f5) {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, DOT_APPEAR_AMOUNT, f5, f2);
                    this.mDotAnimator = objectAnimatorOfFloat2;
                    objectAnimatorOfFloat2.setInterpolator(interpolator2);
                    this.mDotAnimator.setDuration(100L);
                    final boolean z4 = !z2;
                    this.mDotAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.StatusBarIconView.5
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Runnable runnable;
                            StatusBarIconView.this.mDotAnimator = null;
                            if (!z4 || (runnable = notificationIconContainer$$ExternalSyntheticLambda0) == null) {
                                return;
                            }
                            runnable.run();
                        }
                    });
                    this.mDotAnimator.start();
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                float f6 = i == 0 ? 1.0f : 0.0f;
                if (this.mIconAppearAmount != f6) {
                    this.mIconAppearAmount = f6;
                    invalidate();
                }
                float f7 = i == 1 ? 1.0f : i == 0 ? 2.0f : 0.0f;
                if (this.mDotAppearAmount != f7) {
                    this.mDotAppearAmount = f7;
                    invalidate();
                }
            }
        }
        if (z3 || notificationIconContainer$$ExternalSyntheticLambda0 == null) {
            return;
        }
        notificationIconContainer$$ExternalSyntheticLambda0.run();
    }
}
