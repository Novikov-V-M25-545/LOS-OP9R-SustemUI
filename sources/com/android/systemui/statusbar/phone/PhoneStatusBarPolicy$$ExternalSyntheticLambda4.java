package com.android.systemui.statusbar.phone;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$State;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.domain.model.ZenModeInfo;
import com.android.wm.shell.R;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarPolicy f$0;

    public /* synthetic */ PhoneStatusBarPolicy$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        Icon iconCreateWithResource;
        int i = this.$r8$classId;
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.f$0;
        switch (i) {
            case 0:
                ZenModeInfo zenModeInfo = (ZenModeInfo) obj;
                StatusBarIconController statusBarIconController = phoneStatusBarPolicy.mIconController;
                z = zenModeInfo != null;
                if (z) {
                    Icon.Loaded loaded = zenModeInfo.icon;
                    String str = phoneStatusBarPolicy.mSlotZen;
                    String str2 = loaded.packageName;
                    int iIntValue = loaded.resId.intValue();
                    Drawable drawable = loaded.drawable;
                    String string = phoneStatusBarPolicy.mResources.getString(R.string.active_mode_content_description, zenModeInfo.name);
                    StatusBarIcon.Shape shape = StatusBarIcon.Shape.FIXED_SPACE;
                    StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
                    if (str2 != null) {
                        statusBarIconControllerImpl.getClass();
                        iconCreateWithResource = android.graphics.drawable.Icon.createWithResource(str2, iIntValue);
                    } else {
                        iconCreateWithResource = android.graphics.drawable.Icon.createWithResource(statusBarIconControllerImpl.mContext, iIntValue);
                    }
                    statusBarIconControllerImpl.setResourceIconInternal(str, iconCreateWithResource, drawable, string, StatusBarIcon.Type.ResourceIcon, shape);
                }
                if (z != phoneStatusBarPolicy.mZenVisible) {
                    ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(phoneStatusBarPolicy.mSlotZen, z);
                    phoneStatusBarPolicy.mZenVisible = z;
                }
                break;
            default:
                ConnectedDisplayInteractor$State connectedDisplayInteractor$State = (ConnectedDisplayInteractor$State) obj;
                phoneStatusBarPolicy.getClass();
                z = connectedDisplayInteractor$State != ConnectedDisplayInteractor$State.DISCONNECTED;
                if (PhoneStatusBarPolicy.DEBUG) {
                    StringBuilder sb = new StringBuilder("connected_display: ");
                    sb.append(z ? "showing" : "hiding");
                    sb.append(" icon");
                    Log.d("PhoneStatusBarPolicy", sb.toString());
                }
                ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotConnectedDisplay, z);
                break;
        }
    }
}
