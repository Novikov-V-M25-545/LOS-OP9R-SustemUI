package androidx.compose.ui.text.android;

import android.graphics.RectF;
import android.text.Layout;
import androidx.compose.ui.text.AndroidParagraph$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidLayoutApi34$$ExternalSyntheticLambda0 implements Layout.TextInclusionStrategy {
    public /* synthetic */ AndroidParagraph$$ExternalSyntheticLambda0 f$0;

    @Override // android.text.Layout.TextInclusionStrategy
    public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
        return ((Boolean) this.f$0.invoke(rectF, rectF2)).booleanValue();
    }
}
