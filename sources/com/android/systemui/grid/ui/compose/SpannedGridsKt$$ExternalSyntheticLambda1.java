package com.android.systemui.grid.ui.compose;

import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SpannedGridsKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CollectionInfo collectionInfo = new CollectionInfo(this.f$0.size(), 1);
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.CollectionInfo;
        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[22];
        ((SemanticsConfiguration) obj).set(semanticsPropertyKey, collectionInfo);
        return Unit.INSTANCE;
    }
}
