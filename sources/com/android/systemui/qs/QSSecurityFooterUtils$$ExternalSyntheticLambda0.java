package com.android.systemui.qs;

import android.content.Context;
import com.android.app.viewcapture.data.ViewNode;
import com.android.wm.shell.R;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSSecurityFooterUtils$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSSecurityFooterUtils f$0;

    public /* synthetic */ QSSecurityFooterUtils$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        QSSecurityFooterUtils qSSecurityFooterUtils = this.f$0;
        switch (i) {
            case 0:
                Context context = qSSecurityFooterUtils.mContext;
                if (context == null) {
                    return null;
                }
                return context.getString(R.string.monitoring_title_device_owned);
            case 1:
                Context context2 = qSSecurityFooterUtils.mContext;
                if (context2 == null) {
                    return null;
                }
                return context2.getString(R.string.quick_settings_disclosure_managed_profile_network_activity);
            case 2:
                Context context3 = qSSecurityFooterUtils.mContext;
                if (context3 == null) {
                    return null;
                }
                return context3.getString(R.string.monitoring_subtitle_ca_certificate);
            case 3:
                Context context4 = qSSecurityFooterUtils.mContext;
                if (context4 == null) {
                    return null;
                }
                return context4.getString(R.string.monitoring_subtitle_network_logging);
            case 4:
                Context context5 = qSSecurityFooterUtils.mContext;
                if (context5 == null) {
                    return null;
                }
                return context5.getString(R.string.monitoring_subtitle_vpn);
            case 5:
                Context context6 = qSSecurityFooterUtils.mContext;
                if (context6 == null) {
                    return null;
                }
                return context6.getString(R.string.monitoring_button_view_policies);
            case 6:
                Context context7 = qSSecurityFooterUtils.mContext;
                if (context7 == null) {
                    return null;
                }
                return context7.getString(R.string.monitoring_description_management);
            case 7:
                Context context8 = qSSecurityFooterUtils.mContext;
                if (context8 == null) {
                    return null;
                }
                return context8.getString(R.string.monitoring_description_management_ca_certificate);
            case 8:
                Context context9 = qSSecurityFooterUtils.mContext;
                if (context9 == null) {
                    return null;
                }
                return context9.getString(R.string.monitoring_description_managed_profile_ca_certificate);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                Context context10 = qSSecurityFooterUtils.mContext;
                if (context10 == null) {
                    return null;
                }
                return context10.getString(R.string.monitoring_description_management_network_logging);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                Context context11 = qSSecurityFooterUtils.mContext;
                if (context11 == null) {
                    return null;
                }
                return context11.getString(R.string.monitoring_description_managed_profile_network_logging);
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                Context context12 = qSSecurityFooterUtils.mContext;
                if (context12 == null) {
                    return null;
                }
                return context12.getString(R.string.quick_settings_disclosure_management);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                Context context13 = qSSecurityFooterUtils.mContext;
                if (context13 == null) {
                    return null;
                }
                return context13.getString(R.string.quick_settings_disclosure_management_monitoring);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                Context context14 = qSSecurityFooterUtils.mContext;
                if (context14 == null) {
                    return null;
                }
                return context14.getString(R.string.quick_settings_disclosure_management_vpns);
            default:
                Context context15 = qSSecurityFooterUtils.mContext;
                if (context15 == null) {
                    return null;
                }
                return context15.getString(R.string.quick_settings_disclosure_managed_profile_monitoring);
        }
    }
}
