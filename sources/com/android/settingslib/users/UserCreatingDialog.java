package com.android.settingslib.users;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserCreatingDialog extends AlertDialog {
    public UserCreatingDialog(Context context, boolean z) {
        super(context, R.style.Theme.DeviceDefault.Light.Dialog.Alert);
        setCancelable(false);
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.android.wm.shell.R.layout.user_creation_progress_dialog, (ViewGroup) null);
        String string = getContext().getString(z ? com.android.wm.shell.R.string.creating_new_guest_dialog_message : com.android.wm.shell.R.string.creating_new_user_dialog_message);
        viewInflate.setAccessibilityPaneTitle(string);
        ((TextView) viewInflate.findViewById(com.android.wm.shell.R.id.message)).setText(string);
        setView(viewInflate);
        getWindow().setType(2010);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.privateFlags = 272;
        getWindow().setAttributes(attributes);
    }
}
