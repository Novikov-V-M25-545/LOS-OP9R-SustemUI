package com.android.systemui.shared.clocks;

import android.graphics.Typeface;
import android.icu.util.Calendar;
import com.android.systemui.customization.clocks.TimeKeeperImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultClockProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Typeface.create("google-sans-flex-clock", 0);
            default:
                Calendar calendar = Calendar.getInstance();
                TimeKeeperImpl timeKeeperImpl = new TimeKeeperImpl();
                timeKeeperImpl.cal = calendar;
                timeKeeperImpl.callbacks = new ArrayList();
                VarHandle.storeStoreFence();
                return timeKeeperImpl;
        }
    }
}
