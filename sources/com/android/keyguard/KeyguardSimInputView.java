package com.android.keyguard;

import android.widget.ImageView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardSimInputView extends KeyguardPinBasedInputView {
    public KeyguardEsimArea disableESimButton;
    public ImageView simImageView;

    @Override // com.android.keyguard.KeyguardPinBasedInputView, com.android.keyguard.KeyguardAbsKeyInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.simImageView = (ImageView) findViewById(R.id.keyguard_sim);
        this.disableESimButton = (KeyguardEsimArea) findViewById(R.id.keyguard_esim_area);
        super.onFinishInflate();
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputView
    public final void reloadColors() {
        super.reloadColors();
        int color = getContext().getColor(android.R.color.material_blue_grey_800);
        ImageView imageView = this.simImageView;
        if (imageView != null) {
            imageView.getDrawable().setTint(color);
        }
    }

    public final void setESimLocked(int i, boolean z) {
        KeyguardEsimArea keyguardEsimArea = this.disableESimButton;
        if (keyguardEsimArea != null) {
            keyguardEsimArea.mSubscriptionId = i;
        }
        if (keyguardEsimArea != null) {
            keyguardEsimArea.setVisibility(z ? 0 : 8);
        }
        ImageView imageView = this.simImageView;
        if (imageView != null) {
            imageView.setVisibility(z ? 8 : 0);
        }
    }
}
