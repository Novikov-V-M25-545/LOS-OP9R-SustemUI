package com.android.systemui.bouncer.data.repository;

import android.R;
import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmergencyServicesRepository {
    public final ReadonlyStateFlow enableEmergencyCallWhileSimLocked;
    public final Resources resources;

    public EmergencyServicesRepository(Resources resources, ConfigurationRepository configurationRepository, CoroutineScope coroutineScope) {
        this.resources = resources;
        Flow flow = ((ConfigurationRepositoryImpl) configurationRepository).onConfigurationChange;
        EmergencyServicesRepository$special$$inlined$map$1 emergencyServicesRepository$special$$inlined$map$1 = new EmergencyServicesRepository$special$$inlined$map$1();
        emergencyServicesRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        emergencyServicesRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.enableEmergencyCallWhileSimLocked = FlowKt.stateIn(emergencyServicesRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Eagerly, Boolean.valueOf(resources.getBoolean(R.bool.config_fillSecondaryBuiltInDisplayCutout)));
    }
}
