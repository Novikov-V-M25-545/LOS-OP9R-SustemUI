package com.android.systemui.brightness.shared.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LinearBrightnessKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TableLogBuffer f$0;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((TableLogBufferImpl) this.f$0).logChange("linear", this.f$2, (String) null, true);
        return null;
    }
}
