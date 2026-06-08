package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardMediaViewModel;
import com.android.systemui.media.remedia.ui.compose.MediaKt;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MediaElementProvider$MediaCarouselElement$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ KeyguardMediaViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardMediaViewModel keyguardMediaViewModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider.MediaCarouselElement.LockscreenElement.<anonymous>.<anonymous> (MediaElementProvider.kt:71)");
            }
            DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14 = keyguardMediaViewModel.mediaViewModelFactory;
            MediaPresentationStyle mediaPresentationStyle = MediaPresentationStyle.Default;
            MediaUiBehavior mediaUiBehavior = keyguardMediaViewModel.mediaUiBehavior;
            boolean zChangedInstance = composer.changedInstance(keyguardMediaViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new MediaElementProvider$MediaCarouselElement$LockscreenElement$1$1$1$1(0, keyguardMediaViewModel, KeyguardMediaViewModel.class, "onSwipeToDismiss", "onSwipeToDismiss()V", 0);
                composer.updateRememberedValue(objRememberedValue);
            }
            MediaKt.Media(anonymousClass14, mediaPresentationStyle, mediaUiBehavior, (Function0) ((FunctionReference) objRememberedValue), null, composer, 48, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
