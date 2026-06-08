package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ InfiniteGridSnapshotViewModel f$1;
    public /* synthetic */ SnapshotStateList f$2;
    public /* synthetic */ MutableSelectionState f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$1;
        SnapshotStateList snapshotStateList = this.f$2;
        MutableSelectionState mutableSelectionState = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous> (EditTile.kt:423)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            Modifier modifierComposed = ComposedModifierKt.composed(companion, new WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1(3));
            EditTileKt$$ExternalSyntheticLambda3 editTileKt$$ExternalSyntheticLambda3 = new EditTileKt$$ExternalSyntheticLambda3();
            editTileKt$$ExternalSyntheticLambda3.f$0 = infiniteGridSnapshotViewModel;
            editTileKt$$ExternalSyntheticLambda3.f$1 = snapshotStateList;
            editTileKt$$ExternalSyntheticLambda3.f$2 = mutableSelectionState;
            VarHandle.storeStoreFence();
            EditTileKt.EditModeTopBar(function0, modifierComposed, ComposableLambdaKt.rememberComposableLambda(-1464478847, true, editTileKt$$ExternalSyntheticLambda3, composer, 54), composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
