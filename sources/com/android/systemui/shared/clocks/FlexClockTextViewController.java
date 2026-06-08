package com.android.systemui.shared.clocks;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.icu.text.SimpleDateFormat;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.TextAnimator;
import com.android.systemui.customization.clocks.ClockContext;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.customization.clocks.DigitalTimeFormatter;
import com.android.systemui.customization.clocks.DigitalTimespec;
import com.android.systemui.customization.clocks.DigitalTimespecHandler;
import com.android.systemui.customization.clocks.FontTextStyle;
import com.android.systemui.customization.clocks.TypefaceCache;
import com.android.systemui.customization.clocks.TypefaceCache$getVariantCache$1;
import com.android.systemui.customization.clocks.utils.PaintUtils;
import com.android.systemui.customization.clocks.view.DigitalAlignment;
import com.android.systemui.customization.clocks.view.DigitalClockTextView;
import com.android.systemui.customization.clocks.view.DigitalClockTextView$animatorListener$1;
import com.android.systemui.customization.clocks.view.HorizontalAlignment;
import com.android.systemui.customization.clocks.view.VerticalAlignment;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockTextViewController implements FlexClockViewController {
    public static final String TAG;
    public final FlexClockTextViewController$animations$1 animations;
    public final ClockContext clockCtx;
    public DefaultClockController$AnimationState dozeState;
    public final FlexClockTextViewController$events$1 events;
    public final FlexClockTextViewController$faceEvents$1 faceEvents;
    public final ClockLogger logger;
    public final FlexClockTextView onViewBoundsChanged$receiver;
    public final FlexClockTextView onViewMaxSizeChanged$receiver;
    public final DigitalTimespecHandler timespec;
    public final FlexClockTextView view;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(FlexClockTextViewController.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlexClockTextViewController(ClockContext clockContext, LayerConfig layerConfig, boolean z) {
        Typeface typeface;
        MessageBuffer messageBuffer = clockContext.messageBuffer;
        this.clockCtx = clockContext;
        FlexClockTextView flexClockTextView = new FlexClockTextView(clockContext.context, null);
        flexClockTextView.clockCtx = clockContext;
        flexClockTextView.isLargeClock = z;
        TextPaint textPaint = new TextPaint();
        flexClockTextView.lockScreenPaint = textPaint;
        ClockSettings clockSettings = clockContext.settings;
        flexClockTextView.fontVariations = FlexClockTextView.buildFontVariations(!Intrinsics.areEqual(clockSettings.getClockId(), "DIGITAL_CLOCK_FLEX") ? FlexClockTextView.Companion.access$fromAxes(FlexClockTextView.LS_WEIGHT_AXIS, FlexClockTextView.WIDTH_AXIS, FlexClockTextView.ROUND_AXIS, FlexClockTextView.SLANT_AXIS) : FlexClockTextView.Companion.access$fromAxes(FlexClockTextView.FLEX_LS_WEIGHT_AXIS, FlexClockTextView.FLEX_LS_WIDTH_AXIS, FlexClockTextView.FLEX_ROUND_AXIS, FlexClockTextView.SLANT_AXIS), flexClockTextView.getFixedAodAxes().copyWith(FlexClockTextView.Companion.access$fromAxes(!Intrinsics.areEqual(clockSettings.getClockId(), "DIGITAL_CLOCK_FLEX") ? FlexClockTextView.ROUND_AXIS : FlexClockTextView.FLEX_ROUND_AXIS, FlexClockTextView.SLANT_AXIS)));
        flexClockTextView.aodFontSizePx = -1.0f;
        flexClockTextView.maxSingleDigitSize = VPointF.m2399constructorimpl(-1.0f);
        flexClockTextView.lastUnconstrainedTextSize = Float.MAX_VALUE;
        flexClockTextView.initThread = Thread.currentThread();
        flexClockTextView.maxSize = VPointF.m2399constructorimpl(-1.0f);
        VRectF.Companion companion = VRectF.Companion;
        flexClockTextView.textBounds = companion.m2508getZEROqtTiCRM();
        flexClockTextView.prevTextBounds = companion.m2508getZEROqtTiCRM();
        flexClockTextView.targetTextBounds = companion.m2508getZEROqtTiCRM();
        flexClockTextView.logger = new ClockLogger(flexClockTextView, messageBuffer, DigitalClockTextView.TAG);
        Interpolator interpolator = Interpolators.LINEAR;
        flexClockTextView.aodDozingInterpolator = interpolator;
        TypefaceCache typefaceCache = clockContext.typefaceCache;
        typefaceCache.checkQueue();
        TypefaceCache.CacheKey cacheKey = new TypefaceCache.CacheKey(null);
        TypefaceCache.WeakTypefaceRef weakTypefaceRef = (TypefaceCache.WeakTypefaceRef) typefaceCache.cache.get(cacheKey);
        if (weakTypefaceRef == null || (typeface = (Typeface) weakTypefaceRef.get()) == null) {
            typefaceCache.logMiss(cacheKey);
            typeface = (Typeface) typefaceCache.typefaceFactory.invoke("");
            Map map = typefaceCache.cache;
            TypefaceCache.WeakTypefaceRef weakTypefaceRef2 = new TypefaceCache.WeakTypefaceRef(typeface, typefaceCache.queue);
            weakTypefaceRef2.key = cacheKey;
            VarHandle.storeStoreFence();
            map.put(cacheKey, weakTypefaceRef2);
        }
        TypefaceCache$getVariantCache$1 typefaceCache$getVariantCache$1 = new TypefaceCache$getVariantCache$1();
        typefaceCache$getVariantCache$1.this$0 = typefaceCache;
        typefaceCache$getVariantCache$1.$baseTypeface = typeface;
        typefaceCache$getVariantCache$1.fontCache = typefaceCache.fontCache;
        VarHandle.storeStoreFence();
        flexClockTextView.typefaceCache = typefaceCache$getVariantCache$1;
        flexClockTextView.verticalAlignment = VerticalAlignment.BASELINE;
        flexClockTextView.horizontalAlignment = HorizontalAlignment.CENTER;
        flexClockTextView.isAnimationEnabled = true;
        flexClockTextView.lockscreenColor = -1;
        flexClockTextView.aodColor = -1;
        DigitalClockTextView$animatorListener$1 digitalClockTextView$animatorListener$1 = new DigitalClockTextView$animatorListener$1();
        digitalClockTextView$animatorListener$1.this$0 = flexClockTextView;
        VarHandle.storeStoreFence();
        flexClockTextView.animatorListener = digitalClockTextView$animatorListener$1;
        flexClockTextView.layoutBounds = companion.m2508getZEROqtTiCRM();
        this.view = flexClockTextView;
        this.logger = new ClockLogger(null, messageBuffer, TAG);
        DigitalTimespec digitalTimespec = layerConfig.timespec;
        DigitalTimeFormatter digitalTimeFormatter = layerConfig.timeFormatter;
        digitalTimeFormatter.getClass();
        DigitalTimespecHandler digitalTimespecHandler = new DigitalTimespecHandler();
        digitalTimespecHandler.timespec = digitalTimespec;
        digitalTimespecHandler.formatter = digitalTimeFormatter;
        VarHandle.storeStoreFence();
        this.timespec = digitalTimespecHandler;
        this.onViewBoundsChanged$receiver = flexClockTextView;
        this.onViewMaxSizeChanged$receiver = flexClockTextView;
        new ClockFaceConfig(null, false, false, false, 15, null);
        flexClockTextView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        DigitalAlignment digitalAlignment = layerConfig.alignment;
        flexClockTextView.verticalAlignment = VerticalAlignment.CENTER;
        flexClockTextView.horizontalAlignment = digitalAlignment.horizontalAlignment;
        FontTextStyle fontTextStyle = layerConfig.style;
        FontTextStyle fontTextStyle2 = layerConfig.aodStyle;
        flexClockTextView.textStyle = fontTextStyle;
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        textPaint.setTypeface(typefaceCache$getVariantCache$1.getTypefaceForVariant(flexClockTextView.fontVariations.lockscreen));
        textPaint.setFontFeatureSettings(z ? "" : "pnum");
        flexClockTextView.setTypeface(textPaint.getTypeface());
        Float f = fontTextStyle.lineHeight;
        if (f != null) {
            flexClockTextView.setLineHeight(MathKt.roundToInt(f.floatValue()));
        }
        flexClockTextView.aodStyle = fontTextStyle2;
        Interpolator interpolator2 = fontTextStyle2.transitionInterpolator;
        flexClockTextView.aodDozingInterpolator = interpolator2 != null ? interpolator2 : interpolator;
        textPaint.setStrokeWidth(0.0f);
        flexClockTextView.measure(0, 0);
        flexClockTextView.setInterpolatorPaint();
        flexClockTextView.recomputeMaxTextSize();
        flexClockTextView.invalidate();
        flexClockTextView.setId(digitalTimespec.getViewId(StringsKt.contains(digitalTimeFormatter.pattern, "h", false)));
        FlexClockTextViewController$events$1 flexClockTextViewController$events$1 = new FlexClockTextViewController$events$1();
        flexClockTextViewController$events$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.events = flexClockTextViewController$events$1;
        FlexClockTextViewController$animations$1 flexClockTextViewController$animations$1 = new FlexClockTextViewController$animations$1();
        flexClockTextViewController$animations$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.animations = flexClockTextViewController$animations$1;
        FlexClockTextViewController$faceEvents$1 flexClockTextViewController$faceEvents$1 = new FlexClockTextViewController$faceEvents$1();
        flexClockTextViewController$faceEvents$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceEvents = flexClockTextViewController$faceEvents$1;
    }

    public static final void access$applyLayout(FlexClockTextViewController flexClockTextViewController) throws Exception {
        FlexClockTextView flexClockTextView = flexClockTextViewController.view;
        if (flexClockTextView.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) flexClockTextView.getLayoutParams();
            layoutParams.addRule(4);
            int id = flexClockTextView.getId();
            ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
            if (id == clockViewIds.getHOUR_DIGIT_PAIR()) {
                layoutParams.addRule(15);
                layoutParams.addRule(20);
            } else {
                if (id != clockViewIds.getMINUTE_DIGIT_PAIR()) {
                    throw new Exception(SubMenuBuilder$$ExternalSyntheticOutline0.m(flexClockTextView.getId(), "cannot apply two pairs layout to view "));
                }
                layoutParams.addRule(15);
                layoutParams.addRule(17, clockViewIds.getHOUR_DIGIT_PAIR());
            }
            flexClockTextView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final ClockAnimations getAnimations() {
        return this.animations;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final ClockEvents getEvents() {
        return this.events;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final ClockFaceEvents getFaceEvents() {
        return this.faceEvents;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final View getView() {
        return this.view;
    }

    public final void refreshTime() {
        DigitalTimespecHandler digitalTimespecHandler = this.timespec;
        DigitalTimeFormatter digitalTimeFormatter = digitalTimespecHandler.formatter;
        SimpleDateFormat simpleDateFormat = digitalTimeFormatter.textFormat;
        if (simpleDateFormat == null) {
            simpleDateFormat = null;
        }
        String strSubstring = simpleDateFormat.format(digitalTimeFormatter.timeKeeper.cal.getTime());
        int iOrdinal = digitalTimespecHandler.timespec.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                strSubstring = strSubstring.substring(0, strSubstring.length() / 2);
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                strSubstring = strSubstring.substring(strSubstring.length() / 2, strSubstring.length());
            }
        }
        FlexClockTextView flexClockTextView = this.view;
        if (Intrinsics.areEqual(flexClockTextView.getText(), strSubstring)) {
            return;
        }
        flexClockTextView.setText(strSubstring);
        ClockLogger logger = flexClockTextView.getLogger();
        logger.getClass();
        Logger.d$default(logger, "refreshTime()", null, 2, null);
        Rect rect = PaintUtils.tempRect;
        flexClockTextView.textBounds = PaintUtils.m965getTextBoundsiONtfk4(flexClockTextView.lockScreenPaint, flexClockTextView.getText());
        flexClockTextView.updateAnimationTextBounds();
        if (flexClockTextView.getLayout() == null) {
            flexClockTextView.requestLayout();
        } else {
            TextAnimator textAnimator = flexClockTextView.textAnimator;
            if (textAnimator == null) {
                textAnimator = null;
            }
            textAnimator.updateLayout(flexClockTextView.getLayout(), -1.0f);
        }
        FlexClockTextViewController$$ExternalSyntheticLambda0 flexClockTextViewController$$ExternalSyntheticLambda0 = new FlexClockTextViewController$$ExternalSyntheticLambda0();
        LogLevel logLevel = LogLevel.DEBUG;
        ClockLogger clockLogger = this.logger;
        LogMessage logMessageObtain = clockLogger.getBuffer().obtain(clockLogger.getTag(), logLevel, flexClockTextViewController$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(strSubstring);
        clockLogger.getBuffer().commit(logMessageObtain);
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final void setOnViewBoundsChanged(Function1 function1) {
        this.onViewBoundsChanged$receiver.onViewBoundsChanged = function1;
    }

    @Override // com.android.systemui.shared.clocks.FlexClockViewController
    public final void setOnViewMaxSizeChanged(Function1 function1) {
        this.onViewMaxSizeChanged$receiver.onViewMaxSizeChanged = function1;
    }
}
