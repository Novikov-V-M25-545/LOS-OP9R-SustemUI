package com.android.keyguard;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ Drawable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        Drawable drawable = this.f$1;
        ImageView imageView = (ImageView) userSwitcherViewMode.mView.findViewById(R.id.user_icon);
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }
}
