package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.qs.pipeline.domain.autoaddable.DeviceControlsAutoAddable;
import com.android.systemui.qs.pipeline.domain.autoaddable.DeviceControlsAutoAddable$autoAddSignal$1$callback$1;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceControlsControllerImpl {
    public DeviceControlsAutoAddable$autoAddSignal$1$callback$1 callback;
    public final Context context;
    public final ControlsComponent controlsComponent;
    public final DeviceControlsControllerImpl$listingCallback$1 listingCallback;
    public Integer position;
    public final SecureSettings secureSettings;
    public final UserContextProvider userContextProvider;

    public DeviceControlsControllerImpl(Context context, ControlsComponent controlsComponent, UserContextProvider userContextProvider, SecureSettings secureSettings) {
        this.context = context;
        this.controlsComponent = controlsComponent;
        this.userContextProvider = userContextProvider;
        this.secureSettings = secureSettings;
        DeviceControlsControllerImpl$listingCallback$1 deviceControlsControllerImpl$listingCallback$1 = new DeviceControlsControllerImpl$listingCallback$1();
        deviceControlsControllerImpl$listingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listingCallback = deviceControlsControllerImpl$listingCallback$1;
    }

    public static void addPackageToSeededSet(SharedPreferences sharedPreferences, String str) {
        Set<String> set = EmptySet.INSTANCE;
        Set<String> stringSet = sharedPreferences.getStringSet("SeedingCompleted", set);
        if (stringSet != null) {
            set = stringSet;
        }
        Set<String> mutableSet = CollectionsKt.toMutableSet(set);
        mutableSet.add(str);
        sharedPreferences.edit().putStringSet("SeedingCompleted", mutableSet).apply();
    }

    public final void fireControlsUpdate() {
        Log.i("DeviceControlsControllerImpl", "Setting DeviceControlsTile position: " + this.position);
        DeviceControlsAutoAddable$autoAddSignal$1$callback$1 deviceControlsAutoAddable$autoAddSignal$1$callback$1 = this.callback;
        if (deviceControlsAutoAddable$autoAddSignal$1$callback$1 != null) {
            Integer num = this.position;
            DeviceControlsAutoAddable deviceControlsAutoAddable = deviceControlsAutoAddable$autoAddSignal$1$callback$1.this$0;
            if (num != null) {
                ChannelResult.m2677boximpl(((ProducerCoroutine) deviceControlsAutoAddable$autoAddSignal$1$callback$1.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(new AutoAddSignal.Add(deviceControlsAutoAddable.spec, num.intValue())));
            }
            deviceControlsAutoAddable.deviceControlsController.removeCallback();
        }
    }

    public final void removeCallback() {
        this.position = null;
        this.callback = null;
        Optional optional = this.controlsComponent.controlsListingController;
        DeviceControlsControllerImpl$setCallback$1 deviceControlsControllerImpl$setCallback$1 = new DeviceControlsControllerImpl$setCallback$1(2);
        deviceControlsControllerImpl$setCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(deviceControlsControllerImpl$setCallback$1);
    }
}
