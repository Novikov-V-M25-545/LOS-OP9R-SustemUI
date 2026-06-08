package com.android.systemui.statusbar.notification.row.icon;

import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppIconProviderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppIconProviderImpl f$0;

    public /* synthetic */ AppIconProviderImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i = this.$r8$classId;
        AppIconProviderImpl appIconProviderImpl = this.f$0;
        BitmapInfo bitmapInfo = (BitmapInfo) obj;
        switch (i) {
            case 0:
                FastBitmapDrawable fastBitmapDrawableNewIcon$default = BitmapInfo.newIcon$default(bitmapInfo, appIconProviderImpl.sysuiContext, 1, 4);
                fastBitmapDrawableNewIcon$default.isAnimationEnabled = false;
                return fastBitmapDrawableNewIcon$default;
            default:
                FastBitmapDrawable fastBitmapDrawableNewIcon$default2 = BitmapInfo.newIcon$default(bitmapInfo, appIconProviderImpl.sysuiContext, 0, 4);
                fastBitmapDrawableNewIcon$default2.isAnimationEnabled = false;
                return fastBitmapDrawableNewIcon$default2;
        }
    }
}
