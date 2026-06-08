package com.android.systemui.keyguard.ui.binder;

import android.widget.ImageView;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryBackgroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceEntryIconViewBinder {
    /* JADX INFO: renamed from: bind-7D8XEZs, reason: not valid java name */
    public static final DisposableHandles m2325bind7D8XEZs(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, DeviceEntryIconView deviceEntryIconView, DeviceEntryIconViewModel deviceEntryIconViewModel, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel, FalsingManager falsingManager, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, Color color) {
        DisposableHandles disposableHandles = new DisposableHandles();
        TouchHandlingView touchHandlingView = deviceEntryIconView.touchHandlingView;
        ImageView imageView = deviceEntryIconView.iconView;
        ImageView imageView2 = deviceEntryIconView.bgView;
        DeviceEntryIconViewBinder$bind$1 deviceEntryIconViewBinder$bind$1 = new DeviceEntryIconViewBinder$bind$1();
        deviceEntryIconViewBinder$bind$1.$falsingManager = falsingManager;
        deviceEntryIconViewBinder$bind$1.$applicationScope = coroutineScope;
        deviceEntryIconViewBinder$bind$1.$viewModel = deviceEntryIconViewModel;
        VarHandle.storeStoreFence();
        touchHandlingView.listener = deviceEntryIconViewBinder$bind$1;
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(deviceEntryIconView, coroutineDispatcher, new DeviceEntryIconViewBinder$bind$2(deviceEntryIconViewModel, imageView2, deviceEntryIconView, null), 2));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(deviceEntryIconView, null, new DeviceEntryIconViewBinder$bind$3(deviceEntryIconViewModel, touchHandlingView, deviceEntryIconView, mSDLPlayer, vibratorHelper, coroutineScope, null), 3));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(imageView, null, new DeviceEntryIconViewBinder$bind$4(imageView, color, deviceEntryIconView, deviceEntryForegroundViewModel, null), 3));
        disposableHandles.plusAssign(RepeatWhenAttachedKt.repeatWhenAttached$default(imageView2, coroutineDispatcher, new DeviceEntryIconViewBinder$bind$5(deviceEntryBackgroundViewModel, imageView2, null), 2));
        return disposableHandles;
    }
}
