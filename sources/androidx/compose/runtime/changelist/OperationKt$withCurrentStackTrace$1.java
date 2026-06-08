package androidx.compose.runtime.changelist;

import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OperationKt$withCurrentStackTrace$1 implements OperationErrorContext {
    public /* synthetic */ OperationErrorContext $parent;
    public /* synthetic */ SlotWriter $slots;

    @Override // androidx.compose.runtime.changelist.OperationErrorContext
    public final List buildStackTrace(Integer num) {
        List listBuildStackTrace = this.$parent.buildStackTrace(null);
        SlotWriter slotWriter = this.$slots;
        int i = slotWriter.parent;
        return i < 0 ? listBuildStackTrace : CollectionsKt.plus((Iterable) listBuildStackTrace, (Collection) ComposeStackTraceBuilderKt.buildTrace(slotWriter, num, i, Integer.valueOf(slotWriter.parent(i, slotWriter.groups))));
    }
}
