package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f$0.element ? Float.valueOf(1.0f) : Float.valueOf(MathUtils.lerp(this.f$1.element, 0.0f, ((Float) obj).floatValue()));
    }
}
