package com.android.systemui.charging;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.Utils;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.flags.UnreleasedFlag;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.surfaceeffects.ripple.RippleShader;
import com.android.systemui.surfaceeffects.ripple.RippleView;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WiredChargingRippleController {
    public final BatteryController batteryController;
    public final ConfigurationController configurationController;
    public final Context context;
    public int debounceLevel;
    public Long lastTriggerTime;
    public float normalizedPortPosX;
    public float normalizedPortPosY;
    public boolean pluggedIn;
    public final RippleView rippleView;
    public final SystemClock systemClock;
    public final UiEventLogger uiEventLogger;
    public final WindowManager.LayoutParams windowLayoutParams;
    public final WindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChargingRippleCommand implements Command {
        public /* synthetic */ WiredChargingRippleController this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            this.this$0.startRipple();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WiredChargingRippleEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ WiredChargingRippleEvent[] $VALUES;
        public static final WiredChargingRippleEvent CHARGING_RIPPLE_PLAYED;
        private int _id;

        static {
            WiredChargingRippleEvent wiredChargingRippleEvent = new WiredChargingRippleEvent("CHARGING_RIPPLE_PLAYED", 0);
            wiredChargingRippleEvent._id = 829;
            VarHandle.storeStoreFence();
            CHARGING_RIPPLE_PLAYED = wiredChargingRippleEvent;
            WiredChargingRippleEvent[] wiredChargingRippleEventArr = {wiredChargingRippleEvent};
            $VALUES = wiredChargingRippleEventArr;
            EnumEntriesKt.enumEntries(wiredChargingRippleEventArr);
        }

        public static WiredChargingRippleEvent valueOf(String str) {
            return (WiredChargingRippleEvent) Enum.valueOf(WiredChargingRippleEvent.class, str);
        }

        public static WiredChargingRippleEvent[] values() {
            return (WiredChargingRippleEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this._id;
        }
    }

    public WiredChargingRippleController(CommandRegistry commandRegistry, BatteryController batteryController, ConfigurationController configurationController, FeatureFlags featureFlags, Context context, WindowManager windowManager, SystemClock systemClock, UiEventLogger uiEventLogger) {
        this.batteryController = batteryController;
        this.configurationController = configurationController;
        this.context = context;
        this.windowManager = windowManager;
        this.systemClock = systemClock;
        this.uiEventLogger = uiEventLogger;
        UnreleasedFlag unreleasedFlag = Flags.NULL_FLAG;
        if (((FeatureFlagsClassicDebug) featureFlags).isEnabled(Flags.CHARGING_RIPPLE)) {
            SystemProperties.getBoolean("persist.debug.suppress-charging-ripple", false);
        }
        this.normalizedPortPosX = context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_x);
        this.normalizedPortPosY = context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_y);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.format = -3;
        layoutParams.type = 2009;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.setTitle("Wired Charging Animation");
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        this.windowLayoutParams = layoutParams;
        RippleView rippleView = new RippleView(context, null);
        rippleView.setupShader(RippleShader.RippleShape.CIRCLE);
        this.rippleView = rippleView;
        this.pluggedIn = ((BatteryControllerImpl) batteryController).mPluggedIn;
        WiredChargingRippleController$$ExternalSyntheticLambda0 wiredChargingRippleController$$ExternalSyntheticLambda0 = new WiredChargingRippleController$$ExternalSyntheticLambda0();
        wiredChargingRippleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("charging-ripple", wiredChargingRippleController$$ExternalSyntheticLambda0);
        updateRippleColor();
    }

    public final void startRipple() {
        RippleView rippleView = this.rippleView;
        if (rippleView.animator.isRunning() || rippleView.getParent() != null) {
            return;
        }
        this.windowLayoutParams.packageName = this.context.getOpPackageName();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        rippleView.addOnAttachStateChangeListener(anonymousClass1);
        this.windowManager.addView(rippleView, this.windowLayoutParams);
        this.uiEventLogger.log(WiredChargingRippleEvent.CHARGING_RIPPLE_PLAYED);
    }

    public final void updateRippleColor() {
        int defaultColor = Utils.getColorAttr(android.R.attr.colorAccent, this.context).getDefaultColor();
        int i = RippleView.$r8$clinit;
        this.rippleView.setColor(defaultColor, 115);
    }

    /* JADX INFO: renamed from: com.android.systemui.charging.WiredChargingRippleController$startRipple$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ WiredChargingRippleController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            WiredChargingRippleController wiredChargingRippleController = this.this$0;
            Rect bounds = wiredChargingRippleController.windowManager.getCurrentWindowMetrics().getBounds();
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            float fMax = Integer.max(iWidth, iHeight) * 2.0f;
            RippleView rippleView = wiredChargingRippleController.rippleView;
            RippleShader rippleShader = rippleView.rippleShader;
            if (rippleShader == null) {
                rippleShader = null;
            }
            RippleShader.RippleSize rippleSize = rippleShader.rippleSize;
            rippleSize.setSizeAtProgresses(rippleSize.initialSize, new RippleShader.SizeAtProgress(1.0f, fMax, fMax));
            Display display = wiredChargingRippleController.context.getDisplay();
            Integer numValueOf = display != null ? Integer.valueOf(display.getRotation()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                rippleView.setCenter(iWidth * wiredChargingRippleController.normalizedPortPosX, iHeight * wiredChargingRippleController.normalizedPortPosY);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                rippleView.setCenter(iWidth * wiredChargingRippleController.normalizedPortPosY, (1 - wiredChargingRippleController.normalizedPortPosX) * iHeight);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                float f = 1;
                rippleView.setCenter((f - wiredChargingRippleController.normalizedPortPosX) * iWidth, (f - wiredChargingRippleController.normalizedPortPosY) * iHeight);
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                rippleView.setCenter((1 - wiredChargingRippleController.normalizedPortPosY) * iWidth, iHeight * wiredChargingRippleController.normalizedPortPosX);
            }
            WiredChargingRippleController wiredChargingRippleController2 = this.this$0;
            RippleView rippleView2 = wiredChargingRippleController2.rippleView;
            WiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1 wiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1 = new WiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1();
            wiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1.this$0 = wiredChargingRippleController2;
            VarHandle.storeStoreFence();
            rippleView2.startRipple(wiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1);
            this.this$0.rippleView.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ void getRippleView$annotations() {
    }
}
