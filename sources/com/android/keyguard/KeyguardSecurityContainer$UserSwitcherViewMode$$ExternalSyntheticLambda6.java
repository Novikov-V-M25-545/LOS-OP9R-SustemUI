package com.android.keyguard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.UserManager;
import com.android.internal.util.UserIcons;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 f$2;

    @Override // java.lang.Runnable
    public final void run() {
        Object defaultUserIcon;
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        int i = this.f$1;
        KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 = this.f$2;
        Bitmap userIcon = UserManager.get(userSwitcherViewMode.mView.getContext()).getUserIcon(i);
        if (userIcon != null) {
            int dimensionPixelSize = userSwitcherViewMode.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_icon_size);
            Context context = userSwitcherViewMode.mView.getContext();
            Bitmap bitmapScaleDownIfNecessary = Icon.scaleDownIfNecessary(userIcon, dimensionPixelSize, dimensionPixelSize);
            int i2 = CircleFramedDrawable.$r8$clinit;
            defaultUserIcon = new CircleFramedDrawable(bitmapScaleDownIfNecessary, context.getResources().getDimensionPixelSize(17105871));
        } else {
            defaultUserIcon = UserIcons.getDefaultUserIcon(userSwitcherViewMode.mResources, i, false);
        }
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0.accept(defaultUserIcon);
    }
}
