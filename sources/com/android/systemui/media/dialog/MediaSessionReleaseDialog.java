package com.android.systemui.media.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaSessionReleaseDialog extends SystemUIDialog {
    public ColorFilter mButtonColorFilter;
    public Context mContext;
    public View mDialogView;
    public int mIconColor;
    public MediaSessionReleaseDialog$$ExternalSyntheticLambda0 mPositiveButtonListener;

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog, android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDialogView = LayoutInflater.from(this.mContext).inflate(R.layout.media_session_end_dialog, (ViewGroup) null);
        Window window = getWindow();
        window.setType(2017);
        window.setContentView(this.mDialogView);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        attributes.width = (int) (((double) this.mContext.getResources().getDisplayMetrics().widthPixels) * 0.9d);
        ImageView imageView = (ImageView) this.mDialogView.requireViewById(R.id.end_icon);
        imageView.setImageDrawable(this.mContext.getDrawable(R.drawable.media_output_status_failed));
        imageView.setImageTintList(ColorStateList.valueOf(this.mIconColor));
        Button button = (Button) this.mDialogView.requireViewById(R.id.stop_button);
        button.setOnClickListener(this.mPositiveButtonListener);
        button.getBackground().setColorFilter(this.mButtonColorFilter);
        Button button2 = (Button) this.mDialogView.requireViewById(R.id.cancel_button);
        MediaSessionReleaseDialog$$ExternalSyntheticLambda1 mediaSessionReleaseDialog$$ExternalSyntheticLambda1 = new MediaSessionReleaseDialog$$ExternalSyntheticLambda1();
        mediaSessionReleaseDialog$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(mediaSessionReleaseDialog$$ExternalSyntheticLambda1);
        button2.getBackground().setColorFilter(this.mButtonColorFilter);
    }
}
