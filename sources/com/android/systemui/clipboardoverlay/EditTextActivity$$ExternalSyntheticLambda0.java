package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.os.PersistableBundle;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditTextActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ EditTextActivity f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditTextActivity editTextActivity = this.f$0;
        int i = EditTextActivity.$r8$clinit;
        ((InputMethodManager) editTextActivity.getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(editTextActivity.mEditText.getWindowToken(), 0);
        Editable text = editTextActivity.mEditText.getText();
        text.clearSpans();
        ClipData clipDataNewPlainText = ClipData.newPlainText("text", text);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", editTextActivity.mSensitive);
        clipDataNewPlainText.getDescription().setExtras(persistableBundle);
        editTextActivity.mClipboardManager.setPrimaryClip(clipDataNewPlainText);
        editTextActivity.finish();
    }
}
