package com.android.systemui.controls;

import android.content.Context;
import com.android.systemui.Prefs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TooltipManager$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ TooltipManager f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Prefs.putInt(this.f$0, "ControlsStructureSwipeTooltipCount", ((Integer) obj).intValue());
        return Unit.INSTANCE;
    }
}
