package com.android.systemui.qs;

import com.android.wm.shell.R;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSSecurityFooterUtils$$ExternalSyntheticLambda20 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSSecurityFooterUtils f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object f$2;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.mContext.getString(R.string.monitoring_description_two_named_vpns, this.f$1, (String) this.f$2);
            case 1:
                return this.f$0.mContext.getString(R.string.monitoring_description_two_named_vpns, this.f$1, (String) this.f$2);
            default:
                return this.f$0.mContext.getString(R.string.quick_settings_disclosure_named_management_named_vpn, (CharSequence) this.f$2, this.f$1);
        }
    }
}
