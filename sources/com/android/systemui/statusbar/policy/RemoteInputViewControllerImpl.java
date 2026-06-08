package com.android.systemui.statusbar.policy;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.pm.ShortcutManager;
import android.util.ArraySet;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.statusbar.NotificationRemoteInputManager$$ExternalSyntheticLambda2;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputViewControllerImpl implements RemoteInputViewController {
    public final NotificationRemoteInputManager$$ExternalSyntheticLambda2 bouncerChecker;
    public NotificationEntry entry;
    public boolean isBound;
    public RemoteInputViewControllerImpl$onFocusChangeListener$1 onFocusChangeListener;
    public ArraySet onSendListeners;
    public RemoteInputViewControllerImpl$onSendRemoteInputListener$1 onSendRemoteInputListener;
    public PendingIntent pendingIntent;
    public RemoteInput remoteInput;
    public RemoteInputController remoteInputController;
    public RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler;
    public RemoteInput[] remoteInputs;
    public ShortcutManager shortcutManager;
    public UiEventLogger uiEventLogger;
    public RemoteInputView view;

    public final void setRemoteInput(RemoteInput remoteInput) {
        RemoteInputView remoteInputView = this.view;
        this.remoteInput = remoteInput;
        if (remoteInput != null) {
            if (!this.isBound) {
                remoteInput = null;
            }
            if (remoteInput != null) {
                remoteInputView.mEditText.setHint(remoteInput.getLabel());
                remoteInputView.setSupportedMimeTypes(remoteInput.getAllowedDataTypes());
            }
        }
    }

    public final void unbind() {
        RemoteInputView remoteInputView = this.view;
        if (this.isBound) {
            this.isBound = false;
            remoteInputView.mEditTextFocusChangeListeners.remove(this.onFocusChangeListener);
            remoteInputView.mOnSendListeners.remove(this.onSendRemoteInputListener);
        }
    }
}
