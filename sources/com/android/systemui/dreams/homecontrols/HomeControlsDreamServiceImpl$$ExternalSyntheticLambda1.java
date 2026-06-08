package com.android.systemui.dreams.homecontrols;

import com.android.systemui.util.wakelock.WakeLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HomeControlsDreamServiceImpl f$0;

    public /* synthetic */ HomeControlsDreamServiceImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = this.f$0;
        switch (i) {
            case 0:
                homeControlsDreamServiceImpl.endDream(false);
                return Unit.INSTANCE;
            default:
                WakeLock.Builder builder = homeControlsDreamServiceImpl.wakeLockBuilder;
                builder.mMaxTimeout = -1L;
                builder.mTag = "HomeControlsDreamServiceImpl";
                builder.mLevelsAndFlags = 10;
                return builder.build();
        }
    }
}
