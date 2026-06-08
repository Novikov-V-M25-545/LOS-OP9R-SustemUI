package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.media.controls.ui.controller.MediaViewLogger;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ MediaHost f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ MediaViewLogger f$3;
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 f$4;
    public /* synthetic */ MediaPresentationStyle f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ MediaUiBehavior f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        MediaHost mediaHost = this.f$1;
        Modifier modifier = this.f$2;
        MediaViewLogger mediaViewLogger = this.f$3;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14 = this.f$4;
        MediaPresentationStyle mediaPresentationStyle = this.f$5;
        Function0 function0 = this.f$6;
        MediaUiBehavior mediaUiBehavior = this.f$7;
        Function1 function1 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).getClass();
        QSFragmentComposeKt.MediaObject(contentScope, mediaHost, modifier, mediaViewLogger, anonymousClass14, mediaPresentationStyle, function0, mediaUiBehavior, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
