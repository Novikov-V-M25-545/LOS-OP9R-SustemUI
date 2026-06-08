package com.android.systemui.privacy;

import android.view.View;
import com.android.systemui.privacy.PrivacyDialog;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDialog$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ Function4 $activityStarter;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag != null) {
            PrivacyDialog.PrivacyElement privacyElement = (PrivacyDialog.PrivacyElement) tag;
            this.$activityStarter.invoke(privacyElement.packageName, Integer.valueOf(privacyElement.userId), privacyElement.attributionTag, privacyElement.navigationIntent);
        }
    }
}
