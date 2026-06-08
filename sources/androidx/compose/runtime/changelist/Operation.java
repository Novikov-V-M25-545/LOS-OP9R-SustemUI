package androidx.compose.runtime.changelist;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.OffsetApplier;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotTableKt;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.internal.PausedCompositionRemembers;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Operation {
    public final int ints;
    public final int objects;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AdvanceSlotsBy extends Operation {
        public static final AdvanceSlotsBy INSTANCE = new AdvanceSlotsBy(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            slotWriter.advanceBy(opIterator.getInt(0));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppendValue extends Operation {
        public static final AppendValue INSTANCE = new AppendValue(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            Anchor anchor = (Anchor) opIterator.m328getObject31yXWZQ(0);
            Object objM328getObject31yXWZQ = opIterator.m328getObject31yXWZQ(1);
            if (objM328getObject31yXWZQ instanceof RememberObserverHolder) {
                RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) objM328getObject31yXWZQ;
                rememberEventDispatcher.currentRememberingList.add(rememberObserverHolder);
                rememberEventDispatcher.rememberSet.add(rememberObserverHolder);
            }
            if (slotWriter.insertCount != 0) {
                ComposerKt.composeImmediateRuntimeError("Can only append a slot if not current inserting");
            }
            int i = slotWriter.currentSlot;
            int i2 = slotWriter.currentSlotEnd;
            int iAnchorIndex = slotWriter.anchorIndex(anchor);
            int iDataIndex = slotWriter.dataIndex(slotWriter.groupIndexToAddress(iAnchorIndex + 1), slotWriter.groups);
            slotWriter.currentSlot = iDataIndex;
            slotWriter.currentSlotEnd = iDataIndex;
            slotWriter.insertSlots(1, iAnchorIndex);
            if (i >= iDataIndex) {
                i++;
                i2++;
            }
            slotWriter.slots[iDataIndex] = objM328getObject31yXWZQ;
            slotWriter.currentSlot = i;
            slotWriter.currentSlotEnd = i2;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ApplyChangeList extends Operation {
        public static final ApplyChangeList INSTANCE = new ApplyChangeList(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            OperationKt$withCurrentStackTrace$1 operationKt$withCurrentStackTrace$1;
            IntRef intRef = (IntRef) opIterator.m328getObject31yXWZQ(1);
            int i = intRef != null ? intRef.element : 0;
            ChangeList changeList = (ChangeList) opIterator.m328getObject31yXWZQ(0);
            if (i > 0) {
                OffsetApplier offsetApplier = new OffsetApplier();
                offsetApplier.applier = applier;
                offsetApplier.offset = i;
                VarHandle.storeStoreFence();
                applier = offsetApplier;
            }
            if (operationErrorContext != null) {
                operationKt$withCurrentStackTrace$1 = new OperationKt$withCurrentStackTrace$1();
                operationKt$withCurrentStackTrace$1.$parent = operationErrorContext;
                operationKt$withCurrentStackTrace$1.$slots = slotWriter;
                VarHandle.storeStoreFence();
            } else {
                operationKt$withCurrentStackTrace$1 = null;
            }
            changeList.executeAndFlushAllPendingChanges(applier, slotWriter, rememberEventDispatcher, operationKt$withCurrentStackTrace$1);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CopyNodesToNewAnchorLocation extends Operation {
        public static final CopyNodesToNewAnchorLocation INSTANCE = new CopyNodesToNewAnchorLocation(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            int i = ((IntRef) opIterator.m328getObject31yXWZQ(0)).element;
            List list = (List) opIterator.m328getObject31yXWZQ(1);
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = list.get(i2);
                int i3 = i + i2;
                applier.insertBottomUp(i3, obj);
                applier.insertTopDown(i3, obj);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CopySlotTableToAnchorLocation extends Operation {
        public static final CopySlotTableToAnchorLocation INSTANCE = new CopySlotTableToAnchorLocation(0, 4, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) opIterator.m328getObject31yXWZQ(2);
            MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) opIterator.m328getObject31yXWZQ(3);
            CompositionContext compositionContext = (CompositionContext) opIterator.m328getObject31yXWZQ(1);
            MovableContentState movableContentStateMovableContentStateResolve$runtime = (MovableContentState) opIterator.m328getObject31yXWZQ(0);
            if (movableContentStateMovableContentStateResolve$runtime == null && (movableContentStateMovableContentStateResolve$runtime = compositionContext.movableContentStateResolve$runtime(movableContentStateReference)) == null) {
                ComposerKt.composeRuntimeError("Could not resolve state for movable content");
                throw new KotlinNothingValueException();
            }
            SlotTable slotTable = movableContentStateMovableContentStateResolve$runtime.slotTable;
            if (slotWriter.insertCount > 0 || slotWriter.groupSize(slotWriter.currentGroup + 1) != 1) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            int i = slotWriter.currentGroup;
            int i2 = slotWriter.currentSlot;
            int i3 = slotWriter.currentSlotEnd;
            slotWriter.advanceBy(1);
            slotWriter.startGroup();
            slotWriter.beginInsert();
            SlotWriter slotWriterOpenWriter = slotTable.openWriter();
            try {
                List listMoveGroup = SlotWriter.Companion.moveGroup(slotWriterOpenWriter, 2, slotWriter, false, true, true);
                slotWriterOpenWriter.close(true);
                slotWriter.endInsert();
                slotWriter.endGroup();
                slotWriter.currentGroup = i;
                slotWriter.currentSlot = i2;
                slotWriter.currentSlotEnd = i3;
                RecomposeScopeImpl.Companion.adoptAnchoredScopes$runtime(slotWriter, listMoveGroup, movableContentStateReference2.composition);
            } catch (Throwable th) {
                slotWriterOpenWriter.close(false);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeactivateCurrentGroup extends Operation {
        public static final DeactivateCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new DeactivateCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
            int i = slotWriter.currentGroup;
            ComposerKt$$ExternalSyntheticLambda2 composerKt$$ExternalSyntheticLambda2 = new ComposerKt$$ExternalSyntheticLambda2();
            composerKt$$ExternalSyntheticLambda2.f$0 = rememberEventDispatcher;
            composerKt$$ExternalSyntheticLambda2.f$1 = slotWriter;
            VarHandle.storeStoreFence();
            slotWriter.forAllDataInRememberOrder(i, composerKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DetermineMovableContentNodeIndex extends Operation {
        public static final DetermineMovableContentNodeIndex INSTANCE = new DetermineMovableContentNodeIndex(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            int i;
            IntRef intRef = (IntRef) opIterator.m328getObject31yXWZQ(0);
            int iAnchorIndex = slotWriter.anchorIndex((Anchor) opIterator.m328getObject31yXWZQ(1));
            if (slotWriter.currentGroup >= iAnchorIndex) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            OperationKt.positionToParentOf(slotWriter, applier, iAnchorIndex);
            int i2 = slotWriter.currentGroup;
            int iParent = slotWriter.parent;
            while (iParent >= 0 && !slotWriter.isNode(iParent)) {
                iParent = slotWriter.parent(iParent, slotWriter.groups);
            }
            int iGroupSize = iParent + 1;
            int iSkipGroup = 0;
            while (iGroupSize < i2) {
                if (slotWriter.indexInGroup(i2, iGroupSize)) {
                    if (slotWriter.isNode(iGroupSize)) {
                        iSkipGroup = 0;
                    }
                    iGroupSize++;
                } else {
                    iSkipGroup += slotWriter.isNode(iGroupSize) ? 1 : slotWriter.nodeCount(iGroupSize);
                    iGroupSize += slotWriter.groupSize(iGroupSize);
                }
            }
            while (true) {
                i = slotWriter.currentGroup;
                if (i >= iAnchorIndex) {
                    break;
                }
                if (slotWriter.indexInGroup(iAnchorIndex, i)) {
                    int i3 = slotWriter.currentGroup;
                    if (i3 < slotWriter.currentGroupEnd && (slotWriter.groups[(slotWriter.groupIndexToAddress(i3) * 5) + 1] & 1073741824) != 0) {
                        applier.down(slotWriter.node(slotWriter.currentGroup));
                        iSkipGroup = 0;
                    }
                    slotWriter.startGroup();
                } else {
                    iSkipGroup += slotWriter.skipGroup();
                }
            }
            if (i != iAnchorIndex) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            intRef.element = iSkipGroup;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Downs extends Operation {
        public static final Downs INSTANCE;

        static {
            int i = 1;
            INSTANCE = new Downs(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            for (Object obj : (Object[]) opIterator.m328getObject31yXWZQ(0)) {
                applier.down(obj);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EndCompositionScope extends Operation {
        public static final EndCompositionScope INSTANCE = new EndCompositionScope(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            ((Function1) opIterator.m328getObject31yXWZQ(0)).invoke((Composition) opIterator.m328getObject31yXWZQ(1));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EndCurrentGroup extends Operation {
        public static final EndCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EndCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            slotWriter.endGroup();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EndMovableContentPlacement extends Operation {
        public static final EndMovableContentPlacement INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EndMovableContentPlacement(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            OperationKt.positionToParentOf(slotWriter, applier, 0);
            slotWriter.endGroup();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EndResumingScope extends Operation {
        public static final EndResumingScope INSTANCE;

        static {
            int i = 1;
            INSTANCE = new EndResumingScope(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            MutableVector mutableVector;
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) opIterator.m328getObject31yXWZQ(0);
            MutableScatterMap mutableScatterMap = rememberEventDispatcher.pausedPlaceholders;
            if (mutableScatterMap == null || ((PausedCompositionRemembers) mutableScatterMap.get(recomposeScopeImpl)) == null) {
                return;
            }
            ArrayList arrayList = rememberEventDispatcher.nestedRemembersLists;
            if (arrayList != null && (mutableVector = (MutableVector) arrayList.remove(arrayList.size() - 1)) != null) {
                rememberEventDispatcher.currentRememberingList = mutableVector;
            }
            mutableScatterMap.remove(recomposeScopeImpl);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EnsureGroupStarted extends Operation {
        public static final EnsureGroupStarted INSTANCE;

        static {
            int i = 1;
            INSTANCE = new EnsureGroupStarted(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            Anchor anchor = (Anchor) opIterator.m328getObject31yXWZQ(0);
            anchor.getClass();
            slotWriter.ensureStarted(slotWriter.anchorIndex(anchor));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EnsureRootGroupStarted extends Operation {
        public static final EnsureRootGroupStarted INSTANCE;

        static {
            int i = 0;
            INSTANCE = new EnsureRootGroupStarted(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            slotWriter.ensureStarted(0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InsertSlots extends Operation {
        public static final InsertSlots INSTANCE = new InsertSlots(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            SlotTable slotTable = (SlotTable) opIterator.m328getObject31yXWZQ(1);
            Anchor anchor = (Anchor) opIterator.m328getObject31yXWZQ(0);
            slotWriter.beginInsert();
            anchor.getClass();
            slotWriter.moveFrom(slotTable, slotTable.anchorIndex(anchor));
            slotWriter.endInsert();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InsertSlotsWithFixups extends Operation {
        public static final InsertSlotsWithFixups INSTANCE = new InsertSlotsWithFixups(0, 3, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            OperationKt$withCurrentStackTrace$1 operationKt$withCurrentStackTrace$1;
            SlotTable slotTable = (SlotTable) opIterator.m328getObject31yXWZQ(1);
            Anchor anchor = (Anchor) opIterator.m328getObject31yXWZQ(0);
            FixupList fixupList = (FixupList) opIterator.m328getObject31yXWZQ(2);
            SlotWriter slotWriterOpenWriter = slotTable.openWriter();
            if (operationErrorContext != null) {
                try {
                    operationKt$withCurrentStackTrace$1 = new OperationKt$withCurrentStackTrace$1();
                    operationKt$withCurrentStackTrace$1.$parent = operationErrorContext;
                    operationKt$withCurrentStackTrace$1.$slots = slotWriter;
                    VarHandle.storeStoreFence();
                } catch (Throwable th) {
                    slotWriterOpenWriter.close(false);
                    throw th;
                }
            } else {
                operationKt$withCurrentStackTrace$1 = null;
            }
            if (!fixupList.pendingOperations.isEmpty()) {
                ComposerKt.composeImmediateRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
            }
            fixupList.operations.executeAndFlushAllPendingOperations(applier, slotWriterOpenWriter, rememberEventDispatcher, operationKt$withCurrentStackTrace$1);
            slotWriterOpenWriter.close(true);
            slotWriter.beginInsert();
            anchor.getClass();
            slotWriter.moveFrom(slotTable, slotTable.anchorIndex(anchor));
            slotWriter.endInsert();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MoveCurrentGroup extends Operation {
        public static final MoveCurrentGroup INSTANCE = new MoveCurrentGroup(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            Anchor anchor;
            int iAnchorIndex;
            int i = opIterator.getInt(0);
            if (slotWriter.insertCount != 0) {
                ComposerKt.composeImmediateRuntimeError("Cannot move a group while inserting");
            }
            if (i < 0) {
                ComposerKt.composeImmediateRuntimeError("Parameter offset is out of bounds");
            }
            if (i == 0) {
                return;
            }
            int i2 = slotWriter.currentGroup;
            int i3 = slotWriter.parent;
            int i4 = slotWriter.currentGroupEnd;
            int iAccess$groupSize = i2;
            while (i > 0) {
                iAccess$groupSize += SlotTableKt.access$groupSize(slotWriter.groupIndexToAddress(iAccess$groupSize), slotWriter.groups);
                if (iAccess$groupSize > i4) {
                    ComposerKt.composeImmediateRuntimeError("Parameter offset is out of bounds");
                }
                i--;
            }
            int iAccess$groupSize2 = SlotTableKt.access$groupSize(slotWriter.groupIndexToAddress(iAccess$groupSize), slotWriter.groups);
            int iDataIndex = slotWriter.dataIndex(slotWriter.groupIndexToAddress(slotWriter.currentGroup), slotWriter.groups);
            int iDataIndex2 = slotWriter.dataIndex(slotWriter.groupIndexToAddress(iAccess$groupSize), slotWriter.groups);
            int i5 = iAccess$groupSize + iAccess$groupSize2;
            int iDataIndex3 = slotWriter.dataIndex(slotWriter.groupIndexToAddress(i5), slotWriter.groups);
            int i6 = iDataIndex3 - iDataIndex2;
            slotWriter.insertSlots(i6, Math.max(slotWriter.currentGroup - 1, 0));
            slotWriter.insertGroups(iAccess$groupSize2);
            int[] iArr = slotWriter.groups;
            int iGroupIndexToAddress = slotWriter.groupIndexToAddress(i5) * 5;
            ArraysKt.copyInto(slotWriter.groupIndexToAddress(i2) * 5, iGroupIndexToAddress, (iAccess$groupSize2 * 5) + iGroupIndexToAddress, iArr, iArr);
            if (i6 > 0) {
                Object[] objArr = slotWriter.slots;
                int iDataIndexToDataAddress = slotWriter.dataIndexToDataAddress(iDataIndex2 + i6);
                System.arraycopy(objArr, iDataIndexToDataAddress, objArr, iDataIndex, slotWriter.dataIndexToDataAddress(iDataIndex3 + i6) - iDataIndexToDataAddress);
            }
            int i7 = iDataIndex2 + i6;
            int i8 = i7 - iDataIndex;
            int i9 = slotWriter.slotsGapStart;
            int i10 = slotWriter.slotsGapLen;
            int length = slotWriter.slots.length;
            int i11 = slotWriter.slotsGapOwner;
            int i12 = i2 + iAccess$groupSize2;
            int i13 = i2;
            while (i13 < i12) {
                int iGroupIndexToAddress2 = slotWriter.groupIndexToAddress(i13);
                int i14 = i8;
                int[] iArr2 = iArr;
                iArr2[(iGroupIndexToAddress2 * 5) + 4] = SlotWriter.dataIndexToDataAnchor(SlotWriter.dataIndexToDataAnchor(slotWriter.dataIndex(iGroupIndexToAddress2, iArr) - i14, i11 < iGroupIndexToAddress2 ? 0 : i9, i10, length), slotWriter.slotsGapStart, slotWriter.slotsGapLen, slotWriter.slots.length);
                i13++;
                i8 = i14;
                iArr = iArr2;
                i9 = i9;
            }
            int i15 = i5 + iAccess$groupSize2;
            int size$runtime = slotWriter.getSize$runtime();
            int iAccess$locationOf = SlotTableKt.access$locationOf(slotWriter.anchors, i5, size$runtime);
            ArrayList arrayList = new ArrayList();
            if (iAccess$locationOf >= 0) {
                while (iAccess$locationOf < slotWriter.anchors.size() && (iAnchorIndex = slotWriter.anchorIndex((anchor = (Anchor) slotWriter.anchors.get(iAccess$locationOf)))) >= i5 && iAnchorIndex < i15) {
                    arrayList.add(anchor);
                }
            }
            int i16 = i2 - i5;
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Anchor anchor2 = (Anchor) arrayList.get(i17);
                int iAnchorIndex2 = slotWriter.anchorIndex(anchor2) + i16;
                if (iAnchorIndex2 >= slotWriter.groupGapStart) {
                    anchor2.location = -(size$runtime - iAnchorIndex2);
                } else {
                    anchor2.location = iAnchorIndex2;
                }
                slotWriter.anchors.add(SlotTableKt.access$locationOf(slotWriter.anchors, iAnchorIndex2, size$runtime), anchor2);
            }
            if (slotWriter.removeGroups(i5, iAccess$groupSize2)) {
                ComposerKt.composeImmediateRuntimeError("Unexpectedly removed anchors");
            }
            slotWriter.fixParentAnchorsFor(i3, slotWriter.currentGroupEnd, i2);
            if (i6 > 0) {
                slotWriter.removeSlots(i7, i6, i5 - 1);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MoveNode extends Operation {
        public static final MoveNode INSTANCE = new MoveNode(3, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            applier.move(opIterator.getInt(0), opIterator.getInt(1), opIterator.getInt(2));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReleaseMovableGroupAtCurrent extends Operation {
        public static final ReleaseMovableGroupAtCurrent INSTANCE = new ReleaseMovableGroupAtCurrent(0, 3, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            CompositionImpl compositionImpl = (CompositionImpl) opIterator.m328getObject31yXWZQ(0);
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) opIterator.m328getObject31yXWZQ(2);
            ((CompositionContext) opIterator.m328getObject31yXWZQ(1)).movableContentStateReleased$runtime(movableContentStateReference, ComposerKt.extractMovableContentAtCurrent(compositionImpl, movableContentStateReference, slotWriter, null), applier);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Remember extends Operation {
        public static final Remember INSTANCE;

        static {
            int i = 1;
            INSTANCE = new Remember(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) opIterator.m328getObject31yXWZQ(0);
            rememberEventDispatcher.currentRememberingList.add(rememberObserverHolder);
            rememberEventDispatcher.rememberSet.add(rememberObserverHolder);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RememberPausingScope extends Operation {
        public static final RememberPausingScope INSTANCE;

        static {
            int i = 1;
            INSTANCE = new RememberPausingScope(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) opIterator.m328getObject31yXWZQ(0);
            Set set = rememberEventDispatcher.abandoning;
            if (set == null) {
                return;
            }
            PausedCompositionRemembers pausedCompositionRemembers = new PausedCompositionRemembers();
            pausedCompositionRemembers.abandoning = set;
            pausedCompositionRemembers.pausedRemembers = new MutableVector(0, new RememberObserverHolder[16]);
            VarHandle.storeStoreFence();
            MutableScatterMap mutableScatterMap = rememberEventDispatcher.pausedPlaceholders;
            if (mutableScatterMap == null) {
                long[] jArr = ScatterMapKt.EmptyGroup;
                mutableScatterMap = new MutableScatterMap();
                rememberEventDispatcher.pausedPlaceholders = mutableScatterMap;
            }
            mutableScatterMap.set(recomposeScopeImpl, pausedCompositionRemembers);
            rememberEventDispatcher.currentRememberingList.add(new RememberObserverHolder(pausedCompositionRemembers, null));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoveCurrentGroup extends Operation {
        public static final RemoveCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new RemoveCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            ComposerKt.removeCurrentGroup(slotWriter, rememberEventDispatcher);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoveNode extends Operation {
        public static final RemoveNode INSTANCE;

        static {
            int i = 2;
            INSTANCE = new RemoveNode(i, 0, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            applier.remove(opIterator.getInt(0), opIterator.getInt(1));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResetSlots extends Operation {
        public static final ResetSlots INSTANCE;

        static {
            int i = 0;
            INSTANCE = new ResetSlots(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            if (slotWriter.insertCount != 0) {
                ComposerKt.composeImmediateRuntimeError("Cannot reset when inserting");
            }
            slotWriter.recalculateMarks();
            slotWriter.currentGroup = 0;
            slotWriter.currentGroupEnd = slotWriter.getCapacity() - slotWriter.groupGapLen;
            slotWriter.currentSlot = 0;
            slotWriter.currentSlotEnd = 0;
            slotWriter.nodeCount = 0;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SideEffect extends Operation {
        public static final SideEffect INSTANCE;

        static {
            int i = 1;
            INSTANCE = new SideEffect(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            rememberEventDispatcher.sideEffects.add((Function0) opIterator.m328getObject31yXWZQ(0));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SkipToEndOfCurrentGroup extends Operation {
        public static final SkipToEndOfCurrentGroup INSTANCE;

        static {
            int i = 0;
            INSTANCE = new SkipToEndOfCurrentGroup(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            slotWriter.skipToGroupEnd();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartResumingScope extends Operation {
        public static final StartResumingScope INSTANCE;

        static {
            int i = 1;
            INSTANCE = new StartResumingScope(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) opIterator.m328getObject31yXWZQ(0);
            MutableScatterMap mutableScatterMap = rememberEventDispatcher.pausedPlaceholders;
            PausedCompositionRemembers pausedCompositionRemembers = mutableScatterMap != null ? (PausedCompositionRemembers) mutableScatterMap.get(recomposeScopeImpl) : null;
            if (pausedCompositionRemembers != null) {
                ArrayList arrayList = rememberEventDispatcher.nestedRemembersLists;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    rememberEventDispatcher.nestedRemembersLists = arrayList;
                }
                arrayList.add(rememberEventDispatcher.currentRememberingList);
                rememberEventDispatcher.currentRememberingList = pausedCompositionRemembers.pausedRemembers;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TrimParentValues extends Operation {
        public static final TrimParentValues INSTANCE = new TrimParentValues(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            int i = opIterator.getInt(0);
            int i2 = slotWriter.parent;
            int iSlotIndex = slotWriter.slotIndex(slotWriter.groupIndexToAddress(i2), slotWriter.groups);
            int iDataIndex = slotWriter.dataIndex(slotWriter.groupIndexToAddress(i2 + 1), slotWriter.groups);
            for (int iMax = Math.max(iSlotIndex, iDataIndex - i); iMax < iDataIndex; iMax++) {
                Object obj = slotWriter.slots[slotWriter.dataIndexToDataAddress(iMax)];
                if (obj instanceof RememberObserverHolder) {
                    rememberEventDispatcher.forgetting((RememberObserverHolder) obj);
                } else if (obj instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl) obj).release();
                }
            }
            if (i <= 0) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            int i3 = slotWriter.parent;
            int iSlotIndex2 = slotWriter.slotIndex(slotWriter.groupIndexToAddress(i3), slotWriter.groups);
            int iDataIndex2 = slotWriter.dataIndex(slotWriter.groupIndexToAddress(i3 + 1), slotWriter.groups) - i;
            if (iDataIndex2 < iSlotIndex2) {
                ComposerKt.composeImmediateRuntimeError("Check failed");
            }
            slotWriter.removeSlots(iDataIndex2, i, i3);
            int i4 = slotWriter.currentSlot;
            if (i4 >= iSlotIndex2) {
                slotWriter.currentSlot = i4 - i;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdateAuxData extends Operation {
        public static final UpdateAuxData INSTANCE;

        static {
            int i = 1;
            INSTANCE = new UpdateAuxData(0, i, i);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            slotWriter.updateAux(opIterator.m328getObject31yXWZQ(0));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdateNode extends Operation {
        public static final UpdateNode INSTANCE = new UpdateNode(0, 2, 1);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            applier.apply(opIterator.m328getObject31yXWZQ(0), (Function2) opIterator.m328getObject31yXWZQ(1));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdateValue extends Operation {
        public static final UpdateValue INSTANCE;
        public static final UpdateValue INSTANCE$1;
        public static final UpdateValue INSTANCE$2;
        public static final UpdateValue INSTANCE$3;
        public final /* synthetic */ int $r8$classId;

        static {
            int i = 1;
            INSTANCE$1 = new UpdateValue(i, 2, 1);
            int i2 = 1;
            INSTANCE$2 = new UpdateValue(i2, i2, 2);
            INSTANCE$3 = new UpdateValue(i, 2, 3);
            int i3 = 1;
            INSTANCE = new UpdateValue(i3, i3, 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ UpdateValue(int i, int i2, int i3) {
            super(i, i2);
            this.$r8$classId = i3;
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            switch (this.$r8$classId) {
                case 0:
                    Object objM328getObject31yXWZQ = opIterator.m328getObject31yXWZQ(0);
                    int i = opIterator.getInt(0);
                    if (objM328getObject31yXWZQ instanceof RememberObserverHolder) {
                        RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) objM328getObject31yXWZQ;
                        rememberEventDispatcher.currentRememberingList.add(rememberObserverHolder);
                        rememberEventDispatcher.rememberSet.add(rememberObserverHolder);
                    }
                    Object obj = slotWriter.set(slotWriter.currentGroup, i, objM328getObject31yXWZQ);
                    if (obj instanceof RememberObserverHolder) {
                        rememberEventDispatcher.forgetting((RememberObserverHolder) obj);
                    } else if (obj instanceof RecomposeScopeImpl) {
                        ((RecomposeScopeImpl) obj).release();
                    }
                    break;
                case 1:
                    Object objInvoke = ((Function0) opIterator.m328getObject31yXWZQ(0)).invoke();
                    Anchor anchor = (Anchor) opIterator.m328getObject31yXWZQ(1);
                    int i2 = opIterator.getInt(0);
                    anchor.getClass();
                    slotWriter.updateNodeOfGroup(slotWriter.anchorIndex(anchor), objInvoke);
                    applier.insertTopDown(i2, objInvoke);
                    applier.down(objInvoke);
                    break;
                case 2:
                    Anchor anchor2 = (Anchor) opIterator.m328getObject31yXWZQ(0);
                    int i3 = opIterator.getInt(0);
                    applier.up();
                    anchor2.getClass();
                    applier.insertBottomUp(i3, slotWriter.node(slotWriter.anchorIndex(anchor2)));
                    break;
                default:
                    Object objM328getObject31yXWZQ2 = opIterator.m328getObject31yXWZQ(0);
                    Anchor anchor3 = (Anchor) opIterator.m328getObject31yXWZQ(1);
                    int i4 = opIterator.getInt(0);
                    if (objM328getObject31yXWZQ2 instanceof RememberObserverHolder) {
                        RememberObserverHolder rememberObserverHolder2 = (RememberObserverHolder) objM328getObject31yXWZQ2;
                        rememberEventDispatcher.currentRememberingList.add(rememberObserverHolder2);
                        rememberEventDispatcher.rememberSet.add(rememberObserverHolder2);
                    }
                    Object obj2 = slotWriter.set(slotWriter.anchorIndex(anchor3), i4, objM328getObject31yXWZQ2);
                    if (obj2 instanceof RememberObserverHolder) {
                        rememberEventDispatcher.forgetting((RememberObserverHolder) obj2);
                    } else if (obj2 instanceof RecomposeScopeImpl) {
                        ((RecomposeScopeImpl) obj2).release();
                    }
                    break;
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public Anchor getGroupAnchor(Operations.OpIterator opIterator) {
            switch (this.$r8$classId) {
                case 1:
                    return (Anchor) opIterator.m328getObject31yXWZQ(1);
                case 2:
                    return (Anchor) opIterator.m328getObject31yXWZQ(0);
                default:
                    return super.getGroupAnchor(opIterator);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Ups extends Operation {
        public static final Ups INSTANCE = new Ups(1, 0, 2);

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            int i = opIterator.getInt(0);
            for (int i2 = 0; i2 < i; i2++) {
                applier.up();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UseCurrentNode extends Operation {
        public static final UseCurrentNode INSTANCE;

        static {
            int i = 0;
            INSTANCE = new UseCurrentNode(i, i, 3);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) {
            applier.reuse();
        }
    }

    public Operation(int i, int i2) {
        this.ints = i;
        this.objects = i2;
    }

    public abstract void execute(Operations.OpIterator opIterator, Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext);

    public Anchor getGroupAnchor(Operations.OpIterator opIterator) {
        return null;
    }

    public final String toString() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public /* synthetic */ Operation(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
