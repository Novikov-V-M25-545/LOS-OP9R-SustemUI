package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ LockscreenScope f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ KeyguardMediaViewModel f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LockscreenScope lockscreenScope = this.f$0;
        float f = this.f$1;
        KeyguardMediaViewModel keyguardMediaViewModel = this.f$2;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.MediaCarouselElement.LockscreenElement.<anonymous> (MediaElementProvider.kt:67)");
        }
        ElementKey elementKey = Media.Elements.mediaCarousel;
        Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), f, 0.0f, 2, null);
        MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda3 mediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda3 = new MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda3();
        mediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda3.f$0 = keyguardMediaViewModel;
        VarHandle.storeStoreFence();
        lockscreenScope.Element(elementKey, modifierM126paddingVpY3zN4$default, ComposableLambdaKt.rememberComposableLambda(1809702497, true, mediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda3, composer, 54), composer, 390);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
