package com.android.systemui.qs;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFooterViewController$$ExternalSyntheticLambda0 implements View.OnLongClickListener {
    public /* synthetic */ QSFooterViewController f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        QSFooterViewController qSFooterViewController = this.f$0;
        CharSequence text = qSFooterViewController.mBuildText.getText();
        if (TextUtils.isEmpty(text)) {
            return false;
        }
        ((ClipboardManager) ((UserTrackerImpl) qSFooterViewController.mUserTracker).getUserContext().getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText(qSFooterViewController.mView.getResources().getString(R.string.build_number_clip_data_label), text));
        Toast.makeText(qSFooterViewController.mView.getContext(), R.string.build_number_copy_toast, 0).show();
        return true;
    }
}
