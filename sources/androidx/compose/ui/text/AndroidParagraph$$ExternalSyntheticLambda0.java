package androidx.compose.ui.text;

import android.graphics.RectF;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidParagraph$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TextInclusionStrategy$Companion$$ExternalSyntheticLambda0 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zOverlaps;
        TextInclusionStrategy$Companion$$ExternalSyntheticLambda0 textInclusionStrategy$Companion$$ExternalSyntheticLambda0 = this.f$0;
        Rect composeRect = RectHelper_androidKt.toComposeRect((RectF) obj);
        Rect composeRect2 = RectHelper_androidKt.toComposeRect((RectF) obj2);
        switch (textInclusionStrategy$Companion$$ExternalSyntheticLambda0.$r8$classId) {
            case 0:
                zOverlaps = composeRect.overlaps(composeRect2);
                break;
            default:
                zOverlaps = composeRect2.m388containsk4lQ0M(composeRect.m391getCenterF1C5BW0());
                break;
        }
        return Boolean.valueOf(zOverlaps);
    }
}
