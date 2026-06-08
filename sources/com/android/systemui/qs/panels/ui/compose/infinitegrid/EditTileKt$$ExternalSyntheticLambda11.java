package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.StateListIterator;
import com.android.systemui.qs.panels.shared.model.TileRowKt;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
import com.android.systemui.qs.panels.ui.model.TileGridCellKt$$ExternalSyntheticLambda0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ MutableState f$2;

    public /* synthetic */ EditTileKt$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Function1 function1 = this.f$0;
                MutableSelectionState mutableSelectionState = (MutableSelectionState) this.f$1;
                function1.invoke(new EditAction.SetTiles(((EditTileListState) this.f$2.getValue()).tileSpecs()));
                mutableSelectionState.setSelection((TileSpec) obj);
                return unit;
            default:
                MutableState mutableState = this.f$2;
                EditTileListState editTileListState = (EditTileListState) this.f$1;
                Function1 function12 = this.f$0;
                ResizingState.ResizeOperation resizeOperation = (ResizingState.ResizeOperation) obj;
                if (resizeOperation instanceof ResizingState.ResizeOperation.TemporaryResizeOperation) {
                    EditTileListState editTileListState2 = (EditTileListState) mutableState.getValue();
                    TileSpec tileSpec = resizeOperation.spec;
                    boolean z = resizeOperation.toIcon;
                    SnapshotStateList snapshotStateList = editTileListState2._tiles;
                    int iIndexOf = editTileListState2.indexOf(tileSpec);
                    if (iIndexOf != -1) {
                        TileGridCell tileGridCell = (TileGridCell) snapshotStateList.get(iIndexOf);
                        if (tileGridCell.isIcon() != z) {
                            snapshotStateList.set(iIndexOf, new TileGridCell(tileGridCell.tile, tileGridCell.row, z ? 1 : editTileListState2.largeTilesSpan, tileGridCell.span, tileGridCell.column));
                            int row = ((GridCell) snapshotStateList.get(iIndexOf)).getRow();
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ListIterator listIterator = snapshotStateList.listIterator();
                            while (true) {
                                StateListIterator stateListIterator = (StateListIterator) listIterator;
                                if (stateListIterator.hasNext()) {
                                    Object next = stateListIterator.next();
                                    if (((GridCell) next).getRow() < row) {
                                        arrayList.add(next);
                                    } else {
                                        arrayList2.add(next);
                                    }
                                } else {
                                    Pair pair = new Pair(arrayList, arrayList2);
                                    List list = (List) pair.component1();
                                    List list2 = (List) pair.component2();
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj2 : list2) {
                                        if (obj2 instanceof TileGridCell) {
                                            arrayList3.add(obj2);
                                        }
                                    }
                                    int i2 = editTileListState2.columns;
                                    SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1 sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1SplitInRowsSequence = TileRowKt.splitInRowsSequence(i2, arrayList3);
                                    TileGridCellKt$$ExternalSyntheticLambda0 tileGridCellKt$$ExternalSyntheticLambda0 = new TileGridCellKt$$ExternalSyntheticLambda0();
                                    tileGridCellKt$$ExternalSyntheticLambda0.f$0 = row;
                                    tileGridCellKt$$ExternalSyntheticLambda0.f$1 = i2;
                                    VarHandle.storeStoreFence();
                                    List list3 = SequencesKt.toList(SequencesKt.flatMapIndexedIterable(sequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1SplitInRowsSequence, tileGridCellKt$$ExternalSyntheticLambda0));
                                    snapshotStateList.clear();
                                    snapshotStateList.addAll(list);
                                    snapshotStateList.addAll(list3);
                                }
                            }
                        }
                    }
                } else {
                    if (!(resizeOperation instanceof ResizingState.ResizeOperation.FinalResizeOperation)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ResizingState.ResizeOperation.FinalResizeOperation finalResizeOperation = (ResizingState.ResizeOperation.FinalResizeOperation) resizeOperation;
                    TileSpec tileSpec2 = finalResizeOperation.spec;
                    boolean z2 = !editTileListState.largeTilesSpecs.contains(tileSpec2);
                    boolean z3 = finalResizeOperation.toIcon;
                    if (z2 != z3) {
                        EditAction.ResizeTile resizeTile = new EditAction.ResizeTile();
                        resizeTile.tileSpec = tileSpec2;
                        resizeTile.toIcon = z3;
                        VarHandle.storeStoreFence();
                        function12.invoke(resizeTile);
                    }
                }
                return unit;
        }
    }
}
