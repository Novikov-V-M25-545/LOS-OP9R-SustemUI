package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ MediaOutputComponent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        MediaOutputComponent mediaOutputComponent = this.f$1;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.m646setLiveRegionhR3wRGc(semanticsConfiguration, 0);
        MediaOutputComponent$$ExternalSyntheticLambda5 mediaOutputComponent$$ExternalSyntheticLambda5 = new MediaOutputComponent$$ExternalSyntheticLambda5(1);
        mediaOutputComponent$$ExternalSyntheticLambda5.f$0 = mediaOutputComponent;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsConfiguration, str, mediaOutputComponent$$ExternalSyntheticLambda5);
        return Unit.INSTANCE;
    }
}
