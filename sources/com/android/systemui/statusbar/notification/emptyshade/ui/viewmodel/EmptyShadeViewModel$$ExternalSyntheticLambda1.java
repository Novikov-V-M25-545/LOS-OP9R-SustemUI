package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterMessageViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EmptyShadeViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ EmptyShadeViewModel$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Flow flow = ((ConfigurationInteractorImpl) ((ConfigurationInteractor) obj)).configurationValues;
                EmptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1 emptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1 = new EmptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1();
                emptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = flow;
                VarHandle.storeStoreFence();
                return FlowKt.distinctUntilChanged(FlowKt.onStart(emptyShadeViewModel$primaryLocale_delegate$lambda$2$$inlined$map$1, new EmptyShadeViewModel$primaryLocale$2$2(2, null)));
            default:
                return new FooterMessageViewModel(((EmptyShadeViewModel) obj).hasFilteredOutSeenNotifications);
        }
    }
}
