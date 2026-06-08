package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PaginatedGridLayout$$ExternalSyntheticLambda5 implements Function4 {
    public /* synthetic */ List f$0;
    public /* synthetic */ PaginatedGridLayout f$1;
    public /* synthetic */ ContentScope f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        List list = this.f$0;
        PaginatedGridLayout paginatedGridLayout = this.f$1;
        ContentScope contentScope = this.f$2;
        Function0 function0 = this.f$3;
        int iIntValue = ((Integer) obj2).intValue();
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout.TileGrid.<anonymous>.<anonymous> (PaginatedGridLayout.kt:139)");
        }
        paginatedGridLayout.delegateGridLayout.TileGrid(contentScope, (List) list.get(iIntValue), Modifier.Companion, function0, false, composer, 24960);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
