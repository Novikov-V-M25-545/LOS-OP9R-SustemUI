package com.android.systemui.statusbar.connectivity;

import android.os.SimpleClock;
import android.os.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.time.ZoneOffset;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiPickerTrackerFactory$clock$1 extends SimpleClock {
    public final /* synthetic */ WifiPickerTrackerFactory this$0;

    /* JADX WARN: Illegal instructions before constructor call */
    public WifiPickerTrackerFactory$clock$1(WifiPickerTrackerFactory wifiPickerTrackerFactory) {
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        this.this$0 = wifiPickerTrackerFactory;
        super(zoneOffset);
    }

    public final long millis() {
        ((SystemClockImpl) this.this$0.systemClock).getClass();
        return SystemClock.elapsedRealtime();
    }
}
