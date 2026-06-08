package com.android.systemui.grid.ui.compose;

import androidx.compose.ui.semantics.CollectionItemInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SpannedGridsKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CollectionItemInfo collectionItemInfo = new CollectionItemInfo(this.f$1, 0);
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.CollectionItemInfo;
        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[23];
        ((SemanticsConfiguration) obj).set(semanticsPropertyKey, collectionItemInfo);
        return Unit.INSTANCE;
    }
}
