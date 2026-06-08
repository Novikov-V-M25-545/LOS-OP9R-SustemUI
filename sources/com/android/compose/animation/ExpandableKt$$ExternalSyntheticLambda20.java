package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ ViewGroupOverlay f$2;
    public /* synthetic */ ExpandableControllerImpl f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ View f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Density f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ExpandableKt.m820AnimatedContentInOverlayCISuavA(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
