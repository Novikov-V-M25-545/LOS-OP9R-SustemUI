package com.android.systemui.shared.clocks;

import android.icu.text.SimpleDateFormat;
import android.icu.util.TimeZone;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.android.app.animation.Interpolators;
import com.android.systemui.customization.clocks.ClockContext;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.customization.clocks.ClockLogger$$ExternalSyntheticLambda0;
import com.android.systemui.customization.clocks.DefaultClockFaceLayout;
import com.android.systemui.customization.clocks.DigitalTimeFormatter;
import com.android.systemui.customization.clocks.DigitalTimespec;
import com.android.systemui.customization.clocks.FontTextStyle;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.customization.clocks.TimeKeeperImpl;
import com.android.systemui.customization.clocks.view.DigitalAlignment;
import com.android.systemui.customization.clocks.view.HorizontalAlignment;
import com.android.systemui.customization.clocks.view.VerticalAlignment;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockFaceController implements ClockFaceController {
    public static final LayerConfig SMALL_LAYER_CONFIG;
    public final FlexClockFaceController$animations$1 animations;
    public final ClockContext clockCtx;
    public final ClockFaceConfig config;
    public final FlexClockFaceEvents events;
    public final boolean isLargeClock;
    public final int keyguardLargeClockTopMargin;
    public final FlexClockViewController layerController;
    public final DefaultClockFaceLayout layout;
    public final ClockLogger logger;
    public ThemeConfig theme;
    public final DigitalTimeFormatter timeFormatter;

    static {
        FontTextStyle fontTextStyle = new FontTextStyle(null, 13);
        Interpolator interpolator = Interpolators.EMPHASIZED;
        Interpolator interpolator2 = FlexClockViewGroup.STEP_INTERPOLATOR;
        FontTextStyle fontTextStyle2 = new FontTextStyle(interpolator, 3);
        HorizontalAlignment horizontalAlignment = HorizontalAlignment.START;
        VerticalAlignment verticalAlignment = VerticalAlignment.BASELINE;
        SMALL_LAYER_CONFIG = new LayerConfig(fontTextStyle, fontTextStyle2, new DigitalAlignment(horizontalAlignment), DigitalTimespec.TIME_FULL_FORMAT, null);
    }

    public FlexClockFaceController(ClockContext clockContext, boolean z) {
        FlexClockViewController flexClockTextViewController;
        this.clockCtx = clockContext;
        this.isLargeClock = z;
        MessageBuffer messageBuffer = clockContext.messageBuffer;
        String simpleName = Reflection.getOrCreateKotlinClass(FlexClockFaceController.class).getSimpleName();
        simpleName.getClass();
        this.logger = new ClockLogger(null, messageBuffer, simpleName);
        this.config = new ClockFaceConfig(null, false, true, false, 11, null);
        this.theme = new ThemeConfig(true, clockContext.settings.getSeedColor());
        this.keyguardLargeClockTopMargin = clockContext.resources.getDimensionPixelSize(R$dimen.keyguard_large_clock_top_margin);
        TimeKeeperImpl timeKeeperImpl = clockContext.timeKeeper;
        DigitalTimeFormatter digitalTimeFormatter = new DigitalTimeFormatter("h:mm", timeKeeperImpl, true);
        this.timeFormatter = digitalTimeFormatter;
        if (z) {
            FlexClockViewGroupController flexClockViewGroupController = new FlexClockViewGroupController();
            flexClockViewGroupController.clockCtx = clockContext;
            String simpleName2 = Reflection.getOrCreateKotlinClass(FlexClockViewGroupController.class).getSimpleName();
            simpleName2.getClass();
            new ClockLogger(null, messageBuffer, simpleName2);
            flexClockViewGroupController.layerControllers = new ArrayList();
            flexClockViewGroupController.dozeState = new DefaultClockController$AnimationState(1.0f);
            FlexClockViewGroup flexClockViewGroup = new FlexClockViewGroup(clockContext.context);
            String simpleName3 = Reflection.getOrCreateKotlinClass(FlexClockViewGroup.class).getSimpleName();
            simpleName3.getClass();
            flexClockViewGroup.logger = new ClockLogger(flexClockViewGroup, messageBuffer, simpleName3);
            flexClockViewGroup.isAnimationEnabled = true;
            flexClockViewGroup.maxChildSize = VPointF.m2399constructorimpl(-1.0f);
            VPointF.Companion companion = VPointF.Companion;
            flexClockViewGroup.lockscreenTranslate = companion.m2442getZEROksJYWW8();
            flexClockViewGroup.aodTranslate = companion.m2442getZEROksJYWW8();
            flexClockViewGroup.setWillNotDraw(false);
            flexClockViewGroup.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            FlexClockViewGroup.updateLocale(Locale.getDefault());
            VPointF.m2399constructorimpl(-1.0f);
            flexClockViewGroup.digitOffsets = new LinkedHashMap();
            flexClockViewGroup.layoutBounds = VRectF.Companion.m2508getZEROqtTiCRM();
            VarHandle.storeStoreFence();
            flexClockViewGroupController.view = flexClockViewGroup;
            flexClockViewGroupController.onViewBoundsChanged$receiver = flexClockViewGroup;
            flexClockViewGroupController.onViewMaxSizeChanged$receiver = flexClockViewGroup;
            FontTextStyle fontTextStyle = new FontTextStyle(null, 14);
            HorizontalAlignment horizontalAlignment = HorizontalAlignment.CENTER;
            VerticalAlignment verticalAlignment = VerticalAlignment.BASELINE;
            LayerConfig layerConfig = new LayerConfig(fontTextStyle, new FontTextStyle(Interpolators.EMPHASIZED, 3), new DigitalAlignment(horizontalAlignment), DigitalTimespec.DIGIT_PAIR, null);
            DigitalTimeFormatter digitalTimeFormatter2 = new DigitalTimeFormatter("hh", timeKeeperImpl, false);
            DigitalTimespec digitalTimespec = DigitalTimespec.FIRST_DIGIT;
            FlexClockViewGroupController._init_$createController(flexClockViewGroupController, LayerConfig.copy$default(layerConfig, digitalTimespec, digitalTimeFormatter2, 7));
            DigitalTimespec digitalTimespec2 = DigitalTimespec.SECOND_DIGIT;
            FlexClockViewGroupController._init_$createController(flexClockViewGroupController, LayerConfig.copy$default(layerConfig, digitalTimespec2, digitalTimeFormatter2, 7));
            DigitalTimeFormatter digitalTimeFormatter3 = new DigitalTimeFormatter("mm", timeKeeperImpl, false);
            FlexClockViewGroupController._init_$createController(flexClockViewGroupController, LayerConfig.copy$default(layerConfig, digitalTimespec, digitalTimeFormatter3, 7));
            FlexClockViewGroupController._init_$createController(flexClockViewGroupController, LayerConfig.copy$default(layerConfig, digitalTimespec2, digitalTimeFormatter3, 7));
            FlexClockViewGroupController$events$1 flexClockViewGroupController$events$1 = new FlexClockViewGroupController$events$1();
            flexClockViewGroupController$events$1.this$0 = flexClockViewGroupController;
            VarHandle.storeStoreFence();
            flexClockViewGroupController.events = flexClockViewGroupController$events$1;
            FlexClockViewGroupController$animations$1 flexClockViewGroupController$animations$1 = new FlexClockViewGroupController$animations$1();
            flexClockViewGroupController$animations$1.this$0 = flexClockViewGroupController;
            VarHandle.storeStoreFence();
            flexClockViewGroupController.animations = flexClockViewGroupController$animations$1;
            FlexClockViewGroupController$faceEvents$1 flexClockViewGroupController$faceEvents$1 = new FlexClockViewGroupController$faceEvents$1();
            flexClockViewGroupController$faceEvents$1.this$0 = flexClockViewGroupController;
            VarHandle.storeStoreFence();
            flexClockViewGroupController.faceEvents = flexClockViewGroupController$faceEvents$1;
            new ClockFaceConfig(null, false, true, false, 9, null);
            VarHandle.storeStoreFence();
            flexClockTextViewController = flexClockViewGroupController;
        } else {
            flexClockTextViewController = new FlexClockTextViewController(clockContext, LayerConfig.copy$default(SMALL_LAYER_CONFIG, null, digitalTimeFormatter, 15), z);
        }
        this.layerController = flexClockTextViewController;
        View view = flexClockTextViewController.getView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        view.setLayoutParams(layoutParams);
        View view2 = flexClockTextViewController.getView();
        DefaultClockFaceLayout defaultClockFaceLayout = new DefaultClockFaceLayout(view2);
        FlexClockViewGroup flexClockViewGroup2 = view2 instanceof FlexClockViewGroup ? (FlexClockViewGroup) view2 : null;
        if (flexClockViewGroup2 != null) {
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            FlexClockFaceController$$ExternalSyntheticLambda0 flexClockFaceController$$ExternalSyntheticLambda0 = new FlexClockFaceController$$ExternalSyntheticLambda0();
            flexClockFaceController$$ExternalSyntheticLambda0.f$0 = flexClockViewGroup2;
            flexClockFaceController$$ExternalSyntheticLambda0.f$1 = ref$FloatRef;
            VarHandle.storeStoreFence();
            defaultClockFaceLayout.largeClockModifier = flexClockFaceController$$ExternalSyntheticLambda0;
        }
        view2.setId(z ? ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_LARGE() : ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_SMALL());
        this.layout = defaultClockFaceLayout;
        FlexClockFaceEvents flexClockFaceEvents = new FlexClockFaceEvents();
        flexClockFaceEvents.this$0 = this;
        VarHandle.storeStoreFence();
        this.events = flexClockFaceEvents;
        FlexClockFaceController$animations$1 flexClockFaceController$animations$1 = new FlexClockFaceController$animations$1();
        flexClockFaceController$animations$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.animations = flexClockFaceController$animations$1;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final ClockAnimations getAnimations() {
        return this.animations;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final ClockFaceConfig getConfig() {
        return this.config;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final ClockFaceEvents getEvents() {
        return this.events;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final ClockFaceLayout getLayout() {
        return this.layout;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final ThemeConfig getTheme() {
        return this.theme;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final View getView() {
        return this.layerController.getView();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public final void setTheme(ThemeConfig themeConfig) {
        this.theme = themeConfig;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FlexClockFaceEvents implements ClockEvents, ClockFaceEvents {
        public boolean isReactiveTouchInteractionEnabled;
        public /* synthetic */ FlexClockFaceController this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final boolean isReactiveTouchInteractionEnabled() {
            return this.isReactiveTouchInteractionEnabled;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onAlarmDataChanged(AlarmData alarmData) {
            this.this$0.layerController.getEvents().onAlarmDataChanged(alarmData);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
        public final void onFontSettingChanged(float f) {
            FlexClockViewController flexClockViewController = this.this$0.layerController;
            flexClockViewController.getFaceEvents().onFontSettingChanged(f);
            flexClockViewController.getView().requestLayout();
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onLocaleChanged(Locale locale) {
            FlexClockFaceController flexClockFaceController = this.this$0;
            ClockLogger clockLogger = flexClockFaceController.logger;
            clockLogger.getClass();
            ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(9);
            LogMessage logMessageObtain = clockLogger.getBuffer().obtain(clockLogger.getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(String.valueOf(locale));
            clockLogger.getBuffer().commit(logMessageObtain);
            DigitalTimeFormatter digitalTimeFormatter = flexClockFaceController.timeFormatter;
            if (!Intrinsics.areEqual(digitalTimeFormatter.locale, locale)) {
                digitalTimeFormatter.locale = locale;
                digitalTimeFormatter.onLocaleChanged();
            }
            flexClockFaceController.layerController.getEvents().onLocaleChanged(locale);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onTargetRegionChanged(android.graphics.Rect r7) {
            /*
                r6 = this;
                com.android.systemui.shared.clocks.FlexClockFaceController r6 = r6.this$0
                com.android.systemui.shared.clocks.FlexClockViewController r0 = r6.layerController
                com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents r1 = r0.getFaceEvents()
                r1.onTargetRegionChanged(r7)
                android.view.View r1 = r0.getView()
                android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
                int r1 = r1.width
                float r1 = (float) r1
                r2 = 0
                float r1 = java.lang.Math.max(r2, r1)
                android.view.View r3 = r0.getView()
                android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
                int r3 = r3.height
                float r3 = (float) r3
                float r3 = java.lang.Math.max(r2, r3)
                int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r4 <= 0) goto L63
                int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r2 <= 0) goto L63
                if (r7 != 0) goto L35
                goto L63
            L35:
                float r2 = r1 / r3
                int r4 = r7.width()
                float r4 = (float) r4
                int r5 = r7.height()
                float r5 = (float) r5
                float r4 = r4 / r5
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 <= 0) goto L4d
                int r2 = r7.width()
                float r2 = (float) r2
                float r2 = r2 / r1
                goto L53
            L4d:
                int r2 = r7.height()
                float r2 = (float) r2
                float r2 = r2 / r3
            L53:
                android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
                float r1 = r1 * r2
                int r1 = kotlin.math.MathKt.roundToInt(r1)
                float r3 = r3 * r2
                int r2 = kotlin.math.MathKt.roundToInt(r3)
                r4.<init>(r1, r2)
                goto L69
            L63:
                android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
                r1 = -1
                r4.<init>(r1, r1)
            L69:
                r1 = 17
                r4.gravity = r1
                android.view.View r1 = r0.getView()
                r1.setLayoutParams(r4)
                if (r7 == 0) goto Lc7
                android.view.View r1 = r0.getView()
                boolean r6 = r6.isLargeClock
                android.view.ViewParent r1 = r1.getParent()
                boolean r2 = r1 instanceof android.view.View
                if (r2 == 0) goto Lab
                android.view.View r1 = (android.view.View) r1
                boolean r2 = r1.isLaidOut()
                if (r2 == 0) goto Lab
                if (r6 == 0) goto Lab
                com.android.systemui.plugins.keyguard.VPoint$Companion r6 = com.android.systemui.plugins.keyguard.VPoint.Companion
                long r6 = r6.m2384getCenterHu75qyY(r7)
                int r2 = r1.getWidth()
                int r1 = r1.getHeight()
                long r1 = com.android.systemui.plugins.keyguard.VPointF.m2404constructorimpl(r2, r1)
                r3 = 1073741824(0x40000000, float:2.0)
                long r1 = com.android.systemui.plugins.keyguard.VPointF.m2407divP4Swj8A(r1, r3)
                long r6 = com.android.systemui.plugins.keyguard.VPoint.m2367minusity_Jpo(r6, r1)
                goto Lb1
            Lab:
                com.android.systemui.plugins.keyguard.VPointF$Companion r6 = com.android.systemui.plugins.keyguard.VPointF.Companion
                long r6 = r6.m2442getZEROksJYWW8()
            Lb1:
                android.view.View r1 = r0.getView()
                float r2 = com.android.systemui.plugins.keyguard.VPointF.m2414getXimpl(r6)
                r1.setTranslationX(r2)
                android.view.View r0 = r0.getView()
                float r6 = com.android.systemui.plugins.keyguard.VPointF.m2415getYimpl(r6)
                r0.setTranslationY(r6)
            Lc7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.clocks.FlexClockFaceController.FlexClockFaceEvents.onTargetRegionChanged(android.graphics.Rect):void");
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
        public final void onThemeChanged(ThemeConfig themeConfig) {
            FlexClockFaceController flexClockFaceController = this.this$0;
            flexClockFaceController.theme = themeConfig;
            flexClockFaceController.layerController.getFaceEvents().onThemeChanged(themeConfig);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onTimeFormatChanged(TimeFormatKind timeFormatKind) {
            FlexClockFaceController flexClockFaceController = this.this$0;
            ClockLogger clockLogger = flexClockFaceController.logger;
            clockLogger.getClass();
            ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(7);
            LogMessage logMessageObtain = clockLogger.getBuffer().obtain(clockLogger.getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(String.valueOf(timeFormatKind));
            clockLogger.getBuffer().commit(logMessageObtain);
            DigitalTimeFormatter digitalTimeFormatter = flexClockFaceController.timeFormatter;
            if (digitalTimeFormatter.formatKind != timeFormatKind) {
                digitalTimeFormatter.formatKind = timeFormatKind;
                digitalTimeFormatter.applyPattern();
            }
            flexClockFaceController.layerController.getEvents().onTimeFormatChanged(timeFormatKind);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
        public final void onTimeTick() {
            FlexClockFaceController flexClockFaceController = this.this$0;
            FlexClockViewController flexClockViewController = flexClockFaceController.layerController;
            TimeKeeperImpl timeKeeperImpl = flexClockFaceController.clockCtx.timeKeeper;
            timeKeeperImpl.getClass();
            timeKeeperImpl.cal.setTimeInMillis(System.currentTimeMillis());
            Iterator it = timeKeeperImpl.callbacks.iterator();
            while (it.hasNext()) {
                ((DigitalTimeFormatter) it.next()).getClass();
            }
            View view = flexClockViewController.getView();
            DigitalTimeFormatter digitalTimeFormatter = flexClockFaceController.timeFormatter;
            SimpleDateFormat simpleDateFormat = digitalTimeFormatter.contentDescriptionFormat;
            view.setContentDescription(simpleDateFormat != null ? simpleDateFormat.format(digitalTimeFormatter.timeKeeper.cal.getTime()) : null);
            flexClockViewController.getFaceEvents().onTimeTick();
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onTimeZoneChanged(TimeZone timeZone) {
            FlexClockFaceController flexClockFaceController = this.this$0;
            ClockLogger clockLogger = flexClockFaceController.logger;
            clockLogger.getClass();
            ClockLogger$$ExternalSyntheticLambda0 clockLogger$$ExternalSyntheticLambda0 = new ClockLogger$$ExternalSyntheticLambda0(11);
            LogMessage logMessageObtain = clockLogger.getBuffer().obtain(clockLogger.getTag(), LogLevel.DEBUG, clockLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(String.valueOf(timeZone));
            clockLogger.getBuffer().commit(logMessageObtain);
            flexClockFaceController.clockCtx.timeKeeper.setTimeZone(timeZone);
            flexClockFaceController.layerController.getEvents().onTimeZoneChanged(timeZone);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onWeatherDataChanged(WeatherData weatherData) {
            this.this$0.layerController.getEvents().onWeatherDataChanged(weatherData);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void onZenDataChanged(ZenData zenData) {
            this.this$0.layerController.getEvents().onZenDataChanged(zenData);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents
        public final void setReactiveTouchInteractionEnabled(boolean z) {
            this.isReactiveTouchInteractionEnabled = z;
            this.this$0.layerController.getEvents().setReactiveTouchInteractionEnabled(z);
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
        public final void onSecondaryDisplayChanged(boolean z) {
        }
    }
}
