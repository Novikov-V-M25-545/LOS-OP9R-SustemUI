package androidx.compose.ui.text;

import android.graphics.Path;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MultiParagraph$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ AndroidPath f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AndroidPath androidPath = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        int localIndex = paragraphInfo.toLocalIndex(i);
        int localIndex2 = paragraphInfo.toLocalIndex(i2);
        if (localIndex < 0 || localIndex > localIndex2 || localIndex2 > androidParagraph.charSequence.length()) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(localIndex, localIndex2, "start(", ") or end(", ") is out of range [0..");
            sbM.append(androidParagraph.charSequence.length());
            sbM.append("], or start > end!");
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        Path path = new Path();
        TextLayout textLayout = androidParagraph.layout;
        textLayout.layout.getSelectionPath(localIndex, localIndex2, path);
        int i3 = textLayout.topPadding;
        if (i3 != 0 && !path.isEmpty()) {
            path.offset(0.0f, i3);
        }
        AndroidPath androidPath2 = new AndroidPath(path);
        androidPath2.m427translatek4lQ0M((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(paragraphInfo.top)) & 4294967295L));
        AndroidPath.m425addPathUv8p0NA$default(androidPath, androidPath2);
        return Unit.INSTANCE;
    }
}
