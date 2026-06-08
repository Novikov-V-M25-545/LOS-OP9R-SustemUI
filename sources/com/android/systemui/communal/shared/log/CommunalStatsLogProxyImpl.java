package com.android.systemui.communal.shared.log;

import android.util.StatsEvent;
import android.util.StatsLog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalStatsLogProxyImpl {
    public final void writeCommunalHubWidgetEventReported(String str, int i, int i2, int i3) {
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(908);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeString(str);
        builderNewBuilder.writeInt(i2);
        builderNewBuilder.writeInt(i3);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }
}
