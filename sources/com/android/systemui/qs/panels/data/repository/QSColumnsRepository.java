package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import com.android.wm.shell.R;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSColumnsRepository {
    public final ChannelFlowTransformLatest columns;
    public final int defaultColumns;
    public final ChannelFlowTransformLatest dualShadeColumns;
    public final Resources resources;
    public final ChannelFlowTransformLatest splitShadeColumns;

    public QSColumnsRepository(Resources resources, ConfigurationRepository configurationRepository) {
        this.resources = resources;
        ConfigurationRepositoryImpl configurationRepositoryImpl = (ConfigurationRepositoryImpl) configurationRepository;
        this.splitShadeColumns = FlowKt.mapLatest(FlowKt.onStart(configurationRepositoryImpl.onConfigurationChange, new QSColumnsRepository$special$$inlined$emitOnStart$1(2, null)), new QSColumnsRepository$splitShadeColumns$1(this, null));
        Flow flow = configurationRepositoryImpl.onConfigurationChange;
        this.dualShadeColumns = FlowKt.mapLatest(FlowKt.onStart(flow, new QSColumnsRepository$special$$inlined$emitOnStart$2(2, null)), new QSColumnsRepository$dualShadeColumns$1(this, null));
        this.columns = FlowKt.mapLatest(FlowKt.onStart(flow, new QSColumnsRepository$special$$inlined$emitOnStart$3(2, null)), new QSColumnsRepository$columns$1(this, null));
        this.defaultColumns = resources.getInteger(R.integer.quick_settings_infinite_grid_num_columns);
    }
}
