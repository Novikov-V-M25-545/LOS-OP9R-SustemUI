package com.android.compose.gesture;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NestedDraggableNode$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ NestedDraggableNode f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0 == 1 && this.f$1.draggable.shouldConsumeNestedPreScroll(this.f$2));
    }
}
