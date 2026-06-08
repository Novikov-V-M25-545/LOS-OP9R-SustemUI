package com.android.systemui.accessibility.data.repository;

import android.os.Handler;
import android.view.accessibility.AccessibilityManager;
import java.util.concurrent.Executor;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityRepositoryImpl implements AccessibilityRepository {
    public Executor bgExecutor;
    public Handler bgHandler;
    public Flow isEnabled;
    public ReadonlyStateFlow isEnabledFiltered;
    public Flow isTouchExplorationEnabled;
    public AccessibilityManager manager;

    /* JADX INFO: renamed from: getRecommendedTimeout-UqaQ4Hc, reason: not valid java name */
    public final long m930getRecommendedTimeoutUqaQ4Hc(int i, long j) {
        int i2 = Duration.$r8$clinit;
        return DurationKt.toDuration(this.manager.getRecommendedTimeoutMillis((int) Duration.m2659getInWholeMillisecondsimpl(j), i), DurationUnit.MILLISECONDS);
    }
}
