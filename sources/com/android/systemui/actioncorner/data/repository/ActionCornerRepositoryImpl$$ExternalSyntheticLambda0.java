package com.android.systemui.actioncorner.data.repository;

import com.android.systemui.actioncorner.data.model.ActionCornerState;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActionCornerRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long duration;
        if (((ActionCornerState) obj) instanceof ActionCornerState.ActiveActionCorner) {
            duration = ActionCornerRepositoryImpl.DEBOUNCE_DELAY;
        } else {
            int i = Duration.$r8$clinit;
            duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
        }
        return Duration.m2656boximpl(duration);
    }
}
