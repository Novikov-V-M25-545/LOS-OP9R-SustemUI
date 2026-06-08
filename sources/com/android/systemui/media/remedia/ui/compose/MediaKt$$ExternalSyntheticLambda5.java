package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ Expandable f$1;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$2;
    public /* synthetic */ MediaKt$rememberAnimatedColorScheme$1$1 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                Expandable expandable = this.f$1;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$2;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = this.f$3;
                boolean z = this.f$4;
                boolean z2 = this.f$5;
                Modifier modifier = this.f$6;
                int i = this.f$7;
                ((Integer) obj2).getClass();
                MediaKt.CardForeground(RecomposeScopeImplKt.updateChangedFlags(i | 1), (Composer) obj, modifier, contentScope, expandable, mediaKt$rememberAnimatedColorScheme$1$1, mediaViewModel$cards$2$1$1, z, z2);
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                Expandable expandable2 = this.f$1;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$12 = this.f$2;
                boolean z3 = this.f$4;
                boolean z4 = this.f$5;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = this.f$3;
                Modifier modifier2 = this.f$6;
                int i2 = this.f$7;
                ((Integer) obj2).getClass();
                MediaKt.CardForegroundContent(RecomposeScopeImplKt.updateChangedFlags(i2 | 1), (Composer) obj, modifier2, contentScope2, expandable2, mediaKt$rememberAnimatedColorScheme$1$12, mediaViewModel$cards$2$1$12, z3, z4);
                break;
        }
        return Unit.INSTANCE;
    }
}
