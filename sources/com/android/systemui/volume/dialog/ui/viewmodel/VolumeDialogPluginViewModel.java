package com.android.systemui.volume.dialog.ui.viewmodel;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCsdWarningInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogSafetyWarningInteractor$special$$inlined$map$1;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.shared.model.CsdWarningConfigModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogPluginViewModel {
    public CoroutineScope coroutineScope;
    public ChannelFlowTransformLatest csdWarning;
    public CsdWarningConfigModel csdWarningConfigModel;
    public VolumeDialogCsdWarningInteractor dialogCsdWarningInteractor;
    public VolumeDialogSafetyWarningInteractor dialogSafetyWarningInteractor;
    public VolumeDialogVisibilityInteractor dialogVisibilityInteractor;
    public VolumeDialogSafetyWarningInteractor$special$$inlined$map$1 isShowingSafetyWarning;
    public VolumeDialogLogger logger;
    public UiEventLogger uiEventLogger;
    public Provider volumeDialogProvider;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel$launchVolumeDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumeDialogPluginViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 240
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void launchVolumeDialog() {
        FlowKt.launchIn(FlowKt.onEach(this.dialogVisibilityInteractor.dialogVisibility, new AnonymousClass1(null)), this.coroutineScope);
    }
}
