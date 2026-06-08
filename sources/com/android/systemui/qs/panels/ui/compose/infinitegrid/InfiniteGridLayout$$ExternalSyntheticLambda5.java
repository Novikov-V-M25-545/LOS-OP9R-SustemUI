package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ InfiniteGridSnapshotViewModel f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ EditTileListState f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ QSResetDialogDelegate f$4;
    public /* synthetic */ InfiniteGridLayout f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ ParcelableSnapshotMutableState f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$0;
        Function2 function2 = this.f$1;
        EditTileListState editTileListState = this.f$2;
        Function1 function1 = this.f$3;
        QSResetDialogDelegate qSResetDialogDelegate = this.f$4;
        InfiniteGridLayout infiniteGridLayout = this.f$5;
        Function1 function12 = this.f$6;
        MutableState mutableState = this.f$7;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.f$8;
        EditAction editAction = (EditAction) obj;
        EditAction.ResetGrid resetGrid = EditAction.ResetGrid.INSTANCE;
        if (!Intrinsics.areEqual(editAction, resetGrid)) {
            List list = (List) mutableState.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EditTileViewModel) it.next()).tileSpec);
            }
            Set set = (Set) parcelableSnapshotMutableState.getValue();
            infiniteGridSnapshotViewModel.getClass();
            SnapshotStateList snapshotStateList = infiniteGridSnapshotViewModel.snapshots;
            InfiniteGridSnapshotViewModel.InfiniteGridSnapshot infiniteGridSnapshot = new InfiniteGridSnapshotViewModel.InfiniteGridSnapshot();
            infiniteGridSnapshot.tiles = arrayList;
            infiniteGridSnapshot.largeTiles = set;
            VarHandle.storeStoreFence();
            if (!infiniteGridSnapshot.equals(CollectionsKt.lastOrNull(snapshotStateList))) {
                snapshotStateList.add(infiniteGridSnapshot);
            }
            while (snapshotStateList.size() > 10) {
                if (!snapshotStateList.isEmpty()) {
                    snapshotStateList.remove(0);
                }
            }
        }
        if (editAction instanceof EditAction.AddTile) {
            function2.invoke(((EditAction.AddTile) editAction).tileSpec, Integer.valueOf(((ArrayList) editTileListState.tileSpecs()).size()));
        } else if (editAction instanceof EditAction.InsertTile) {
            EditAction.InsertTile insertTile = (EditAction.InsertTile) editAction;
            function2.invoke(insertTile.tileSpec, Integer.valueOf(insertTile.position));
        } else if (editAction instanceof EditAction.RemoveTile) {
            function1.invoke(((EditAction.RemoveTile) editAction).tileSpec);
        } else if (Intrinsics.areEqual(editAction, resetGrid)) {
            if (qSResetDialogDelegate.currentDialog == null) {
                qSResetDialogDelegate.createDialog();
            }
            ComponentSystemUIDialog componentSystemUIDialog = qSResetDialogDelegate.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.show();
            }
        } else if (editAction instanceof EditAction.ResizeTile) {
            EditAction.ResizeTile resizeTile = (EditAction.ResizeTile) editAction;
            infiniteGridLayout.iconTilesViewModel.resize(resizeTile.tileSpec, resizeTile.toIcon);
        } else {
            if (!(editAction instanceof EditAction.SetTiles)) {
                throw new NoWhenBranchMatchedException();
            }
            function12.invoke(((EditAction.SetTiles) editAction).tileSpecs);
        }
        return Unit.INSTANCE;
    }
}
