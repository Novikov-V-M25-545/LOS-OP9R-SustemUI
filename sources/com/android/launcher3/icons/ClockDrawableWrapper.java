package com.android.launcher3.icons;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import java.lang.invoke.VarHandle;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockDrawableWrapper extends AdaptiveIconDrawable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ClockAnimationInfo animationInfo;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockAnimationInfo implements FastBitmapDrawableDelegate.DelegateFactory {
        public final Drawable.ConstantState baseDrawableState;
        public final int defaultHour;
        public final int defaultMinute;
        public final int defaultSecond;
        public final int hourLayerIndex;
        public final int minuteLayerIndex;
        public final int secondLayerIndex;
        public final Shader shader;
        public final int themeFgColor;

        public ClockAnimationInfo(int i, int i2, int i3, int i4, int i5, int i6, Drawable.ConstantState constantState, int i7, Shader shader) {
            this.hourLayerIndex = i;
            this.minuteLayerIndex = i2;
            this.secondLayerIndex = i3;
            this.defaultHour = i4;
            this.defaultMinute = i5;
            this.defaultSecond = i6;
            this.baseDrawableState = constantState;
            this.themeFgColor = i7;
            this.shader = shader;
        }

        public static ClockAnimationInfo copy$default(ClockAnimationInfo clockAnimationInfo, Drawable.ConstantState constantState, int i, Shader shader, int i2) {
            int i3 = clockAnimationInfo.hourLayerIndex;
            int i4 = clockAnimationInfo.minuteLayerIndex;
            int i5 = clockAnimationInfo.secondLayerIndex;
            int i6 = clockAnimationInfo.defaultHour;
            int i7 = clockAnimationInfo.defaultMinute;
            int i8 = clockAnimationInfo.defaultSecond;
            if ((i2 & 64) != 0) {
                constantState = clockAnimationInfo.baseDrawableState;
            }
            Drawable.ConstantState constantState2 = constantState;
            if ((i2 & 128) != 0) {
                i = clockAnimationInfo.themeFgColor;
            }
            int i9 = i;
            if ((i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
                shader = clockAnimationInfo.shader;
            }
            clockAnimationInfo.getClass();
            return new ClockAnimationInfo(i3, i4, i5, i6, i7, i8, constantState2, i9, shader);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean applyTime(java.util.Calendar r9, android.graphics.drawable.LayerDrawable r10) {
            /*
                r8 = this;
                long r0 = java.lang.System.currentTimeMillis()
                r9.setTimeInMillis(r0)
                int r0 = com.android.launcher3.icons.ClockDrawableWrapper.$r8$clinit
                r0 = 10
                r1 = 0
                r2 = 1
                r3 = 12
                int r4 = r8.hourLayerIndex
                r5 = -1
                if (r4 == r5) goto L31
                android.graphics.drawable.Drawable r4 = r10.getDrawable(r4)
                int r6 = r9.get(r0)
                int r7 = r8.defaultHour
                int r7 = 12 - r7
                int r7 = r7 + r6
                int r7 = r7 % r3
                int r7 = r7 * 60
                int r6 = r9.get(r3)
                int r6 = r6 + r7
                boolean r4 = r4.setLevel(r6)
                if (r4 == 0) goto L31
                r4 = r2
                goto L32
            L31:
                r4 = r1
            L32:
                int r6 = r8.minuteLayerIndex
                if (r6 == r5) goto L54
                android.graphics.drawable.Drawable r6 = r10.getDrawable(r6)
                int r3 = r9.get(r3)
                int r7 = r8.defaultMinute
                int r7 = 60 - r7
                int r7 = r7 + r3
                int r7 = r7 % 60
                int r3 = r9.get(r0)
                int r3 = r3 * 60
                int r3 = r3 + r7
                boolean r3 = r6.setLevel(r3)
                if (r3 == 0) goto L54
                r3 = r2
                goto L55
            L54:
                r3 = r1
            L55:
                int r6 = r8.secondLayerIndex
                if (r6 == r5) goto L73
                android.graphics.drawable.Drawable r10 = r10.getDrawable(r6)
                r5 = 13
                int r9 = r9.get(r5)
                int r8 = r8.defaultSecond
                int r8 = 60 - r8
                int r8 = r8 + r9
                int r8 = r8 % 60
                int r8 = r8 * r0
                boolean r8 = r10.setLevel(r8)
                if (r8 == 0) goto L73
                r8 = r2
                goto L74
            L73:
                r8 = r1
            L74:
                if (r4 != 0) goto L7c
                if (r3 != 0) goto L7c
                if (r8 == 0) goto L7b
                goto L7c
            L7b:
                return r1
            L7c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.launcher3.icons.ClockDrawableWrapper.ClockAnimationInfo.applyTime(java.util.Calendar, android.graphics.drawable.LayerDrawable):boolean");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClockAnimationInfo)) {
                return false;
            }
            ClockAnimationInfo clockAnimationInfo = (ClockAnimationInfo) obj;
            return this.hourLayerIndex == clockAnimationInfo.hourLayerIndex && this.minuteLayerIndex == clockAnimationInfo.minuteLayerIndex && this.secondLayerIndex == clockAnimationInfo.secondLayerIndex && this.defaultHour == clockAnimationInfo.defaultHour && this.defaultMinute == clockAnimationInfo.defaultMinute && this.defaultSecond == clockAnimationInfo.defaultSecond && Intrinsics.areEqual(this.baseDrawableState, clockAnimationInfo.baseDrawableState) && this.themeFgColor == clockAnimationInfo.themeFgColor && Intrinsics.areEqual(this.shader, clockAnimationInfo.shader);
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.themeFgColor, (this.baseDrawableState.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.defaultSecond, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.defaultMinute, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.defaultHour, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.secondLayerIndex, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.minuteLayerIndex, Integer.hashCode(this.hourLayerIndex) * 31, 31), 31), 31), 31), 31)) * 31, 31);
            Shader shader = this.shader;
            return iM + (shader == null ? 0 : shader.hashCode());
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
        public final FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
            ClockDrawableDelegate clockDrawableDelegate = new ClockDrawableDelegate();
            clockDrawableDelegate.animInfo = this;
            clockDrawableDelegate.host = fastBitmapDrawable;
            clockDrawableDelegate.time = Calendar.getInstance();
            int i = this.themeFgColor;
            clockDrawableDelegate.themedFgColor = i;
            LayerDrawable layerDrawable = (LayerDrawable) ((AdaptiveIconDrawable) this.baseDrawableState.newDrawable().mutate()).getForeground();
            float extraInsetFraction = AdaptiveIconDrawable.getExtraInsetFraction();
            int i2 = iconShape.pathSize;
            int i3 = (int) (extraInsetFraction * i2);
            int i4 = -i3;
            int i5 = i2 + i3;
            layerDrawable.setBounds(i4, i4, i5, i5);
            GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
            layerDrawable.setColorFilter(GraphicsUtils.getColorMultipliedFilter(i, paint.getColorFilter()));
            clockDrawableDelegate.foreground = layerDrawable;
            VarHandle.storeStoreFence();
            return clockDrawableDelegate;
        }

        public final String toString() {
            Drawable.ConstantState constantState = this.baseDrawableState;
            Shader shader = this.shader;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.hourLayerIndex, this.minuteLayerIndex, "ClockAnimationInfo(hourLayerIndex=", ", minuteLayerIndex=", ", secondLayerIndex=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, this.secondLayerIndex, ", defaultHour=", this.defaultHour, ", defaultMinute=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, this.defaultMinute, ", defaultSecond=", this.defaultSecond, ", baseDrawableState=");
            sbM.append(constantState);
            sbM.append(", themeFgColor=");
            sbM.append(this.themeFgColor);
            sbM.append(", shader=");
            sbM.append(shader);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockDrawableDelegate implements FastBitmapDrawableDelegate, Runnable {
        public ClockAnimationInfo animInfo;
        public LayerDrawable foreground;
        public FastBitmapDrawable host;
        public int themedFgColor;
        public Calendar time;

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public final void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
            Shader shader = this.animInfo.shader;
            canvas.drawBitmap(iconShape.shadowLayer, (Rect) null, rect, paint);
            GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
            float f = iconShape.pathSize;
            int iSave = canvas.save();
            canvas.translate(rect.left, rect.top);
            canvas.scale(rect.width() / f, rect.height() / f);
            float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
            float f3 = f / 2;
            canvas.scale(f2, f2, f3, f3);
            paint.setShader(shader);
            iconShape.shapeRenderer.render(canvas, paint);
            paint.setShader(null);
            canvas.restoreToCount(iSave);
            this.animInfo.applyTime(this.time, this.foreground);
            int iSave2 = canvas.save();
            canvas.translate(rect.left, rect.top);
            canvas.scale(rect.width() / f, rect.height() / f);
            canvas.scale(f2, f2, f3, f3);
            canvas.clipPath(iconShape.path);
            this.foreground.draw(canvas);
            canvas.restoreToCount(iSave2);
            reschedule();
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public final void onVisibilityChanged(boolean z) {
            if (z) {
                reschedule();
            } else {
                this.host.unscheduleSelf(this);
            }
        }

        public final void reschedule() {
            if (this.host.isVisible()) {
                this.host.unscheduleSelf(this);
                long jUptimeMillis = SystemClock.uptimeMillis();
                int i = ClockDrawableWrapper.$r8$clinit;
                this.host.scheduleSelf(this, (jUptimeMillis - (jUptimeMillis % 200)) + 200);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.animInfo.applyTime(this.time, this.foreground)) {
                this.host.invalidateSelf();
            } else {
                reschedule();
            }
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public final void setAlpha(int i) {
            this.foreground.setAlpha(i);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public final void updateFilter(ColorFilter colorFilter) {
            LayerDrawable layerDrawable = this.foreground;
            GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
            layerDrawable.setColorFilter(GraphicsUtils.getColorMultipliedFilter(this.themedFgColor, colorFilter));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static ClockDrawableWrapper loadClockDrawableUnsafe(Context context, String str, int i) throws PackageManager.NameNotFoundException {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8320);
            if (applicationInfo != null) {
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(bundle.getInt("com.android.launcher3.LEVEL_PER_TICK_ICON_ROUND", 0), i);
                    Drawable drawableMutate = drawableForDensity != null ? drawableForDensity.mutate() : null;
                    AdaptiveIconDrawable adaptiveIconDrawable = drawableMutate instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawableMutate : null;
                    if (adaptiveIconDrawable != null) {
                        Drawable foreground = adaptiveIconDrawable.getForeground();
                        LayerDrawable layerDrawable = foreground instanceof LayerDrawable ? (LayerDrawable) foreground : null;
                        if (layerDrawable != null) {
                            int numberOfLayers = layerDrawable.getNumberOfLayers();
                            int i2 = bundle.getInt("com.android.launcher3.HOUR_LAYER_INDEX", -1);
                            if (i2 < 0 || i2 >= numberOfLayers) {
                                i2 = -1;
                            }
                            int i3 = bundle.getInt("com.android.launcher3.MINUTE_LAYER_INDEX", -1);
                            if (i3 < 0 || i3 >= numberOfLayers) {
                                i3 = -1;
                            }
                            int i4 = bundle.getInt("com.android.launcher3.SECOND_LAYER_INDEX", -1);
                            if (i4 < 0 || i4 >= numberOfLayers) {
                                i4 = -1;
                            }
                            int i5 = bundle.getInt("com.android.launcher3.DEFAULT_HOUR", 0);
                            int i6 = bundle.getInt("com.android.launcher3.DEFAULT_MINUTE", 0);
                            int i7 = bundle.getInt("com.android.launcher3.DEFAULT_SECOND", 0);
                            Drawable.ConstantState constantState = adaptiveIconDrawable.getConstantState();
                            constantState.getClass();
                            ClockAnimationInfo clockAnimationInfo = new ClockAnimationInfo(i2, i3, i4, i5, i6, i7, constantState, 0, null);
                            clockAnimationInfo.applyTime(Calendar.getInstance(), layerDrawable);
                            ClockDrawableWrapper clockDrawableWrapper = new ClockDrawableWrapper(adaptiveIconDrawable.getBackground(), adaptiveIconDrawable.getForeground());
                            clockDrawableWrapper.animationInfo = clockAnimationInfo;
                            VarHandle.storeStoreFence();
                            return clockDrawableWrapper;
                        }
                    }
                }
            }
            return null;
        }
    }

    @Override // android.graphics.drawable.AdaptiveIconDrawable
    public final Drawable getMonochrome() {
        Drawable drawableMutate = this.animationInfo.baseDrawableState.newDrawable().mutate();
        AdaptiveIconDrawable adaptiveIconDrawable = drawableMutate instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawableMutate : null;
        Drawable monochrome = adaptiveIconDrawable != null ? adaptiveIconDrawable.getMonochrome() : null;
        if (monochrome instanceof LayerDrawable) {
            this.animationInfo.applyTime(Calendar.getInstance(), (LayerDrawable) monochrome);
        }
        return monochrome;
    }
}
