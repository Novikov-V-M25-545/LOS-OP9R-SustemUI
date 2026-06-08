package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ InfiniteGridSnapshotViewModel f$0;
    public /* synthetic */ SnapshotStateList f$1;
    public /* synthetic */ MutableSelectionState f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$0;
        SnapshotStateList snapshotStateList = this.f$1;
        MutableSelectionState mutableSelectionState = this.f$2;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid.<anonymous>.<anonymous> (EditTile.kt:424)");
            }
            boolean zBooleanValue = ((Boolean) infiniteGridSnapshotViewModel.canUndo$delegate.getValue()).booleanValue();
            EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            EditTileKt$$ExternalSyntheticLambda8 editTileKt$$ExternalSyntheticLambda8 = new EditTileKt$$ExternalSyntheticLambda8(0);
            editTileKt$$ExternalSyntheticLambda8.f$0 = infiniteGridSnapshotViewModel;
            editTileKt$$ExternalSyntheticLambda8.f$1 = mutableSelectionState;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(rowScope, zBooleanValue, (Modifier) null, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(232602201, true, editTileKt$$ExternalSyntheticLambda8, composer, 54), composer, (iIntValue & 14) | 1600512, 18);
            if (snapshotStateList.size() == 1) {
                composer.startReplaceGroup(-10544657);
                if (CollectionsKt.single((List) snapshotStateList) != null) {
                    throw new ClassCastException();
                }
                EditTileKt.SingleTopBarAction(null, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (snapshotStateList.size() > 1) {
                    composer.startReplaceGroup(-10429802);
                    EditTileKt.TopBarActionOverflow(snapshotStateList, null, composer, 0);
                } else {
                    composer.startReplaceGroup(-30284031);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
