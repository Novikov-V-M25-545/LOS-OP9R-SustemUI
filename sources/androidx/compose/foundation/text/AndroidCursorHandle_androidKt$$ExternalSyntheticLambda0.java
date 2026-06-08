package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidCursorHandle_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OffsetProvider f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SemanticsConfiguration) obj).set(SelectionHandlesKt.SelectionHandleInfoKey, new SelectionHandleInfo(Handle.Cursor, this.f$0.mo189provideF1C5BW0(), SelectionHandleAnchor.Middle, true));
        return Unit.INSTANCE;
    }
}
