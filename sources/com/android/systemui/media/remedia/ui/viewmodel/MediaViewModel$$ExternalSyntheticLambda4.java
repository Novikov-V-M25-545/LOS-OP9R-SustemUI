package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$$ExternalSyntheticLambda1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewModel$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaInteractorImpl$$ExternalSyntheticLambda1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MediaViewModel mediaViewModel = this.f$0;
                MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda1 = this.f$1;
                if (!mediaViewModel.falsingSystem.falsingManager.isFalseTap(2)) {
                    mediaInteractorImpl$$ExternalSyntheticLambda1.invoke();
                }
                break;
            default:
                MediaViewModel mediaViewModel2 = this.f$0;
                MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda12 = this.f$1;
                if (!mediaViewModel2.falsingSystem.falsingManager.isFalseTap(2)) {
                    mediaInteractorImpl$$ExternalSyntheticLambda12.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
