package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt;
import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OperationKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Anchor f$0;
    public /* synthetic */ SlotWriter f$1;
    public /* synthetic */ OperationErrorContext f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Anchor anchor = this.f$0;
        SlotWriter slotWriter = this.f$1;
        OperationErrorContext operationErrorContext = this.f$2;
        if (anchor != null) {
            slotWriter.advanceBy(slotWriter.anchorIndex(anchor) - slotWriter.currentGroup);
        }
        List listBuildTrace = ComposeStackTraceBuilderKt.buildTrace(slotWriter, null, slotWriter.currentGroup, null);
        ComposeStackTraceFrame composeStackTraceFrame = (ComposeStackTraceFrame) CollectionsKt.lastOrNull(listBuildTrace);
        Integer num = composeStackTraceFrame != null ? composeStackTraceFrame.groupOffset : null;
        List listBuildStackTrace = operationErrorContext.buildStackTrace(num);
        if (num != null && !listBuildStackTrace.isEmpty()) {
            listBuildStackTrace = CollectionsKt.plus((Iterable) CollectionsKt.drop(listBuildStackTrace, 1), (Collection) Collections.singletonList(new ComposeStackTraceFrame(((ComposeStackTraceFrame) CollectionsKt.first(listBuildStackTrace)).sourceInfo, num)));
        }
        return CollectionsKt.plus((Iterable) listBuildStackTrace, (Collection) listBuildTrace);
    }
}
