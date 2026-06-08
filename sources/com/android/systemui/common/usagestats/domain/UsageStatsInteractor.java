package com.android.systemui.common.usagestats.domain;

import com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.time.SystemClock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UsageStatsInteractor {
    public final UsageStatsRepositoryImpl repository;
    public final SystemClock systemClock;
    public final UserTracker userTracker;

    public UsageStatsInteractor(UserTracker userTracker, UsageStatsRepositoryImpl usageStatsRepositoryImpl, SystemClock systemClock) {
        this.userTracker = userTracker;
        this.repository = usageStatsRepositoryImpl;
        this.systemClock = systemClock;
    }
}
