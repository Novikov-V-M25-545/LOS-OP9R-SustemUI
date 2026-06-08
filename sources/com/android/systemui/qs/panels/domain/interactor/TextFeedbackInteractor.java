package com.android.systemui.qs.panels.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepositoryImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import com.android.systemui.settings.UserTracker;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TextFeedbackInteractor extends ExclusiveActivatable {
    public static final long CLEAR_DELAY;
    public final CoroutineDispatcher backgroundDispatcher;
    public final InstalledTilesComponentRepositoryImpl installedTilesComponentRepository;
    public final QSTileConfigProviderImpl qsConfigProvider;
    public final ToggleTextFeedbackRepository repository;
    public final ChannelFlowTransformLatest textFeedback;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            TextFeedbackInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    static {
        int i = Duration.$r8$clinit;
        CLEAR_DELAY = DurationKt.toDuration(2, DurationUnit.SECONDS);
    }

    public TextFeedbackInteractor(ToggleTextFeedbackRepository toggleTextFeedbackRepository, QSTileConfigProviderImpl qSTileConfigProviderImpl, InstalledTilesComponentRepositoryImpl installedTilesComponentRepositoryImpl, UserTracker userTracker, CoroutineDispatcher coroutineDispatcher) {
        this.repository = toggleTextFeedbackRepository;
        this.qsConfigProvider = qSTileConfigProviderImpl;
        this.installedTilesComponentRepository = installedTilesComponentRepositoryImpl;
        this.userTracker = userTracker;
        this.backgroundDispatcher = coroutineDispatcher;
        this.textFeedback = FlowKt.mapLatest(FlowKt.distinctUntilChanged(FlowKt.transformLatest(toggleTextFeedbackRepository.textFeedback, new TextFeedbackInteractor$textFeedback$1(this, null))), new TextFeedbackInteractor$textFeedback$2(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1 r0 = (com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1 r0 = new com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository r4 = r4.repository
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.domain.interactor.TextFeedbackInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
