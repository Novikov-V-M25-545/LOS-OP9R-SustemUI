package com.android.systemui.battery;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.PathParser;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.settingslib.Utils;
import com.android.settingslib.graph.ThemedBatteryDrawable;
import com.android.settingslib.graph.ThemedBatteryDrawable$$ExternalSyntheticLambda0;
import com.android.systemui.DejankUtils;
import com.android.systemui.DualToneHandler;
import com.android.systemui.battery.unified.BatteryAttributionDrawable;
import com.android.systemui.battery.unified.BatteryColors;
import com.android.systemui.battery.unified.BatteryDrawableState;
import com.android.systemui.battery.unified.BatteryFillDrawable;
import com.android.systemui.battery.unified.BatteryLayersDrawable;
import com.android.systemui.battery.unified.BatteryPercentTextOnlyDrawable;
import com.android.systemui.battery.unified.BatterySpaceSharingPercentTextDrawable;
import com.android.systemui.battery.unified.ColorProfile;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.res.R$styleable;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.BatteryControllerImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class BatteryMeterView extends LinearLayout implements DarkIconDispatcher.DarkReceiver {
    public static final /* synthetic */ int $r8$clinit = 0;
    public BatteryMeterViewController$$ExternalSyntheticLambda0 mBatteryEstimateFetcher;
    public final ImageView mBatteryIconView;
    public TextView mBatteryPercentView;
    public boolean mBatteryStateUnknown;
    public final AccessorizedBatteryDrawable mDrawable;
    public final DualToneHandler mDualToneHandler;
    public String mEstimateText;
    public boolean mIsBatteryDefender;
    public boolean mIsIncompatibleCharging;
    public int mLevel;
    public final int mPercentageStyleId;
    public boolean mPluggedIn;
    public boolean mPowerSaveEnabled;
    public final boolean mShowPercentAvailable;
    public int mShowPercentMode;
    public final BatteryLayersDrawable mUnifiedBattery;
    public BatteryColors mUnifiedBatteryColors;
    public BatteryDrawableState mUnifiedBatteryState;
    public Drawable mUnknownStateDrawable;

    public BatteryMeterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final Drawable getBatteryAttribution(boolean z) {
        int i = this.mPowerSaveEnabled ? R.drawable.battery_unified_attr_powersave : this.mIsBatteryDefender ? R.drawable.battery_unified_attr_defend : z ? R.drawable.battery_unified_attr_charging : 0;
        if (i > 0) {
            return ((LinearLayout) this).mContext.getDrawable(i);
        }
        return null;
    }

    public TextView getBatteryPercentView() {
        return this.mBatteryPercentView;
    }

    public CharSequence getBatteryPercentViewText() {
        return this.mBatteryPercentView.getText();
    }

    public final ColorProfile getCurrentColorProfile() {
        return this.mPluggedIn ? ColorProfile.Active : this.mPowerSaveEnabled ? ColorProfile.Warning : this.mIsBatteryDefender ? ColorProfile.None : this.mLevel <= 20 ? ColorProfile.Error : ColorProfile.None;
    }

    public BatteryDrawableState getUnifiedBatteryState() {
        return this.mUnifiedBatteryState;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public boolean isCharging() {
        return this.mPluggedIn && !this.mIsIncompatibleCharging;
    }

    public final void onBatteryUnknownStateChanged(boolean z) {
        if (this.mBatteryStateUnknown == z) {
            return;
        }
        this.mBatteryStateUnknown = z;
        updateContentDescription();
        if (this.mBatteryStateUnknown) {
            ImageView imageView = this.mBatteryIconView;
            if (this.mUnknownStateDrawable == null) {
                Drawable drawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.ic_battery_unknown);
                this.mUnknownStateDrawable = drawable;
                drawable.setTint(0);
            }
            imageView.setImageDrawable(this.mUnknownStateDrawable);
        } else {
            this.mBatteryIconView.setImageDrawable(this.mDrawable);
        }
        updateShowPercent();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TextView textView = this.mBatteryPercentView;
        if (textView != null) {
            removeView(textView);
            this.mBatteryPercentView = null;
        }
        updateShowPercent();
        AccessorizedBatteryDrawable accessorizedBatteryDrawable = this.mDrawable;
        accessorizedBatteryDrawable.density = accessorizedBatteryDrawable.context.getResources().getDisplayMetrics().density;
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        if (this.mUnifiedBattery == null) {
            return;
        }
        if (!DarkIconDispatcher.isInAreas(arrayList, this)) {
            BatteryColors.DarkThemeColors darkThemeColors = BatteryColors.DARK_THEME_COLORS;
            this.mUnifiedBatteryColors = darkThemeColors;
            BatteryLayersDrawable batteryLayersDrawable = this.mUnifiedBattery;
            batteryLayersDrawable.colors = darkThemeColors;
            batteryLayersDrawable.updateColorProfile(batteryLayersDrawable.batteryState.hasForegroundContent(), batteryLayersDrawable.batteryState.color, darkThemeColors);
            return;
        }
        if (f < 0.5d) {
            this.mUnifiedBatteryColors = BatteryColors.DARK_THEME_COLORS;
        } else {
            this.mUnifiedBatteryColors = BatteryColors.LIGHT_THEME_COLORS;
        }
        BatteryLayersDrawable batteryLayersDrawable2 = this.mUnifiedBattery;
        BatteryColors batteryColors = this.mUnifiedBatteryColors;
        batteryLayersDrawable2.colors = batteryColors;
        batteryLayersDrawable2.updateColorProfile(batteryLayersDrawable2.batteryState.hasForegroundContent(), batteryLayersDrawable2.batteryState.color, batteryColors);
    }

    public final void setBatteryDrawableState(BatteryDrawableState batteryDrawableState) {
        this.mUnifiedBatteryState = batteryDrawableState;
        BatteryLayersDrawable batteryLayersDrawable = this.mUnifiedBattery;
        if (Intrinsics.areEqual(batteryLayersDrawable.batteryState, batteryDrawableState)) {
            return;
        }
        BatteryDrawableState batteryDrawableState2 = batteryLayersDrawable.batteryState;
        int i = batteryDrawableState.level;
        ColorProfile colorProfile = batteryDrawableState.color;
        if (i != batteryDrawableState2.level) {
            BatteryFillDrawable batteryFillDrawable = batteryLayersDrawable.fill;
            batteryFillDrawable.batteryLevel = i;
            batteryFillDrawable.invalidateSelf();
            BatteryPercentTextOnlyDrawable batteryPercentTextOnlyDrawable = batteryLayersDrawable.textOnly;
            batteryPercentTextOnlyDrawable.getClass();
            batteryPercentTextOnlyDrawable.percentText = String.valueOf(i);
            batteryPercentTextOnlyDrawable.invalidateSelf();
            BatterySpaceSharingPercentTextDrawable batterySpaceSharingPercentTextDrawable = batteryLayersDrawable.spaceSharingText;
            batterySpaceSharingPercentTextDrawable.getClass();
            String strValueOf = String.valueOf(i);
            batterySpaceSharingPercentTextDrawable.percentText = strValueOf;
            int length = strValueOf.length();
            if (batterySpaceSharingPercentTextDrawable.numberOfCharacters != length) {
                batterySpaceSharingPercentTextDrawable.numberOfCharacters = length;
                batterySpaceSharingPercentTextDrawable.updateFontSize();
            }
            batterySpaceSharingPercentTextDrawable.invalidateSelf();
        }
        boolean z = (colorProfile == batteryDrawableState2.color && Intrinsics.areEqual(batteryDrawableState.attribution, batteryLayersDrawable.attribution.getDrawable()) && batteryDrawableState.hasForegroundContent() == batteryDrawableState2.hasForegroundContent()) ? false : true;
        Drawable drawable = batteryDrawableState.attribution;
        if (drawable != null && !drawable.equals(batteryLayersDrawable.attribution.getDrawable())) {
            batteryLayersDrawable.attribution.setDrawable(batteryDrawableState.attribution);
        }
        if (batteryDrawableState.hasForegroundContent() != batteryDrawableState2.hasForegroundContent()) {
            boolean zHasForegroundContent = batteryDrawableState.hasForegroundContent();
            BatteryFillDrawable batteryFillDrawable2 = batteryLayersDrawable.fill;
            float f = zHasForegroundContent ? 0.0f : 1.5f;
            if (batteryFillDrawable2.fillInsetAmount != f) {
                batteryFillDrawable2.fillInsetAmount = f;
                float f2 = 3.5f + f;
                batteryFillDrawable2.leftInsetNotScaled = f2;
                batteryFillDrawable2.rightInsetNotScaled = f + 1.5f;
                RectF rectF = batteryFillDrawable2.fillRectNotScaled;
                BatteryLayersDrawable.Metrics.getClass();
                rectF.set(f2, 0.0f, 24.0f - batteryFillDrawable2.rightInsetNotScaled, 14.0f);
                batteryFillDrawable2.updateScale();
                batteryFillDrawable2.invalidateSelf();
            }
        }
        if (z) {
            batteryLayersDrawable.updateColorProfile(batteryDrawableState.hasForegroundContent(), colorProfile, batteryLayersDrawable.colors);
        }
        batteryLayersDrawable.batteryState = batteryDrawableState;
        batteryLayersDrawable.invalidateSelf();
    }

    public final void updateContentDescription() {
        String string;
        Context context = getContext();
        if (this.mBatteryStateUnknown) {
            string = context.getString(R.string.accessibility_battery_unknown);
        } else if (this.mShowPercentMode != 3 || TextUtils.isEmpty(this.mEstimateText)) {
            string = this.mIsBatteryDefender ? context.getString(R.string.accessibility_battery_level_charging_paused, Integer.valueOf(this.mLevel)) : isCharging() ? context.getString(R.string.accessibility_battery_level_charging, Integer.valueOf(this.mLevel)) : context.getString(R.string.accessibility_battery_level, Integer.valueOf(this.mLevel));
        } else {
            string = context.getString(this.mIsBatteryDefender ? R.string.accessibility_battery_level_charging_paused_with_estimate : R.string.accessibility_battery_level_with_estimate, Integer.valueOf(this.mLevel), this.mEstimateText);
        }
        setContentDescription(string);
    }

    public final void updatePercentText() {
        if (this.mShowPercentMode != 3 || this.mBatteryEstimateFetcher == null || isCharging()) {
            TextView textView = this.mBatteryPercentView;
            if (textView != null) {
                this.mEstimateText = null;
                textView.setText((CharSequence) null);
            }
            updateContentDescription();
            return;
        }
        BatteryMeterViewController$$ExternalSyntheticLambda0 batteryMeterViewController$$ExternalSyntheticLambda0 = this.mBatteryEstimateFetcher;
        BatteryMeterView$$ExternalSyntheticLambda1 batteryMeterView$$ExternalSyntheticLambda1 = new BatteryMeterView$$ExternalSyntheticLambda1();
        batteryMeterView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        BatteryControllerImpl batteryControllerImpl = (BatteryControllerImpl) batteryMeterViewController$$ExternalSyntheticLambda0.f$0;
        synchronized (batteryControllerImpl.mFetchCallbacks) {
            batteryControllerImpl.mFetchCallbacks.add(batteryMeterView$$ExternalSyntheticLambda1);
        }
        if (batteryControllerImpl.mFetchingEstimate) {
            return;
        }
        batteryControllerImpl.mFetchingEstimate = true;
        Handler handler = batteryControllerImpl.mBgHandler;
        BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(0);
        batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(batteryControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void updateShowPercent() {
        if (!this.mShowPercentAvailable || this.mUnifiedBattery == null) {
            return;
        }
        int i = this.mShowPercentMode;
        boolean z = i == 1 || i == 3;
        if (!this.mBatteryStateUnknown && !z && i != 2) {
            BatteryMeterView$$ExternalSyntheticLambda0 batteryMeterView$$ExternalSyntheticLambda0 = new BatteryMeterView$$ExternalSyntheticLambda0();
            batteryMeterView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            z = ((Integer) DejankUtils.whitelistIpcs(batteryMeterView$$ExternalSyntheticLambda0)).intValue() != 0;
        }
        BatteryDrawableState batteryDrawableState = this.mUnifiedBatteryState;
        setBatteryDrawableState(new BatteryDrawableState(batteryDrawableState.level, z, batteryDrawableState.color, batteryDrawableState.attribution));
        if (this.mShowPercentMode != 3) {
            removeView(this.mBatteryPercentView);
            this.mBatteryPercentView = null;
        }
    }

    public BatteryMeterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mShowPercentMode = 0;
        this.mEstimateText = null;
        this.mUnifiedBatteryColors = BatteryColors.LIGHT_THEME_COLORS;
        this.mUnifiedBatteryState = BatteryDrawableState.DefaultInitialState;
        setOrientation(0);
        setGravity(8388627);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BatteryMeterView, i, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, context.getColor(R.color.meter_background_color));
        this.mPercentageStyleId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        ThemedBatteryDrawable themedBatteryDrawable = new ThemedBatteryDrawable();
        themedBatteryDrawable.context = context;
        themedBatteryDrawable.perimeterPath = new Path();
        themedBatteryDrawable.scaledPerimeter = new Path();
        themedBatteryDrawable.errorPerimeterPath = new Path();
        themedBatteryDrawable.scaledErrorPerimeter = new Path();
        themedBatteryDrawable.fillMask = new Path();
        themedBatteryDrawable.scaledFill = new Path();
        themedBatteryDrawable.fillRect = new RectF();
        themedBatteryDrawable.levelRect = new RectF();
        themedBatteryDrawable.levelPath = new Path();
        themedBatteryDrawable.scaleMatrix = new Matrix();
        new Rect();
        themedBatteryDrawable.unifiedPath = new Path();
        themedBatteryDrawable.boltPath = new Path();
        themedBatteryDrawable.scaledBolt = new Path();
        themedBatteryDrawable.plusPath = new Path();
        themedBatteryDrawable.scaledPlus = new Path();
        themedBatteryDrawable.fillColor = -65281;
        themedBatteryDrawable.levelColor = -65281;
        ThemedBatteryDrawable$$ExternalSyntheticLambda0 themedBatteryDrawable$$ExternalSyntheticLambda0 = new ThemedBatteryDrawable$$ExternalSyntheticLambda0();
        themedBatteryDrawable$$ExternalSyntheticLambda0.f$0 = themedBatteryDrawable;
        VarHandle.storeStoreFence();
        themedBatteryDrawable.invalidateRunnable = themedBatteryDrawable$$ExternalSyntheticLambda0;
        context.getResources().getInteger(android.R.integer.config_defaultKeyboardVibrationIntensity);
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setAlpha(255);
        paint.setDither(true);
        paint.setStrokeWidth(5.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        BlendMode blendMode = BlendMode.SRC;
        paint.setBlendMode(blendMode);
        paint.setStrokeMiter(5.0f);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        themedBatteryDrawable.fillColorStrokePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setDither(true);
        paint2.setStrokeWidth(5.0f);
        paint2.setStyle(style);
        paint2.setBlendMode(BlendMode.CLEAR);
        paint2.setStrokeMiter(5.0f);
        paint2.setStrokeJoin(join);
        themedBatteryDrawable.fillColorStrokeProtection = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(color);
        paint3.setAlpha(255);
        paint3.setDither(true);
        paint3.setStrokeWidth(0.0f);
        Paint.Style style2 = Paint.Style.FILL_AND_STROKE;
        paint3.setStyle(style2);
        themedBatteryDrawable.fillPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Utils.getColorStateListDefaultColor(R.color.batterymeter_saver_color, context));
        paint4.setAlpha(255);
        paint4.setDither(true);
        paint4.setStrokeWidth(0.0f);
        paint4.setStyle(style2);
        paint4.setBlendMode(blendMode);
        themedBatteryDrawable.errorPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(color);
        paint5.setAlpha(85);
        paint5.setDither(true);
        paint5.setStrokeWidth(0.0f);
        paint5.setStyle(style2);
        themedBatteryDrawable.dualToneBackgroundFill = paint5;
        float f = context.getResources().getDisplayMetrics().density;
        themedBatteryDrawable.intrinsicHeight = (int) (20.0f * f);
        themedBatteryDrawable.intrinsicWidth = (int) (f * 12.0f);
        Resources resources = context.getResources();
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.batterymeter_color_levels);
        TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(R.array.batterymeter_color_values);
        int length = typedArrayObtainTypedArray.length();
        themedBatteryDrawable.colorLevels = new int[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            themedBatteryDrawable.colorLevels[i3] = typedArrayObtainTypedArray.getInt(i2, 0);
            if (typedArrayObtainTypedArray2.getType(i2) == 2) {
                themedBatteryDrawable.colorLevels[i3 + 1] = Utils.getColorAttrDefaultColor(typedArrayObtainTypedArray2.getThemeAttributeId(i2, 0), 0, themedBatteryDrawable.context);
            } else {
                themedBatteryDrawable.colorLevels[i3 + 1] = typedArrayObtainTypedArray2.getColor(i2, 0);
            }
        }
        typedArrayObtainTypedArray.recycle();
        typedArrayObtainTypedArray2.recycle();
        themedBatteryDrawable.perimeterPath.set(PathParser.createPathFromPathData(themedBatteryDrawable.context.getResources().getString(android.R.string.config_carrierAppInstallDialogComponent)));
        themedBatteryDrawable.perimeterPath.computeBounds(new RectF(), true);
        themedBatteryDrawable.errorPerimeterPath.set(PathParser.createPathFromPathData(themedBatteryDrawable.context.getResources().getString(android.R.string.config_cameraLiftTriggerSensorStringType)));
        themedBatteryDrawable.errorPerimeterPath.computeBounds(new RectF(), true);
        themedBatteryDrawable.fillMask.set(PathParser.createPathFromPathData(themedBatteryDrawable.context.getResources().getString(android.R.string.config_cameraShutterSound)));
        themedBatteryDrawable.fillMask.computeBounds(themedBatteryDrawable.fillRect, true);
        themedBatteryDrawable.boltPath.set(PathParser.createPathFromPathData(themedBatteryDrawable.context.getResources().getString(android.R.string.config_cameraLaunchGestureSensorStringType)));
        themedBatteryDrawable.plusPath.set(PathParser.createPathFromPathData(themedBatteryDrawable.context.getResources().getString(android.R.string.config_chooseAccountActivity)));
        themedBatteryDrawable.dualTone = themedBatteryDrawable.context.getResources().getBoolean(android.R.bool.config_batteryStatsResetOnUnplugAfterSignificantCharge);
        VarHandle.storeStoreFence();
        AccessorizedBatteryDrawable accessorizedBatteryDrawable = new AccessorizedBatteryDrawable(themedBatteryDrawable);
        accessorizedBatteryDrawable.context = context;
        Path path = new Path();
        accessorizedBatteryDrawable.shieldPath = path;
        accessorizedBatteryDrawable.scaledShield = new Path();
        accessorizedBatteryDrawable.scaleMatrix = new Matrix();
        accessorizedBatteryDrawable.density = context.getResources().getDisplayMetrics().density;
        context.getResources().getBoolean(android.R.bool.config_batteryStatsResetOnUnplugAfterSignificantCharge);
        Paint paint6 = new Paint(1);
        paint6.setColor(0);
        paint6.setStrokeWidth(6.0f);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint6.setStyle(Paint.Style.FILL_AND_STROKE);
        accessorizedBatteryDrawable.shieldTransparentOutlinePaint = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(-65281);
        Paint.Style style3 = Paint.Style.FILL;
        paint7.setStyle(style3);
        paint7.setDither(true);
        accessorizedBatteryDrawable.shieldPaint = paint7;
        path.set(PathParser.createPathFromPathData(context.getResources().getString(R.string.config_batterymeterShieldPath)));
        AccessorizedBatteryDrawable$$ExternalSyntheticLambda0 accessorizedBatteryDrawable$$ExternalSyntheticLambda0 = new AccessorizedBatteryDrawable$$ExternalSyntheticLambda0();
        accessorizedBatteryDrawable$$ExternalSyntheticLambda0.f$0 = accessorizedBatteryDrawable;
        VarHandle.storeStoreFence();
        accessorizedBatteryDrawable.invalidateRunnable = accessorizedBatteryDrawable$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.mDrawable = accessorizedBatteryDrawable;
        typedArrayObtainStyledAttributes.recycle();
        this.mShowPercentAvailable = context.getResources().getBoolean(android.R.bool.config_batterySdCardAccessibility);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(200L);
        layoutTransition.setAnimator(2, ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f));
        layoutTransition.setInterpolator(2, Interpolators.ALPHA_IN);
        Animator animatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
        layoutTransition.setInterpolator(3, Interpolators.ALPHA_OUT);
        layoutTransition.setAnimator(3, animatorOfFloat);
        layoutTransition.setAnimator(0, null);
        layoutTransition.setAnimator(1, null);
        layoutTransition.setAnimator(4, null);
        setLayoutTransition(layoutTransition);
        ImageView imageView = new ImageView(context);
        this.mBatteryIconView = imageView;
        Typeface typeface = BatteryLayersDrawable.PercentFont;
        BatteryDrawableState batteryDrawableState = this.mUnifiedBatteryState;
        Path pathCreatePathFromPathData = PathParser.createPathFromPathData(context.getString(R.string.battery_unified_frame_path_string));
        Drawable drawable = context.getDrawable(R.drawable.battery_unified_frame_bg);
        if (drawable == null) {
            throw new IllegalStateException("Missing battery_unified_frame_bg.xml");
        }
        Drawable drawable2 = context.getDrawable(R.drawable.battery_unified_frame);
        if (drawable2 == null) {
            throw new IllegalStateException("Missing battery_unified_frame.xml");
        }
        pathCreatePathFromPathData.getClass();
        BatteryFillDrawable batteryFillDrawable = new BatteryFillDrawable();
        batteryFillDrawable.framePath = pathCreatePathFromPathData;
        batteryFillDrawable.hScale = 1.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f);
        batteryFillDrawable.scaleMatrix = matrix;
        batteryFillDrawable.scaledPath = new Path();
        batteryFillDrawable.scaledFillRect = new RectF();
        batteryFillDrawable.fillRectNotScaled = new RectF();
        batteryFillDrawable.fillInsetAmount = -1.0f;
        Paint paint8 = new Paint(1);
        paint8.setStyle(Paint.Style.STROKE);
        paint8.setBlendMode(BlendMode.CLEAR);
        batteryFillDrawable.clearPaint = paint8;
        Paint paint9 = new Paint(1);
        paint9.setStyle(style3);
        paint9.setColor(batteryFillDrawable.fillColor);
        batteryFillDrawable.fillPaint = paint9;
        VarHandle.storeStoreFence();
        Typeface typeface2 = BatteryLayersDrawable.PercentFont;
        BatteryPercentTextOnlyDrawable batteryPercentTextOnlyDrawable = new BatteryPercentTextOnlyDrawable();
        batteryPercentTextOnlyDrawable.hScale = 1.0f;
        batteryPercentTextOnlyDrawable.vScale = 1.0f;
        batteryPercentTextOnlyDrawable.percentText = String.valueOf(100);
        Paint paint10 = new Paint();
        paint10.setTextSize(10.0f);
        paint10.setTypeface(typeface2);
        batteryPercentTextOnlyDrawable.textPaint = paint10;
        VarHandle.storeStoreFence();
        BatterySpaceSharingPercentTextDrawable batterySpaceSharingPercentTextDrawable = new BatterySpaceSharingPercentTextDrawable();
        batterySpaceSharingPercentTextDrawable.hScale = 1.0f;
        batterySpaceSharingPercentTextDrawable.vScale = 1.0f;
        String strValueOf = String.valueOf(88);
        batterySpaceSharingPercentTextDrawable.percentText = strValueOf;
        batterySpaceSharingPercentTextDrawable.numberOfCharacters = strValueOf.length();
        Paint paint11 = new Paint();
        paint11.setTextSize(10.0f);
        paint11.setTypeface(typeface2);
        batterySpaceSharingPercentTextDrawable.textPaint = paint11;
        VarHandle.storeStoreFence();
        BatteryAttributionDrawable batteryAttributionDrawable = new BatteryAttributionDrawable(null);
        batteryAttributionDrawable.gravity = 17;
        BatteryLayersDrawable batteryLayersDrawable = new BatteryLayersDrawable(new Drawable[]{drawable, drawable2, batteryFillDrawable, batteryPercentTextOnlyDrawable, batterySpaceSharingPercentTextDrawable, batteryAttributionDrawable});
        batteryLayersDrawable.frameBg = drawable;
        batteryLayersDrawable.frame = drawable2;
        batteryLayersDrawable.fill = batteryFillDrawable;
        batteryLayersDrawable.textOnly = batteryPercentTextOnlyDrawable;
        batteryLayersDrawable.spaceSharingText = batterySpaceSharingPercentTextDrawable;
        batteryLayersDrawable.attribution = batteryAttributionDrawable;
        Matrix matrix2 = new Matrix();
        matrix2.setScale(1.0f, 1.0f);
        batteryLayersDrawable.scaleMatrix = matrix2;
        batteryLayersDrawable.attrFullCanvas = new RectF();
        batteryLayersDrawable.attrRightCanvas = new RectF();
        batteryLayersDrawable.scaledAttrFullCanvas = new RectF();
        batteryLayersDrawable.scaledAttrRightCanvas = new RectF();
        batteryLayersDrawable.batteryState = batteryDrawableState;
        batteryLayersDrawable.colors = BatteryColors.LightThemeColors.INSTANCE;
        batteryLayersDrawable.setAutoMirrored(true);
        batteryLayersDrawable.setAttrRects(batteryLayersDrawable.getLayoutDirection() == 1);
        VarHandle.storeStoreFence();
        this.mUnifiedBattery = batteryLayersDrawable;
        imageView.setImageDrawable(batteryLayersDrawable);
        addView(imageView, new ViewGroup.MarginLayoutParams(getResources().getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_width), getResources().getDimensionPixelSize(R.dimen.status_bar_battery_unified_icon_height)));
        updateShowPercent();
        DualToneHandler dualToneHandler = new DualToneHandler();
        dualToneHandler.setColorsFromContext(context);
        this.mDualToneHandler = dualToneHandler;
        onDarkChanged(new ArrayList(), 0.0f, -1);
        setClipChildren(false);
        setClipToPadding(false);
    }
}
