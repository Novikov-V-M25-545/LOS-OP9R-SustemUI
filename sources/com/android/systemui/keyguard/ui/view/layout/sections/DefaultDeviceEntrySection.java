package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryBackgroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shared.customization.data.SensorLocation;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultDeviceEntrySection extends KeyguardSection {
    public CoroutineScope applicationScope;
    public AuthController authController;
    public Logger blueprintLogger;
    public Context context;
    public Lazy deviceEntryBackgroundViewModel;
    public Lazy deviceEntryForegroundViewModel;
    public int deviceEntryIconViewId;
    public Lazy deviceEntryIconViewModel;
    public DisposableHandles disposableHandle;
    public Lazy falsingManager;
    public FeatureFlags featureFlags;
    public LogBuffer logBuffer;
    public CoroutineDispatcher mainDispatcher;
    public Lazy msdlPlayer;
    public Lazy vibratorHelper;
    public WindowManager windowManager;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        DeviceEntryIconView deviceEntryIconView = new DeviceEntryIconView(this.context, new TouchHandlingViewLogger(this.logBuffer, "DefaultDeviceEntrySection"));
        deviceEntryIconView.setId(this.deviceEntryIconViewId);
        constraintLayout.addView(deviceEntryIconView);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        Lazy lazy = this.deviceEntryIconViewModel;
        boolean zBooleanValue = ((Boolean) ((DeviceEntryIconViewModel) lazy.get()).isUdfpsSupported.$$delegate_0.getValue()).booleanValue();
        Logger logger = this.blueprintLogger;
        final int i = 0;
        Function1 function1 = new Function1() { // from class: com.android.systemui.keyguard.ui.view.layout.sections.DefaultDeviceEntrySection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LogMessage logMessage = (LogMessage) obj;
                switch (i) {
                    case 0:
                        return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("isUdfpsSupported=", logMessage.getBool1());
                    default:
                        String str1 = logMessage.getStr1();
                        String str2 = logMessage.getStr2();
                        String str3 = logMessage.getStr3();
                        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("udfpsLocation=", str1, ", scaledLocation=", str2, ", unusedAuthController=");
                        sbM.append(str3);
                        return sbM.toString();
                }
            }
        };
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel, function1, null);
        logMessageObtain.setBool1(zBooleanValue);
        logger.getBuffer().commit(logMessageObtain);
        AuthController authController = this.authController;
        float f = authController.mScaleFactor;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.lock_icon_margin_bottom);
        Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
        float systemWindowInsetRight = bounds.right;
        if (((FeatureFlagsClassicDebug) this.featureFlags).isEnabledInternal(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            WindowInsets windowInsets = this.windowManager.getCurrentWindowMetrics().getWindowInsets();
            systemWindowInsetRight -= windowInsets.getSystemWindowInsetRight() + windowInsets.getSystemWindowInsetLeft();
        }
        float f2 = bounds.bottom;
        int i2 = (int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36);
        if (!zBooleanValue) {
            centerIcon$frameworks__base__packages__SystemUI__android_common__SystemUI_core(new Point((int) (systemWindowInsetRight / 2), (int) (f2 - ((dimensionPixelSize + i2) * f))), i2 * f, constraintSet);
            return;
        }
        SensorLocation sensorLocation = (SensorLocation) ((DeviceEntryIconViewModel) lazy.get()).udfpsLocation.$$delegate_0.getValue();
        if (sensorLocation != null) {
            int i3 = sensorLocation.naturalCenterY;
            int i4 = sensorLocation.naturalCenterX;
            float f3 = sensorLocation.scale;
            final int i5 = 1;
            LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), logLevel, new Function1() { // from class: com.android.systemui.keyguard.ui.view.layout.sections.DefaultDeviceEntrySection$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    LogMessage logMessage = (LogMessage) obj;
                    switch (i5) {
                        case 0:
                            return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("isUdfpsSupported=", logMessage.getBool1());
                        default:
                            String str1 = logMessage.getStr1();
                            String str2 = logMessage.getStr2();
                            String str3 = logMessage.getStr3();
                            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("udfpsLocation=", str1, ", scaledLocation=", str2, ", unusedAuthController=");
                            sbM.append(str3);
                            return sbM.toString();
                    }
                }
            }, null);
            logMessageObtain2.setStr1(String.valueOf(sensorLocation));
            logMessageObtain2.setStr2(AppCompatTextHelper$$ExternalSyntheticOutline0.m("(", i4 * f3, ", ", i3 * f3, ")"));
            logMessageObtain2.setStr3(String.valueOf(authController.getUdfpsLocation()));
            logger.getBuffer().commit(logMessageObtain2);
            centerIcon$frameworks__base__packages__SystemUI__android_common__SystemUI_core(new Point((int) (i4 * f3), (int) (i3 * f3)), sensorLocation.naturalRadius * f3, constraintSet);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        DeviceEntryIconView deviceEntryIconView = (DeviceEntryIconView) constraintLayout.findViewById(this.deviceEntryIconViewId);
        if (deviceEntryIconView != null) {
            DisposableHandles disposableHandles = this.disposableHandle;
            if (disposableHandles != null) {
                disposableHandles.dispose();
            }
            this.disposableHandle = DeviceEntryIconViewBinder.m2325bind7D8XEZs(this.applicationScope, this.mainDispatcher, deviceEntryIconView, (DeviceEntryIconViewModel) this.deviceEntryIconViewModel.get(), (DeviceEntryForegroundViewModel) this.deviceEntryForegroundViewModel.get(), (DeviceEntryBackgroundViewModel) this.deviceEntryBackgroundViewModel.get(), (FalsingManager) this.falsingManager.get(), (VibratorHelper) this.vibratorHelper.get(), (MSDLPlayer) this.msdlPlayer.get(), null);
        }
    }

    public final void centerIcon$frameworks__base__packages__SystemUI__android_common__SystemUI_core(Point point, float f, ConstraintSet constraintSet) {
        Rect rect = new Rect();
        int i = point.x;
        int i2 = (int) f;
        int i3 = point.y;
        rect.set(i - i2, i3 - i2, i + i2, i3 + i2);
        int i4 = this.deviceEntryIconViewId;
        constraintSet.constrainWidth(i4, rect.right - rect.left);
        constraintSet.constrainHeight(i4, rect.bottom - rect.top);
        constraintSet.connect(i4, 3, 0, 3, rect.top);
        constraintSet.connect(i4, 6, 0, 6, rect.left);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, this.deviceEntryIconViewId);
        DisposableHandles disposableHandles = this.disposableHandle;
        if (disposableHandles != null) {
            disposableHandles.dispose();
        }
    }
}
