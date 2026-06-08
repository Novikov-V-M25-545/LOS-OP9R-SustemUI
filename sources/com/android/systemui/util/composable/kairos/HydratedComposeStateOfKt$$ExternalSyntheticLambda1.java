package com.android.systemui.util.composable.kairos;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HydratedComposeStateOfKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ParcelableSnapshotMutableState f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        this.f$0.setValue(obj2);
        return Unit.INSTANCE;
    }
}
