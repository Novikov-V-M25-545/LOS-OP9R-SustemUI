package com.android.compose.animation;

import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableControllerKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ExpandableControllerImpl f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        MutableState mutableState = this.f$1;
        ExpandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1 expandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1 = new ExpandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1();
        expandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1.$controller$inlined = expandableControllerImpl;
        expandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1.$isComposed$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return expandableControllerKt$rememberExpandableController_T042LqI$lambda$8$lambda$7$$inlined$onDispose$1;
    }
}
