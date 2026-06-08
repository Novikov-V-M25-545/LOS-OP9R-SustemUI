package com.android.settingslib.volume.data.repository;

import android.media.IVolumeController;
import com.android.settingslib.volume.data.model.VolumeControllerEvent;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ProducingVolumeController extends IVolumeController.Stub {
    public ReadonlySharedFlow events;
    public SharedFlowImpl mutableEvents;

    public final void dismiss() {
        this.mutableEvents.tryEmit(VolumeControllerEvent.Dismiss.INSTANCE);
    }

    public final void displayCsdWarning(int i, int i2) {
        SharedFlowImpl sharedFlowImpl = this.mutableEvents;
        VolumeControllerEvent.DisplayCsdWarning displayCsdWarning = new VolumeControllerEvent.DisplayCsdWarning();
        displayCsdWarning.csdWarning = i;
        displayCsdWarning.displayDurationMs = i2;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(displayCsdWarning);
    }

    public final void displaySafeVolumeWarning(int i) {
        SharedFlowImpl sharedFlowImpl = this.mutableEvents;
        VolumeControllerEvent.DisplaySafeVolumeWarning displaySafeVolumeWarning = new VolumeControllerEvent.DisplaySafeVolumeWarning();
        displaySafeVolumeWarning.flags = i;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(displaySafeVolumeWarning);
    }

    public final void masterMuteChanged(int i) {
        SharedFlowImpl sharedFlowImpl = this.mutableEvents;
        VolumeControllerEvent.MasterMuteChanged masterMuteChanged = new VolumeControllerEvent.MasterMuteChanged();
        masterMuteChanged.flags = i;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(masterMuteChanged);
    }

    public final void setA11yMode(int i) {
        SharedFlowImpl sharedFlowImpl = this.mutableEvents;
        VolumeControllerEvent.SetA11yMode setA11yMode = new VolumeControllerEvent.SetA11yMode();
        setA11yMode.mode = i;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(setA11yMode);
    }

    public final void setLayoutDirection(int i) {
        SharedFlowImpl sharedFlowImpl = this.mutableEvents;
        VolumeControllerEvent.SetLayoutDirection setLayoutDirection = new VolumeControllerEvent.SetLayoutDirection();
        setLayoutDirection.layoutDirection = i;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(setLayoutDirection);
    }

    public final void volumeChanged(int i, int i2) {
        SharedFlowImpl sharedFlowImpl = this.mutableEvents;
        VolumeControllerEvent.VolumeChanged volumeChanged = new VolumeControllerEvent.VolumeChanged();
        volumeChanged.streamType = i;
        volumeChanged.flags = i2;
        VarHandle.storeStoreFence();
        sharedFlowImpl.tryEmit(volumeChanged);
    }
}
