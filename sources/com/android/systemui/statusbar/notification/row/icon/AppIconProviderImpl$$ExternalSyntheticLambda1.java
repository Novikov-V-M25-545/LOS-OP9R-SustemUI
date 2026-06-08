package com.android.systemui.statusbar.notification.row.icon;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.os.UserHandle;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.mono.MonoIconThemeController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppIconProviderImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppIconProviderImpl f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;

    public /* synthetic */ AppIconProviderImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AppIconProviderImpl appIconProviderImpl = this.f$0;
                String str = this.f$1;
                UserHandle userHandle = this.f$2;
                Context context = appIconProviderImpl.sysuiContext;
                int i = context.getResources().getConfiguration().densityDpi;
                int dimensionPixelSize = appIconProviderImpl.sysuiContext.getResources().getDimensionPixelSize(ActivityManager.isLowRamDeviceStatic() ? R.dimen.preference_child_padding_side : R.dimen.preference_breadcrumbs_padding_start_material);
                AppIconProviderImpl$$ExternalSyntheticLambda4 appIconProviderImpl$$ExternalSyntheticLambda4 = new AppIconProviderImpl$$ExternalSyntheticLambda4();
                MonoIconThemeController monoIconThemeController = new MonoIconThemeController();
                monoIconThemeController.colorProvider = appIconProviderImpl$$ExternalSyntheticLambda4;
                VarHandle.storeStoreFence();
                return appIconProviderImpl.fetchAppIconBitmapInfo(new BaseIconFactory(context, i, dimensionPixelSize, monoIconThemeController, 8), str, userHandle, false);
            default:
                AppIconProviderImpl appIconProviderImpl2 = this.f$0;
                return appIconProviderImpl2.fetchAppIconBitmapInfo(appIconProviderImpl2.getStandardIconFactory(), this.f$1, this.f$2, true);
        }
    }
}
