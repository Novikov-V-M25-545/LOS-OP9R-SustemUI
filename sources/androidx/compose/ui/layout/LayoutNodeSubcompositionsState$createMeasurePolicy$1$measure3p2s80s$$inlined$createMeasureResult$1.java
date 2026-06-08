package androidx.compose.ui.layout;

import androidx.collection.MutableScatterMap;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure-3p2s80s$$inlined$createMeasureResult$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1 implements MeasureResult {
    public /* synthetic */ MeasureResult $$delegate_0;
    public /* synthetic */ int $indexAfterMeasure$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MeasureResult $result$inlined;
    public /* synthetic */ LayoutNodeSubcompositionsState this$0;

    public /* synthetic */ LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure3p2s80s$$inlined$createMeasureResult$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map getAlignmentLines() {
        switch (this.$r8$classId) {
        }
        return this.$$delegate_0.getAlignmentLines();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int getHeight() {
        switch (this.$r8$classId) {
        }
        return this.$$delegate_0.getHeight();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Function1 getRulers() {
        switch (this.$r8$classId) {
        }
        return this.$$delegate_0.getRulers();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final int getWidth() {
        switch (this.$r8$classId) {
        }
        return this.$$delegate_0.getWidth();
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void placeChildren() {
        switch (this.$r8$classId) {
            case 0:
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
                layoutNodeSubcompositionsState.currentApproachIndex = this.$indexAfterMeasure$inlined;
                this.$result$inlined.placeChildren();
                MutableScatterMap mutableScatterMap = layoutNodeSubcompositionsState.approachPrecomposeSlotHandleMap;
                long[] jArr = mutableScatterMap.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    Object obj = mutableScatterMap.keys[i4];
                                    SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = (SubcomposeLayoutState.PrecomposedSlotHandle) mutableScatterMap.values[i4];
                                    int iIndexOf = layoutNodeSubcompositionsState.approachComposedSlotIds.indexOf(obj);
                                    if (iIndexOf < 0 || iIndexOf >= layoutNodeSubcompositionsState.currentApproachIndex) {
                                        precomposedSlotHandle.dispose();
                                        mutableScatterMap.removeValueAt(i4);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                            }
                        }
                        if (i != length) {
                            i++;
                        }
                    }
                }
                break;
            default:
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = this.this$0;
                layoutNodeSubcompositionsState2.currentIndex = this.$indexAfterMeasure$inlined;
                this.$result$inlined.placeChildren();
                layoutNodeSubcompositionsState2.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState2.currentIndex);
                break;
        }
    }
}
