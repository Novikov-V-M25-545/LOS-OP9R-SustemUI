package com.android.systemui.bluetooth.qsdialog.dagger;

import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.DeviceItemType;
import dagger.internal.Provider;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSharingModule_Companion_ProvideDeviceItemDisplayPriorityFactory implements Provider {
    public static ListBuilder provideDeviceItemDisplayPriority(LocalBluetoothManager localBluetoothManager) {
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listBuilderCreateListBuilder.add(DeviceItemType.ACTIVE_MEDIA_BLUETOOTH_DEVICE);
        if (localBluetoothManager != null) {
            listBuilderCreateListBuilder.add(DeviceItemType.AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE);
            listBuilderCreateListBuilder.add(DeviceItemType.AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE);
        }
        listBuilderCreateListBuilder.add(DeviceItemType.AVAILABLE_MEDIA_BLUETOOTH_DEVICE);
        listBuilderCreateListBuilder.add(DeviceItemType.CONNECTED_BLUETOOTH_DEVICE);
        listBuilderCreateListBuilder.add(DeviceItemType.SAVED_BLUETOOTH_DEVICE);
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        listBuilderBuild.getClass();
        return listBuilderBuild;
    }
}
