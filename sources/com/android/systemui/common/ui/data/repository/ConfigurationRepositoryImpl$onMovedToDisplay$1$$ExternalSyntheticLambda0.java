package com.android.systemui.common.ui.data.repository;

import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ConfigurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConfigurationRepositoryImpl f$0;
    public /* synthetic */ ConfigurationController.ConfigurationListener f$1;

    public /* synthetic */ ConfigurationRepositoryImpl$onMovedToDisplay$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ConfigurationRepositoryImpl configurationRepositoryImpl = this.f$0;
                configurationRepositoryImpl.configurationController.removeCallback((ConfigurationRepositoryImpl$onMovedToDisplay$1$callback$1) this.f$1);
                break;
            case 1:
                ConfigurationRepositoryImpl configurationRepositoryImpl2 = this.f$0;
                configurationRepositoryImpl2.configurationController.removeCallback((ConfigurationRepositoryImpl$configurationValues$1$callback$1) this.f$1);
                break;
            case 2:
                ConfigurationRepositoryImpl configurationRepositoryImpl3 = this.f$0;
                configurationRepositoryImpl3.configurationController.removeCallback((ConfigurationRepositoryImpl$onAnyConfigurationChange$1$callback$1) this.f$1);
                break;
            default:
                ConfigurationRepositoryImpl configurationRepositoryImpl4 = this.f$0;
                configurationRepositoryImpl4.configurationController.removeCallback((ConfigurationRepositoryImpl$onConfigurationChange$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
