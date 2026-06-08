package com.android.systemui.notifications.ui.composable.row;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda19 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        ContentScope contentScope = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.BundlePreviewIcons.<anonymous> (BundleHeader.kt:259)");
            }
            List listReversed = CollectionsKt.reversed(CollectionsKt.take(list, 3));
            Drawable drawable = (Drawable) listReversed.get(0);
            Modifier.Companion companion = Modifier.Companion;
            BundleHeaderKt.m2339PreviewIcon6a0pyJM(drawable, SizeKt.m139size3ABfNKs(contentScope.element(companion, BundleHeader$Elements.PreviewIcon1), f), f2, composer, 384);
            if (listReversed.size() >= 2) {
                BundleHeaderKt.m2339PreviewIcon6a0pyJM((Drawable) listReversed.get(1), SizeKt.m139size3ABfNKs(contentScope.element(companion, BundleHeader$Elements.PreviewIcon2), f), f2, composer, 384);
                if (listReversed.size() >= 3) {
                    BundleHeaderKt.m2339PreviewIcon6a0pyJM((Drawable) listReversed.get(2), SizeKt.m139size3ABfNKs(contentScope.element(companion, BundleHeader$Elements.PreviewIcon3), f), f2, composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
