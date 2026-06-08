package com.android.systemui.shared.shadow;

import android.graphics.Canvas;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DoubleShadowTextClock$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DoubleShadowTextClock f$0;
    public /* synthetic */ Canvas f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        super/*android.widget.TextClock*/.onDraw(this.f$1);
        return Unit.INSTANCE;
    }
}
