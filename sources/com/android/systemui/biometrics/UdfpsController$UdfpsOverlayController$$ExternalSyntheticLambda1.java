package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.biometrics.UdfpsHelper.AnonymousClass2;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ UdfpsController.UdfpsOverlayController f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ IUdfpsOverlayControllerCallback f$3;

    @Override // java.lang.Runnable
    public final void run() {
        UdfpsHelper udfpsHelper;
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.f$0;
        long j = this.f$1;
        int i = this.f$2;
        IUdfpsOverlayControllerCallback iUdfpsOverlayControllerCallback = this.f$3;
        UdfpsController udfpsController = UdfpsController.this;
        Context context = udfpsController.mContext;
        LayoutInflater layoutInflater = udfpsController.mInflater;
        WindowManager windowManager = udfpsController.mWindowManager;
        AccessibilityManager accessibilityManager = udfpsController.mAccessibilityManager;
        KeyguardUpdateMonitor keyguardUpdateMonitor = udfpsController.mKeyguardUpdateMonitor;
        KeyguardStateController keyguardStateController = udfpsController.mKeyguardStateController;
        UdfpsDisplayMode udfpsDisplayMode = udfpsController.mUdfpsDisplayMode;
        UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6();
        udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6.f$0 = udfpsOverlayController;
        udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6.f$1 = j;
        VarHandle.storeStoreFence();
        KeyguardTransitionInteractor keyguardTransitionInteractor = udfpsController.mKeyguardTransitionInteractor;
        Lazy lazy = udfpsController.mDeviceEntryUdfpsTouchOverlayViewModel;
        Lazy lazy2 = udfpsController.mDefaultUdfpsTouchOverlayViewModel;
        Lazy lazy3 = udfpsController.mPromptUdfpsTouchOverlayViewModel;
        ShadeInteractor shadeInteractor = udfpsController.mShadeInteractor;
        UdfpsOverlayInteractor udfpsOverlayInteractor = udfpsController.mUdfpsOverlayInteractor;
        PowerInteractor powerInteractor = udfpsController.mPowerInteractor;
        BrightnessMirrorShowingInteractor brightnessMirrorShowingInteractor = udfpsController.mBrightnessMirrorShowingInteractor;
        CoroutineScope coroutineScope = udfpsController.mScope;
        UdfpsControllerOverlay udfpsControllerOverlay = new UdfpsControllerOverlay();
        udfpsControllerOverlay.inflater = layoutInflater;
        udfpsControllerOverlay.windowManager = windowManager;
        udfpsControllerOverlay.accessibilityManager = accessibilityManager;
        udfpsControllerOverlay.keyguardUpdateMonitor = keyguardUpdateMonitor;
        udfpsControllerOverlay.keyguardStateController = keyguardStateController;
        udfpsControllerOverlay.udfpsDisplayModeProvider = udfpsDisplayMode;
        udfpsControllerOverlay.requestId = j;
        udfpsControllerOverlay.requestReason = i;
        udfpsControllerOverlay.controllerCallback = iUdfpsOverlayControllerCallback;
        udfpsControllerOverlay.onTouch = udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6;
        udfpsControllerOverlay.deviceEntryUdfpsTouchOverlayViewModel = lazy;
        udfpsControllerOverlay.defaultUdfpsTouchOverlayViewModel = lazy2;
        udfpsControllerOverlay.promptUdfpsTouchOverlayViewModel = lazy3;
        udfpsControllerOverlay.udfpsOverlayInteractor = udfpsOverlayInteractor;
        udfpsControllerOverlay.powerInteractor = powerInteractor;
        udfpsControllerOverlay.scope = coroutineScope;
        StateFlow stateFlow = keyguardTransitionInteractor.currentKeyguardState;
        UdfpsControllerOverlay$special$$inlined$map$1 udfpsControllerOverlay$special$$inlined$map$1 = new UdfpsControllerOverlay$special$$inlined$map$1(1);
        udfpsControllerOverlay$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        UdfpsControllerOverlay$special$$inlined$map$1 udfpsControllerOverlay$special$$inlined$map$12 = new UdfpsControllerOverlay$special$$inlined$map$1(0);
        udfpsControllerOverlay$special$$inlined$map$12.$this_unsafeTransform$inlined = udfpsControllerOverlay$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        udfpsControllerOverlay.currentStateUpdatedToOffAodOrDozing = udfpsControllerOverlay$special$$inlined$map$12;
        udfpsControllerOverlay.overlayParams = new UdfpsOverlayParams();
        udfpsControllerOverlay.sensorBounds = new Rect();
        if (context.getResources().getBoolean(R.bool.config_udfpsFrameworkDimming)) {
            View view = new View(context);
            view.setBackgroundColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
            view.setVisibility(8);
            UdfpsHelper udfpsHelper2 = new UdfpsHelper();
            udfpsHelper2.windowManager = windowManager;
            udfpsHelper2.shadeInteractor = shadeInteractor;
            udfpsHelper2.brightnessMirrorShowingInteractor = brightnessMirrorShowingInteractor;
            udfpsHelper2.view = view;
            Object systemService = context.getSystemService((Class<Object>) DisplayManager.class);
            systemService.getClass();
            udfpsHelper2.displayManager = (DisplayManager) systemService;
            udfpsHelper2.isKeyguard = i == 4;
            udfpsHelper2.minBrightness = context.getResources().getFloat(android.R.dimen.config_wearMaterial3_buttonCornerRadius);
            udfpsHelper2.maxBrightness = context.getResources().getFloat(android.R.dimen.config_wearMaterial3_bottomDialogCornerRadius);
            String[] stringArray = context.getResources().getStringArray(R.array.config_udfpsDimmingBrightnessAlphaArray);
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(stringArray.length);
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (String str : stringArray) {
                str.getClass();
                List listSplit$default = StringsKt.split$default(str, new String[]{","}, 6);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt.trim((String) it.next()).toString())));
                }
                Pair pair = new Pair(Integer.valueOf(((Number) arrayList.get(0)).intValue()), Integer.valueOf(((Number) arrayList.get(1)).intValue()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            udfpsHelper2.brightnessAlphaMap = linkedHashMap;
            udfpsHelper2.maxPanelBrightness = ((Number) CollectionsKt.maxOrThrow(linkedHashMap.keySet())).intValue();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2024, 0, -2);
            layoutParams.setTitle("Dim Layer for UDFPS");
            layoutParams.setFitInsetsTypes(0);
            layoutParams.gravity = 51;
            layoutParams.layoutInDisplayCutoutMode = 3;
            layoutParams.flags = 16777528;
            layoutParams.privateFlags = 537919488;
            layoutParams.accessibilityTitle = " ";
            layoutParams.inputFeatures = 4;
            udfpsHelper2.dimLayoutParams = layoutParams;
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(800L);
            UdfpsHelper$alphaAnimator$1$1 udfpsHelper$alphaAnimator$1$1 = new UdfpsHelper$alphaAnimator$1$1();
            udfpsHelper$alphaAnimator$1$1.this$0 = udfpsHelper2;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(udfpsHelper$alphaAnimator$1$1);
            udfpsHelper2.alphaAnimator = valueAnimator;
            UdfpsHelper$displayListener$1 udfpsHelper$displayListener$1 = new UdfpsHelper$displayListener$1();
            udfpsHelper$displayListener$1.this$0 = udfpsHelper2;
            VarHandle.storeStoreFence();
            udfpsHelper2.displayListener = udfpsHelper$displayListener$1;
            RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsHelper2.view, null, udfpsHelper2.new AnonymousClass2(null), 3);
            if (!udfpsHelper2.isKeyguard) {
                udfpsHelper2.view.setVisibility(0);
            }
            VarHandle.storeStoreFence();
            udfpsHelper = udfpsHelper2;
        } else {
            udfpsHelper = null;
        }
        udfpsControllerOverlay.udfpsHelper = udfpsHelper;
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(2024, 0, -3);
        layoutParams2.setTitle("UdfpsControllerOverlay");
        layoutParams2.setFitInsetsTypes(0);
        layoutParams2.gravity = 51;
        layoutParams2.layoutInDisplayCutoutMode = 3;
        layoutParams2.flags = 16777512;
        layoutParams2.privateFlags = 538968064;
        layoutParams2.accessibilityTitle = " ";
        layoutParams2.inputFeatures = 4;
        udfpsControllerOverlay.coreLayoutParams = layoutParams2;
        VarHandle.storeStoreFence();
        udfpsController.showUdfpsOverlay(udfpsControllerOverlay);
    }
}
