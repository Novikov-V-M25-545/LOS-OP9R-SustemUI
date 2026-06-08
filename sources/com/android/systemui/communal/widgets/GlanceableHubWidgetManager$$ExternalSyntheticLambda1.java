package com.android.systemui.communal.widgets;

import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlanceableHubWidgetManager$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ GlanceableHubWidgetManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Map map = (Map) obj2;
                ((IGlanceableHubWidgetManagerService) obj).updateWidgetOrder(CollectionsKt.toIntArray(map.keySet()), CollectionsKt.toIntArray(map.values()));
                break;
            case 1:
                ((IGlanceableHubWidgetManagerService) obj).addWidgetsListener((GlanceableHubWidgetManager$widgets$1$callback$1) obj2);
                break;
            default:
                ((IGlanceableHubWidgetManagerService) obj).removeWidgetsListener((GlanceableHubWidgetManager$widgets$1$callback$1) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
