package com.android.systemui.media.controls.domain.pipeline;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.android.systemui.media.controls.shared.model.MediaAction;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaActionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MediaController f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        String str = this.f$1;
        MediaController mediaController = this.f$2;
        PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
        Drawable drawableLoadDrawable = Icon.createWithResource(str, customAction.getIcon()).loadDrawable(context);
        MediaActionsKt$getCustomAction$1 mediaActionsKt$getCustomAction$1 = new MediaActionsKt$getCustomAction$1();
        mediaActionsKt$getCustomAction$1.$controller = mediaController;
        mediaActionsKt$getCustomAction$1.$customAction = customAction;
        VarHandle.storeStoreFence();
        return new MediaAction(drawableLoadDrawable, mediaActionsKt$getCustomAction$1, customAction.getName(), null, null);
    }
}
