package com.android.systemui.volume;

import android.content.Context;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ AudioSharingInteractorImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return this.f$0.audioSharingVolumeBarAvailable((Context) obj, (Continuation) obj2);
    }
}
