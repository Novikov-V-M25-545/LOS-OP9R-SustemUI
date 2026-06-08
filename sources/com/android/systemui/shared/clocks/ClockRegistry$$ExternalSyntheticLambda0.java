package com.android.systemui.shared.clocks;

import android.os.Trace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ClockRegistry$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        String str = this.f$1;
        int i = this.f$2;
        if (!ref$BooleanRef.element) {
            Trace.endAsyncSection(str, i);
            ref$BooleanRef.element = true;
        }
        return Unit.INSTANCE;
    }
}
