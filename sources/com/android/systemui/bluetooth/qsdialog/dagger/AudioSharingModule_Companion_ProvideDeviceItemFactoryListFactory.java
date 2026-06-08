package com.android.systemui.bluetooth.qsdialog.dagger;

import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.bluetooth.qsdialog.ActiveMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AudioSharingMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AvailableAudioSharingMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AvailableMediaDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.ConnectedDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.SavedDeviceItemFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AudioSharingModule_Companion_ProvideDeviceItemFactoryListFactory implements Provider {
    public static ListBuilder provideDeviceItemFactoryList(LocalBluetoothManager localBluetoothManager) {
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listBuilderCreateListBuilder.add(new ActiveMediaDeviceItemFactory());
        if (localBluetoothManager != null) {
            AudioSharingMediaDeviceItemFactory audioSharingMediaDeviceItemFactory = new AudioSharingMediaDeviceItemFactory();
            audioSharingMediaDeviceItemFactory.localBluetoothManager = localBluetoothManager;
            VarHandle.storeStoreFence();
            listBuilderCreateListBuilder.add(audioSharingMediaDeviceItemFactory);
            AvailableAudioSharingMediaDeviceItemFactory availableAudioSharingMediaDeviceItemFactory = new AvailableAudioSharingMediaDeviceItemFactory();
            availableAudioSharingMediaDeviceItemFactory.localBluetoothManager = localBluetoothManager;
            VarHandle.storeStoreFence();
            listBuilderCreateListBuilder.add(availableAudioSharingMediaDeviceItemFactory);
        }
        listBuilderCreateListBuilder.add(new AvailableMediaDeviceItemFactory());
        listBuilderCreateListBuilder.add(new ConnectedDeviceItemFactory());
        listBuilderCreateListBuilder.add(new SavedDeviceItemFactory());
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        listBuilderBuild.getClass();
        return listBuilderBuild;
    }
}
