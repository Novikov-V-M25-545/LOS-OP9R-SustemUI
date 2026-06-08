package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.MediaElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MediaElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaElementProvider f$0;

    public /* synthetic */ MediaElementProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MediaElementProvider mediaElementProvider = this.f$0;
        switch (i) {
            case 0:
                MediaElementProvider.MediaCarouselElement mediaCarouselElement = new MediaElementProvider.MediaCarouselElement();
                mediaCarouselElement.this$0 = mediaElementProvider;
                mediaCarouselElement.key = LockscreenElementKeys.INSTANCE.getMediaCarousel();
                mediaCarouselElement.context = mediaElementProvider.context;
                VarHandle.storeStoreFence();
                return Collections.singletonList(mediaCarouselElement);
            default:
                return mediaElementProvider.mediaViewModelFactory.create();
        }
    }
}
