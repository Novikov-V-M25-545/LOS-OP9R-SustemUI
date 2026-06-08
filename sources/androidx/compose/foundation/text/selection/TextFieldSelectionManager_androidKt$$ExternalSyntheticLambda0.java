package androidx.compose.foundation.text.selection;

import android.content.Context;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TextFieldSelectionManager f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
        Context context = (Context) obj2;
        boolean zBooleanValue = ((Boolean) textFieldSelectionManager.editable$delegate.getValue()).booleanValue();
        AnnotatedString transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation();
        TextRange textRangeM672boximpl = null;
        String str = transformedText$foundation != null ? transformedText$foundation.text : null;
        TextRange textRange = textFieldSelectionManager.latestSelection;
        if (textRange != null) {
            long j = textRange.packedValue;
            OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
            textRangeM672boximpl = TextRange.m672boximpl(TextRangeKt.TextRange(offsetMapping.originalToTransformed((int) (j >> 32)), offsetMapping.originalToTransformed((int) (j & 4294967295L))));
        }
        PlatformSelectionBehaviors platformSelectionBehaviors = textFieldSelectionManager.platformSelectionBehaviors;
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda1 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda1();
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1.f$0 = textFieldSelectionManager;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1.f$1 = coroutineScope;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1.f$2 = context;
        VarHandle.storeStoreFence();
        PlatformSelectionBehaviors_androidKt.m231addPlatformTextContextMenuItems71BSaZU(textContextMenuBuilderScope, context, zBooleanValue, str, textRangeM672boximpl, platformSelectionBehaviors, textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}
