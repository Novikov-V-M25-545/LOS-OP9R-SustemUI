package com.android.systemui.statusbar.events.domain.interactor;

import android.view.View;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.statusbar.events.data.repository.SystemStatusEventAnimationRepositoryImpl;
import com.android.systemui.statusbar.phone.fragment.StatusBarSystemEventDefaultAnimator;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemStatusEventAnimationInteractor {
    public final ReadonlyStateFlow animationState;
    public final ReadonlyStateFlow chipAnimateInTranslationX;
    public final ReadonlyStateFlow chipAnimateOutTranslationX;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipEnter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setTranslationX(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipEnter$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setAlpha(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipExit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C07871 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setTranslationX(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor$animateStatusBarContentForChipExit$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C07882 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((View) this.receiver).setAlpha(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }
    }

    public SystemStatusEventAnimationInteractor(SystemStatusEventAnimationRepositoryImpl systemStatusEventAnimationRepositoryImpl, ConfigurationInteractor configurationInteractor, CoroutineScope coroutineScope) {
        ConfigurationInteractorImpl configurationInteractorImpl = (ConfigurationInteractorImpl) configurationInteractor;
        ChannelFlowTransformLatest channelFlowTransformLatestDimensionPixelSize = configurationInteractorImpl.dimensionPixelSize(R.dimen.ongoing_appops_chip_animation_in_status_bar_translation_x);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.chipAnimateInTranslationX = FlowKt.stateIn(channelFlowTransformLatestDimensionPixelSize, coroutineScope, startedEagerly, 0);
        this.chipAnimateOutTranslationX = FlowKt.stateIn(configurationInteractorImpl.dimensionPixelSize(R.dimen.ongoing_appops_chip_animation_out_status_bar_translation_x), coroutineScope, startedEagerly, 0);
        this.animationState = systemStatusEventAnimationRepositoryImpl.animationState;
    }

    public final void animateStatusBarContentForChipEnter(View view) {
        StatusBarSystemEventDefaultAnimator.Companion.getDefaultStatusBarAnimationForChipEnter(((Number) this.chipAnimateInTranslationX.$$delegate_0.getValue()).intValue(), new AnonymousClass1(1, view, View.class, "setTranslationX", "setTranslationX(F)V", 0), new AnonymousClass2(1, view, View.class, "setAlpha", "setAlpha(F)V", 0)).start();
    }

    public final void animateStatusBarContentForChipExit(View view) {
        ReadonlyStateFlow readonlyStateFlow = this.chipAnimateOutTranslationX;
        view.setTranslationX(((Number) readonlyStateFlow.$$delegate_0.getValue()).intValue());
        StatusBarSystemEventDefaultAnimator.Companion.getDefaultStatusBarAnimationForChipExit(((Number) readonlyStateFlow.$$delegate_0.getValue()).intValue(), new C07871(1, view, View.class, "setTranslationX", "setTranslationX(F)V", 0), new C07882(1, view, View.class, "setAlpha", "setAlpha(F)V", 0)).start();
    }
}
