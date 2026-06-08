package com.android.systemui.qs.panels.ui.compose.selection;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ MutableSelectionState f$0;
    public /* synthetic */ TileSpec f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.onTap(this.f$1);
        return Unit.INSTANCE;
    }
}
