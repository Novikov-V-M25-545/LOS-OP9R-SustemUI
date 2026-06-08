package com.android.systemui.dreams.data.repository;

import android.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamSettingsRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i = this.$r8$classId;
        DreamSettingsRepositoryImpl dreamSettingsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_earcFeatureDisabled_default);
                break;
            case 1:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_earcEnabled_userConfigurable);
                break;
            case 2:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_duplicate_port_omadm_wappush);
                break;
            default:
                z = dreamSettingsRepositoryImpl.resources.getBoolean(R.bool.config_eap_sim_based_auth_supported);
                break;
        }
        return Boolean.valueOf(z);
    }
}
