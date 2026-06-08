package com.android.systemui.keyguard;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryHapticsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardBlueprintViewBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardJankBinder;
import com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder;
import com.android.systemui.keyguard.ui.binder.LightRevealScrimViewBinder;
import com.android.systemui.keyguard.ui.view.KeyguardIndicationArea;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardJankViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LightRevealScrimViewModel;
import com.android.systemui.keyguard.ui.viewmodel.OccludingAppDeviceEntryMessageViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.wallpapers.ui.viewmodel.WallpaperViewModel;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardViewConfigurator implements CoreStartable {
    public final LogBuffer blueprintLog;
    public final ChipbarCoordinator chipbarCoordinator;
    public final KeyguardClockInteractor clockInteractor;
    public final ConfigurationState configuration;
    public final Context context;
    public final DeviceEntryHapticsInteractor deviceEntryHapticsInteractor;
    public final Optional deviceEntryUnlockTrackerViewBinder;
    public final FalsingManager falsingManager;
    public final InteractionJankMonitor interactionJankMonitor;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 jankHandle;
    public final KeyguardBlueprintViewModel keyguardBlueprintViewModel;
    public final KeyguardClockViewModel keyguardClockViewModel;
    public final KeyguardIndicationController keyguardIndicationController;
    public final KeyguardJankViewModel keyguardJankViewModel;
    public final KeyguardRootView keyguardRootView;
    public final KeyguardRootViewModel keyguardRootViewModel;
    public final KeyguardViewMediator keyguardViewMediator;
    public final LightRevealScrim lightRevealScrim;
    public final LightRevealScrimViewModel lightRevealScrimViewModel;
    public final CoroutineDispatcher mainDispatcher;
    public final MSDLPlayer msdlPlayer;
    public final OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel;
    public DisposableHandles rootViewHandle;
    public final ShadeInteractor shadeInteractor;
    public final KeyguardSmartspaceViewModel smartspaceViewModel;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final VibratorHelper vibratorHelper;
    public final WallpaperViewModel wallpaperViewModel;

    public KeyguardViewConfigurator(KeyguardRootView keyguardRootView, KeyguardRootViewModel keyguardRootViewModel, KeyguardJankViewModel keyguardJankViewModel, OccludingAppDeviceEntryMessageViewModel occludingAppDeviceEntryMessageViewModel, ChipbarCoordinator chipbarCoordinator, KeyguardBlueprintViewModel keyguardBlueprintViewModel, ConfigurationState configurationState, Context context, KeyguardIndicationController keyguardIndicationController, ShadeInteractor shadeInteractor, InteractionJankMonitor interactionJankMonitor, DeviceEntryHapticsInteractor deviceEntryHapticsInteractor, VibratorHelper vibratorHelper, FalsingManager falsingManager, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceViewModel keyguardSmartspaceViewModel, KeyguardClockInteractor keyguardClockInteractor, KeyguardViewMediator keyguardViewMediator, Optional optional, StatusBarKeyguardViewManager statusBarKeyguardViewManager, LightRevealScrimViewModel lightRevealScrimViewModel, LightRevealScrim lightRevealScrim, WallpaperViewModel wallpaperViewModel, CoroutineDispatcher coroutineDispatcher, MSDLPlayer mSDLPlayer, LogBuffer logBuffer) {
        this.keyguardRootView = keyguardRootView;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.keyguardJankViewModel = keyguardJankViewModel;
        this.occludingAppDeviceEntryMessageViewModel = occludingAppDeviceEntryMessageViewModel;
        this.chipbarCoordinator = chipbarCoordinator;
        this.keyguardBlueprintViewModel = keyguardBlueprintViewModel;
        this.configuration = configurationState;
        this.context = context;
        this.keyguardIndicationController = keyguardIndicationController;
        this.shadeInteractor = shadeInteractor;
        this.interactionJankMonitor = interactionJankMonitor;
        this.deviceEntryHapticsInteractor = deviceEntryHapticsInteractor;
        this.vibratorHelper = vibratorHelper;
        this.falsingManager = falsingManager;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.smartspaceViewModel = keyguardSmartspaceViewModel;
        this.clockInteractor = keyguardClockInteractor;
        this.keyguardViewMediator = keyguardViewMediator;
        this.deviceEntryUnlockTrackerViewBinder = optional;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.lightRevealScrimViewModel = lightRevealScrimViewModel;
        this.lightRevealScrim = lightRevealScrim;
        this.wallpaperViewModel = wallpaperViewModel;
        this.mainDispatcher = coroutineDispatcher;
        this.msdlPlayer = mSDLPlayer;
        this.blueprintLog = logBuffer;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        DisposableHandles disposableHandles = this.rootViewHandle;
        if (disposableHandles != null) {
            disposableHandles.dispose();
        }
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.statusBarKeyguardViewManager;
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        LogBuffer logBuffer = this.blueprintLog;
        KeyguardRootView keyguardRootView = this.keyguardRootView;
        KeyguardRootViewModel keyguardRootViewModel = this.keyguardRootViewModel;
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.keyguardBlueprintViewModel;
        this.rootViewHandle = KeyguardRootViewBinder.bind(keyguardRootView, keyguardRootViewModel, keyguardBlueprintViewModel, this.configuration, this.occludingAppDeviceEntryMessageViewModel, this.chipbarCoordinator, this.shadeInteractor, this.smartspaceViewModel, this.deviceEntryHapticsInteractor, this.vibratorHelper, this.falsingManager, statusBarKeyguardViewManager, this.mainDispatcher, mSDLPlayer, logBuffer);
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.jankHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        this.jankHandle = KeyguardJankBinder.bind(this.keyguardRootView, this.keyguardJankViewModel, this.interactionJankMonitor, this.clockInteractor, this.keyguardViewMediator, this.mainDispatcher);
        this.keyguardIndicationController.setIndicationArea(new KeyguardIndicationArea(this.context));
        LightRevealScrimViewBinder.bind(this.lightRevealScrim, this.lightRevealScrimViewModel, this.wallpaperViewModel);
        KeyguardBlueprintViewBinder.bind(this.keyguardRootView, keyguardBlueprintViewModel, this.keyguardClockViewModel, this.smartspaceViewModel, this.blueprintLog);
        if (this.deviceEntryUnlockTrackerViewBinder.isPresent()) {
            this.deviceEntryUnlockTrackerViewBinder.get().getClass();
            throw new ClassCastException();
        }
    }
}
