package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Describable$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IndentingPrintWriter f$0;
    public /* synthetic */ Describable f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.println(this.f$1.getDescription());
        return Unit.INSTANCE;
    }
}
