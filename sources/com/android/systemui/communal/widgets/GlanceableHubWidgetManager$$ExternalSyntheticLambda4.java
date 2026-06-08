package com.android.systemui.communal.widgets;

import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Map f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        Map map = this.f$2;
        ((IGlanceableHubWidgetManagerService) obj).resizeWidget(i, i2, CollectionsKt.toIntArray(map.keySet()), CollectionsKt.toIntArray(map.values()));
        return Unit.INSTANCE;
    }
}
