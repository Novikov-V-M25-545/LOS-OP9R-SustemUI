package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.material3.TooltipScopeImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                EditModeButtonKt$EditModeButton$lambda$16$lambda$11$lambda$6$lambda$5$$inlined$onDispose$1 editModeButtonKt$EditModeButton$lambda$16$lambda$11$lambda$6$lambda$5$$inlined$onDispose$1 = new EditModeButtonKt$EditModeButton$lambda$16$lambda$11$lambda$6$lambda$5$$inlined$onDispose$1();
                editModeButtonKt$EditModeButton$lambda$16$lambda$11$lambda$6$lambda$5$$inlined$onDispose$1.$receiver$inlined = (EditModeButtonViewModel) obj2;
                VarHandle.storeStoreFence();
                return editModeButtonKt$EditModeButton$lambda$16$lambda$11$lambda$6$lambda$5$$inlined$onDispose$1;
            case 1:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
            default:
                return (LayoutCoordinates) ((TooltipScopeImpl) obj2).getAnchorBounds.invoke();
        }
    }
}
