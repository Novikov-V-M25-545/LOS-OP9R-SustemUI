package com.android.systemui.bluetooth.qsdialog;

import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingDialogDelegate implements SystemUIDialog.Delegate {
    public CachedBluetoothDevice cachedBluetoothDevice;
    public CoroutineScope coroutineScope;
    public SystemUIDialog.Factory sysuiDialogFactory;
    public UiEventLogger uiEventLogger;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass58 viewModelFactory;

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        View viewInflate = systemUIDialog.getLayoutInflater().inflate(R.layout.audio_sharing_dialog, (ViewGroup) null);
        systemUIDialog.setView(viewInflate);
        TextView textView = (TextView) viewInflate.requireViewById(R.id.subtitle);
        TextView textView2 = (TextView) viewInflate.requireViewById(R.id.share_audio_button);
        Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AudioSharingDialogDelegate$beforeCreate$1$job$1(this, systemUIDialog, textView, (Button) viewInflate.requireViewById(R.id.switch_active_button), textView2, null), 7);
        AudioSharingDialogDelegate$beforeCreate$1$1 audioSharingDialogDelegate$beforeCreate$1$1 = new AudioSharingDialogDelegate$beforeCreate$1$1();
        audioSharingDialogDelegate$beforeCreate$1$1.$job = jobLaunchTraced$default;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(systemUIDialog, audioSharingDialogDelegate$beforeCreate$1$1);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.sysuiDialogFactory;
        return factory.create(factory.mContext, this);
    }
}
