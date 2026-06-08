package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.R;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TimeRemainingState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TimeRemainingState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long j = ((Duration) this.f$0.durationRemaining$delegate.getValue()).rawValue;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        if (Duration.m2665toLongimpl(j, durationUnit) > -1) {
            if (Duration.m2665toLongimpl(j, durationUnit) < 1) {
                return new Pair(Integer.valueOf(R.string.package_installed_device_owner), null);
            }
            DurationUnit durationUnit2 = DurationUnit.HOURS;
            if (Duration.m2665toLongimpl(j, durationUnit2) < 1) {
                return new Pair(Integer.valueOf(R.string.duration_years_shortest), Long.valueOf(Duration.m2665toLongimpl(j, durationUnit)));
            }
            if (Duration.m2665toLongimpl(j, DurationUnit.DAYS) < 1) {
                return new Pair(Integer.valueOf(R.string.duration_years_medium), Long.valueOf(Duration.m2665toLongimpl(j, durationUnit2)));
            }
        }
        return null;
    }
}
