package com.android.systemui.communal;

import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.util.wakelock.WakeLock;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DevicePosturingListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DevicePosturingListener f$0;

    public /* synthetic */ DevicePosturingListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DevicePosturingListener devicePosturingListener = this.f$0;
        switch (i) {
            case 0:
                WakeLock.Builder builder = devicePosturingListener.wakeLockBuilder;
                builder.mMaxTimeout = Duration.m2659getInWholeMillisecondsimpl(PosturingInteractor.SLIDING_WINDOW_DURATION) * ((long) 2);
                builder.mTag = "DevicePosturingListener";
                builder.mLevelsAndFlags = 6;
                return builder.build();
            default:
                return devicePosturingListener.command;
        }
    }
}
