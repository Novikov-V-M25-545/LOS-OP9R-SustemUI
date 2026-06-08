package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackAppearanceInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class NotificationScrollViewModel$syntheticScrollConsumer$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ClockEventController$$ExternalSyntheticOutline0.m(((Number) obj).floatValue(), ((NotificationStackAppearanceInteractor) this.receiver).viewHeightRepository.syntheticScroll, (Object) null);
        return Unit.INSTANCE;
    }
}
