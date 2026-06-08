package com.android.systemui.communal.data.repository;

import android.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalSettingsRepositoryImpl f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int integer;
        int i = this.$r8$classId;
        CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                integer = communalSettingsRepositoryImpl.resources.getInteger(R.integer.device_idle_light_idle_maintenance_max_budget_ms);
                break;
            default:
                integer = communalSettingsRepositoryImpl.resources.getBoolean(R.bool.config_honor_data_retry_timer_for_emergency_network);
                break;
        }
        return Integer.valueOf(integer);
    }
}
