package androidx.compose.ui.semantics;

import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SemanticsSortKt$special$$inlined$thenBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int iCompare = ((Comparator) this.$this_thenBy).compare(obj, obj2);
                return iCompare != 0 ? iCompare : LayoutNode.ZComparator.compare(((SemanticsNode) obj).layoutNode, ((SemanticsNode) obj2).layoutNode);
            default:
                int iCompare2 = ((SemanticsSortKt$special$$inlined$thenBy$1) this.$this_thenBy).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(((SemanticsNode) obj).id), Integer.valueOf(((SemanticsNode) obj2).id));
        }
    }
}
