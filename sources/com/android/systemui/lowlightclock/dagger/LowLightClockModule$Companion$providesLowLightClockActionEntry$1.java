package com.android.systemui.lowlightclock.dagger;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightClockModule$Companion$providesLowLightClockActionEntry$1 implements Provider {
    public /* synthetic */ Provider $lowLightClock;

    @Override // javax.inject.Provider
    public final Object get() {
        return (ExclusiveActivatable) this.$lowLightClock.get();
    }
}
