package com.android.systemui.dreams.homecontrols.shared;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsComponentInfo;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IHomeControlsRemoteProxyExtKt$controlsSettings$1$listener$1 extends Binder implements IOnControlsSettingsChangeListener {
    public final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public IHomeControlsRemoteProxyExtKt$controlsSettings$1$listener$1(ProducerScope producerScope) {
        this.$$this$conflatedCallbackFlow = producerScope;
        attachInterface(this, "com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener");
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener
    public final void onControlsSettingsChanged(ComponentName componentName, boolean z) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new HomeControlsComponentInfo(componentName, z));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        ComponentName componentName = (ComponentName) parcel.readTypedObject(ComponentName.CREATOR);
        boolean z = parcel.readBoolean();
        parcel.enforceNoDataAvail();
        onControlsSettingsChanged(componentName, z);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
