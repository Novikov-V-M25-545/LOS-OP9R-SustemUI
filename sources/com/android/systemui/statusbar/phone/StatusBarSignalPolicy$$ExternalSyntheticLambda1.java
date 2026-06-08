package com.android.systemui.statusbar.phone;

import android.content.Context;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.wm.shell.R;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarSignalPolicy$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarSignalPolicy f$0;

    public /* synthetic */ StatusBarSignalPolicy$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String string;
        int i = this.$r8$classId;
        boolean z = false;
        StatusBarSignalPolicy statusBarSignalPolicy = this.f$0;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = statusBarSignalPolicy.mSlotAirplane;
                StatusBarIconController statusBarIconController = statusBarSignalPolicy.mIconController;
                if (zBooleanValue && !statusBarSignalPolicy.mHideAirplane) {
                    z = true;
                }
                StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
                statusBarIconControllerImpl.setIconVisibility(str, z);
                if (z) {
                    statusBarIconControllerImpl.setIcon(statusBarSignalPolicy.mContext.getString(R.string.accessibility_airplane_mode), str, R.drawable.stat_sys_airplane_mode);
                    return;
                }
                return;
            default:
                Icon.Resource resource = (Icon.Resource) obj;
                String str2 = statusBarSignalPolicy.mSlotEthernet;
                StatusBarIconController statusBarIconController2 = statusBarSignalPolicy.mIconController;
                if (resource == null) {
                    ((StatusBarIconControllerImpl) statusBarIconController2).setIconVisibility(str2, false);
                    return;
                }
                int i2 = resource.resId;
                ContentDescription contentDescription = resource.contentDescription;
                Context context = statusBarSignalPolicy.mContext;
                if (contentDescription == null) {
                    string = null;
                } else if (contentDescription instanceof ContentDescription.Loaded) {
                    string = ((ContentDescription.Loaded) contentDescription).description;
                } else {
                    if (!(contentDescription instanceof ContentDescription.Resource)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    string = context.getString(((ContentDescription.Resource) contentDescription).res);
                }
                StatusBarIconControllerImpl statusBarIconControllerImpl2 = (StatusBarIconControllerImpl) statusBarIconController2;
                statusBarIconControllerImpl2.setIcon(string, str2, i2);
                statusBarIconControllerImpl2.setIconVisibility(str2, true);
                return;
        }
    }
}
