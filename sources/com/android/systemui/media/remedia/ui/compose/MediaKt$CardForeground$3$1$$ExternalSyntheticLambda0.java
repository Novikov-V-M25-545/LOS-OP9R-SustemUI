package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.layout.Placeable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$CardForeground$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$0;
    public /* synthetic */ Animatable f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$0;
        Animatable animatable = this.f$1;
        Placeable placeable = this.f$2;
        Placeable placeable2 = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (!mediaViewModel$cards$2$1$1.getGuts().isVisible || animatable.isRunning()) {
            placementScope.place(placeable, 0, 0, 0.0f);
        }
        if (mediaViewModel$cards$2$1$1.getGuts().isVisible || animatable.isRunning()) {
            placementScope.place(placeable2, 0, 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
