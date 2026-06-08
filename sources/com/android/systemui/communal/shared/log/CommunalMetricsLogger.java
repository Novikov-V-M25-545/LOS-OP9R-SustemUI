package com.android.systemui.communal.shared.log;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalMetricsLogger {
    public final List loggablePrefixes;
    public final CommunalStatsLogProxyImpl statsLogProxy;

    public CommunalMetricsLogger(List list, CommunalStatsLogProxyImpl communalStatsLogProxyImpl) {
        this.loggablePrefixes = list;
        this.statsLogProxy = communalStatsLogProxyImpl;
    }

    public final boolean isLoggable(String str) {
        List list = this.loggablePrefixes;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
