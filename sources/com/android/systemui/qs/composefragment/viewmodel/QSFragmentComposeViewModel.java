package com.android.systemui.qs.composefragment.viewmodel;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.IndentingPrintWriter;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.Dumpable;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.panels.domain.interactor.TileSquishinessInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.InFirstPageViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.QuickQuickSettingsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.LargeScreenHeaderHelper;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentComposeViewModel extends ExclusiveActivatable implements Dumpable {
    public final DerivedSnapshotState alphaProgress$delegate;
    public Runnable collapseExpandAccessibilityAction;
    public final ParcelableSnapshotMutableState collapsedLandscapeMedia$delegate;
    public final QuickSettingsContainerViewModel containerViewModel;
    public final DerivedSnapshotState expansionState$delegate;
    public final FalsingInteractor falsingInteractor;
    public final FooterActionsController footerActionsController;
    public final FooterActionsViewModel footerActionsViewModel;
    public final DerivedSnapshotState forceQs$delegate;
    public final ParcelableSnapshotMutableState heightOverride$delegate;
    public final Hydrator hydrator;
    public final InFirstPageViewModel inFirstPageViewModel;
    public final ParcelableSnapshotMutableState isBypassEnabled$delegate;
    public final ParcelableSnapshotMutableState isEditing$delegate;
    public final ParcelableSnapshotMutableState isInBouncerTransit$delegate;
    public final ParcelableSnapshotMutableState isInSplitShade$delegate;
    public final DerivedSnapshotState isNotTransitioning$delegate;
    public final ParcelableSnapshotMutableState isPanelExpanded$delegate;
    public final ParcelableSnapshotMutableState isQsEnabled$delegate;
    public final ParcelableSnapshotMutableState isQsExpanded$delegate;
    public final DerivedSnapshotState isQsFullyCollapsed$delegate;
    public final DerivedSnapshotState isQsFullyExpanded$delegate;
    public final ParcelableSnapshotMutableState isQsVisible$delegate;
    public final ParcelableSnapshotMutableState isSmallScreen$delegate;
    public final ParcelableSnapshotMutableState isStackScrollerOverscrolling$delegate;
    public final ParcelableSnapshotMutableState isTransitioningToFullShade$delegate;
    public final LargeScreenHeaderHelper largeScreenHeaderHelper;
    public final LargeScreenShadeInterpolator largeScreenShadeInterpolator;
    public final ParcelableSnapshotMutableState lockscreenToShadeProgress$delegate;
    public final MediaCarouselInteractor mediaCarouselInteractor;
    public final DerivedSnapshotState mediaSquishiness$delegate;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 mediaViewModelFactory;
    public final ParcelableSnapshotMutableState overScrollAmount$delegate;
    public final ParcelableSnapshotMutableState panelExpansionFraction$delegate;
    public final ParcelableSnapshotMutableState proposedTranslation$delegate;
    public final ParcelableSnapshotMutableState qqsBottomPadding$delegate;
    public final ParcelableSnapshotMutableState qqsHeaderHeight$delegate;
    public final ParcelableSnapshotMutableState qqsHeight$delegate;
    public final MediaHost qqsMediaHost;
    public final MediaInRowInLandscapeViewModel qqsMediaInRowViewModel;
    public final MediaUiBehavior qqsMediaUiBehavior;
    public final ParcelableSnapshotMutableState qqsMediaVisible$delegate;
    public final ParcelableSnapshotMutableState qsExpansion$delegate;
    public final MediaHost qsMediaHost;
    public final MediaInRowInLandscapeViewModel qsMediaInRowViewModel;
    public final DerivedSnapshotState qsMediaTranslationY$delegate;
    public final MediaUiBehavior qsMediaUiBehavior;
    public final ParcelableSnapshotMutableState qsMediaVisible$delegate;
    public final ParcelableSnapshotMutableState qsScrollHeight$delegate;
    public final QuickQuickSettingsViewModel quickQuickSettingsViewModel;
    public final Resources resources;
    public final DerivedSnapshotState shouldApplySquishinessToMedia$delegate;
    public final ParcelableSnapshotMutableState shouldUpdateSquishinessOnMedia$delegate;
    public final DerivedSnapshotState showCollapsedOnKeyguard$delegate;
    public final ParcelableSnapshotMutableState squishinessFraction$delegate;
    public final TileSquishinessInteractor squishinessInteractor;
    public final ParcelableSnapshotMutableState statusBarState$delegate;
    public final StatusBarStateControllerImpl sysuiStatusBarStateController;
    public final UiEventLogger uiEventLogger;
    public final boolean usingMedia;
    public final DerivedSnapshotState viewAlpha$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class QSExpansionState {
        public final float progress;

        public QSExpansionState(float f) {
            this.progress = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QSExpansionState) && Float.compare(this.progress, ((QSExpansionState) obj).progress) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.progress);
        }

        public final String toString() {
            return "QSExpansionState(progress=" + this.progress + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$1, reason: invalid class name */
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
            QSFragmentComposeViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                this.label = 1;
                qSFragmentComposeViewModel.getClass();
                QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(2);
                qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(4);
                qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = safeFlowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02612 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02612(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02612(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02612) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                int i2 = 1;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                this.label = 1;
                qSFragmentComposeViewModel.getClass();
                QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(i2);
                qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(3);
                qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = safeFlowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                this.label = 1;
                qSFragmentComposeViewModel.getClass();
                QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(3);
                qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
                QSFragmentComposeViewModel$hydrateMediaSquishiness$3 qSFragmentComposeViewModel$hydrateMediaSquishiness$3 = new QSFragmentComposeViewModel$hydrateMediaSquishiness$3(0);
                qSFragmentComposeViewModel$hydrateMediaSquishiness$3.this$0 = qSFragmentComposeViewModel;
                VarHandle.storeStoreFence();
                Object objCollect = safeFlowSnapshotFlow.collect(qSFragmentComposeViewModel$hydrateMediaSquishiness$3, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
                    this.label = 1;
                    qSFragmentComposeViewModel.getClass();
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new QSFragmentComposeViewModel$hydrateMediaDisappearParameters$2(qSFragmentComposeViewModel, null));
                    if (objCoroutineScope != coroutineSingletons) {
                        objCoroutineScope = unit;
                    }
                    if (objCoroutineScope == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.this$0.containerViewModel;
                this.label = 1;
                quickSettingsContainerViewModel.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                QuickQuickSettingsViewModel quickQuickSettingsViewModel = this.this$0.quickQuickSettingsViewModel;
                this.label = 1;
                quickQuickSettingsViewModel.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$8, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.qqsMediaInRowViewModel;
                this.label = 1;
                mediaInRowInLandscapeViewModel.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2$9, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSFragmentComposeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSFragmentComposeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass9(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0.qsMediaInRowViewModel;
                this.label = 1;
                mediaInRowInLandscapeViewModel.activate(this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = QSFragmentComposeViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(QSFragmentComposeViewModel.this, null), 7);
            QSFragmentComposeViewModel qSFragmentComposeViewModel = QSFragmentComposeViewModel.this;
            if (qSFragmentComposeViewModel.usingMedia) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02612(qSFragmentComposeViewModel, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(QSFragmentComposeViewModel.this, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(QSFragmentComposeViewModel.this, null), 7);
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(QSFragmentComposeViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(QSFragmentComposeViewModel.this, null), 7);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public QSFragmentComposeViewModel(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass122 anonymousClass122, Resources resources, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass127 anonymousClass127, FooterActionsViewModel.Factory factory, FooterActionsController footerActionsController, StatusBarStateControllerImpl statusBarStateControllerImpl, DeviceEntryBypassInteractor deviceEntryBypassInteractor, DisableFlagsInteractor disableFlagsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, LargeScreenShadeInterpolator largeScreenShadeInterpolator, ConfigurationInteractor configurationInteractor, LargeScreenHeaderHelper largeScreenHeaderHelper, TileSquishinessInteractor tileSquishinessInteractor, FalsingInteractor falsingInteractor, InFirstPageViewModel inFirstPageViewModel, TableLogBuffer tableLogBuffer, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass70 anonymousClass70, MediaHost mediaHost, MediaHost mediaHost2, boolean z, UiEventLogger uiEventLogger, LifecycleCoroutineScope lifecycleCoroutineScope, MediaCarouselInteractor mediaCarouselInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14) {
        Continuation continuation;
        Flow flowFlowOf;
        this.resources = resources;
        this.footerActionsController = footerActionsController;
        this.sysuiStatusBarStateController = statusBarStateControllerImpl;
        this.largeScreenShadeInterpolator = largeScreenShadeInterpolator;
        this.largeScreenHeaderHelper = largeScreenHeaderHelper;
        this.squishinessInteractor = tileSquishinessInteractor;
        this.falsingInteractor = falsingInteractor;
        this.inFirstPageViewModel = inFirstPageViewModel;
        this.qqsMediaHost = mediaHost;
        this.qsMediaHost = mediaHost2;
        this.usingMedia = z;
        this.uiEventLogger = uiEventLogger;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.mediaViewModelFactory = anonymousClass14;
        int i = 1;
        QuickSettingsContainerViewModel quickSettingsContainerViewModelCreate = anonymousClass122.create(true);
        this.containerViewModel = quickSettingsContainerViewModelCreate;
        this.quickQuickSettingsViewModel = anonymousClass127.create();
        MediaUiBehavior mediaUiBehavior = new MediaUiBehavior(false, false, MediaCarouselVisibility.WhenNotEmpty, null, 10);
        this.qsMediaUiBehavior = mediaUiBehavior;
        MediaUiBehavior mediaUiBehavior2 = new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
        this.qqsMediaUiBehavior = mediaUiBehavior2;
        this.qqsMediaInRowViewModel = anonymousClass70.create(1, mediaUiBehavior2);
        int i2 = 0;
        this.qsMediaInRowViewModel = anonymousClass70.create(0, mediaUiBehavior);
        Hydrator hydrator = new Hydrator("QSFragmentComposeViewModel.hydrator", tableLogBuffer);
        this.hydrator = hydrator;
        FooterActionsViewModel footerActionsViewModelCreate = factory.create(lifecycleCoroutineScope);
        CoroutineTracingKt.launchTraced$default(lifecycleCoroutineScope, null, null, null, new QSFragmentComposeViewModel$footerActionsViewModel$1$1(this, null), 7);
        this.footerActionsViewModel = footerActionsViewModelCreate;
        Boolean bool = Boolean.FALSE;
        this.isQsExpanded$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.isQsVisible$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.qsExpansion$delegate = SnapshotStateKt.mutableStateOf$default(Float.valueOf(-1.0f));
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(i2);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isQsFullyCollapsed$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda0);
        Float fValueOf = Float.valueOf(0.0f);
        this.panelExpansionFraction$delegate = SnapshotStateKt.mutableStateOf$default(fValueOf);
        this.squishinessFraction$delegate = SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f));
        ConfigurationInteractorImpl configurationInteractorImpl = (ConfigurationInteractorImpl) configurationInteractor;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = configurationInteractorImpl.onAnyConfigurationChange;
        QSFragmentComposeViewModel$special$$inlined$map$1 qSFragmentComposeViewModel$special$$inlined$map$1 = new QSFragmentComposeViewModel$special$$inlined$map$1(i2);
        qSFragmentComposeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        qSFragmentComposeViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.qqsHeaderHeight$delegate = hydrator.hydratedStateOf("qqsHeaderHeight", 0, qSFragmentComposeViewModel$special$$inlined$map$1);
        this.qqsBottomPadding$delegate = hydrator.hydratedStateOf("qqsBottomPadding", Integer.valueOf(resources.getDimensionPixelSize(R.dimen.qqs_layout_padding_bottom)), configurationInteractorImpl.dimensionPixelSize(R.dimen.qqs_layout_padding_bottom));
        this.qqsHeight$delegate = SnapshotStateKt.mutableStateOf$default(1);
        this.qsScrollHeight$delegate = SnapshotStateKt.mutableStateOf$default(0);
        this.isStackScrollerOverscrolling$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.proposedTranslation$delegate = SnapshotStateKt.mutableStateOf$default(fValueOf);
        Boolean boolValueOf = Boolean.valueOf(((DisableFlagsModel) disableFlagsInteractor.disableFlags.$$delegate_0.getValue()).isQuickSettingsEnabled());
        ReadonlyStateFlow readonlyStateFlow = disableFlagsInteractor.disableFlags;
        QSFragmentComposeViewModel$special$$inlined$map$2 qSFragmentComposeViewModel$special$$inlined$map$2 = new QSFragmentComposeViewModel$special$$inlined$map$2();
        qSFragmentComposeViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isQsEnabled$delegate = hydrator.hydratedStateOf("isQsEnabled", boolValueOf, qSFragmentComposeViewModel$special$$inlined$map$2);
        this.isInSplitShade$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.isTransitioningToFullShade$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.lockscreenToShadeProgress$delegate = SnapshotStateKt.mutableStateOf$default(fValueOf);
        this.isSmallScreen$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        this.heightOverride$delegate = SnapshotStateKt.mutableStateOf$default(-1);
        this.isPanelExpanded$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda02 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(5);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.expansionState$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda02);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda03 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(6);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.isQsFullyExpanded$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda03);
        this.overScrollAmount$delegate = SnapshotStateKt.mutableStateOf$default(0);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda04 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(7);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.viewAlpha$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda04);
        Boolean boolValueOf2 = Boolean.valueOf(z);
        if (z) {
            continuation = null;
            flowFlowOf = FlowKt.onStart(FlowKt.callbackFlow(new QSFragmentComposeViewModelKt$mediaHostVisible$2(mediaHost, null)), new QSFragmentComposeViewModelKt$mediaHostVisible$3(mediaHost, null));
        } else {
            continuation = null;
            flowFlowOf = FlowKt.flowOf(bool);
        }
        this.qqsMediaVisible$delegate = hydrator.hydratedStateOf("qqsMediaVisible", boolValueOf2, flowFlowOf);
        this.qsMediaVisible$delegate = hydrator.hydratedStateOf("qsMediaVisible", Boolean.valueOf(z), z ? FlowKt.onStart(FlowKt.callbackFlow(new QSFragmentComposeViewModelKt$mediaHostVisible$2(mediaHost2, continuation)), new QSFragmentComposeViewModelKt$mediaHostVisible$3(mediaHost2, continuation)) : FlowKt.flowOf(bool));
        this.shouldUpdateSquishinessOnMedia$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1 alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1 = new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1();
        VarHandle.storeStoreFence();
        this.qsMediaTranslationY$delegate = SnapshotStateKt.derivedStateOf(alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1);
        this.isEditing$delegate = hydrator.hydratedStateOf("isEditing", quickSettingsContainerViewModelCreate.editModeViewModel.isEditing);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda05 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(8);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.isNotTransitioning$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda05);
        Boolean boolValueOf3 = Boolean.valueOf(resources.getBoolean(R.bool.config_quickSettingsMediaLandscapeCollapsed));
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(configurationInteractorImpl.onAnyConfigurationChange, new QSFragmentComposeViewModel$special$$inlined$emitOnStart$1(2, null));
        QSFragmentComposeViewModel$special$$inlined$map$1 qSFragmentComposeViewModel$special$$inlined$map$12 = new QSFragmentComposeViewModel$special$$inlined$map$1(i);
        qSFragmentComposeViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        qSFragmentComposeViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.collapsedLandscapeMedia$delegate = hydrator.hydratedStateOf("collapsedLandscapeMedia", boolValueOf3, qSFragmentComposeViewModel$special$$inlined$map$12);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda06 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(9);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldApplySquishinessToMedia$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda06);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda07 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(10);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.mediaSquishiness$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda07);
        SnapshotStateKt.mutableStateOf$default(new Rect());
        SnapshotStateKt.mutableStateOf$default(bool);
        this.statusBarState$delegate = hydrator.hydratedStateOf("statusBarState", Integer.valueOf(statusBarStateControllerImpl.mState), FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new QSFragmentComposeViewModel$statusBarState$2(this, null)), new QSFragmentComposeViewModel$statusBarState$3(this, null)));
        SnapshotStateKt.mutableStateOf$default(0);
        this.isBypassEnabled$delegate = hydrator.hydratedStateOf("isBypassEnabled", deviceEntryBypassInteractor.isBypassEnabled);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda08 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(11);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        this.showCollapsedOnKeyguard$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda08);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda09 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(12);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        this.forceQs$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda09);
        QSFragmentComposeViewModel$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$$ExternalSyntheticLambda010 = new QSFragmentComposeViewModel$$ExternalSyntheticLambda0(4);
        qSFragmentComposeViewModel$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        this.alphaProgress$delegate = SnapshotStateKt.derivedStateOf(qSFragmentComposeViewModel$$ExternalSyntheticLambda010);
        Edge.Companion companion = Edge.Companion;
        this.isInBouncerTransit$delegate = hydrator.hydratedStateOf("isInBouncerTransit", bool, keyguardTransitionInteractor.isInTransition(Edge.Companion.m2319create((ContentKey) Overlays.Bouncer, (KeyguardState) null), Edge.Companion.create$default(null, KeyguardState.PRIMARY_BOUNCER, 1)));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.qqsBottomPadding$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.qsScrollHeight$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.proposedTranslation$delegate;
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.containerViewModel;
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append("Quick Settings state").println(":");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Boolean bool = (Boolean) this.isQsExpanded$delegate.getValue();
            bool.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSExpanded", bool);
            Boolean bool2 = (Boolean) this.isQsVisible$delegate.getValue();
            bool2.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSVisible", bool2);
            Boolean bool3 = (Boolean) this.isPanelExpanded$delegate.getValue();
            bool3.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isPanelExpanded", bool3);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSVisibleAndAnyShadeExpanded", Boolean.valueOf(isQsVisibleAndAnyShadeExpanded()));
            Boolean bool4 = (Boolean) this.isQsEnabled$delegate.getValue();
            bool4.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isQSEnabled", bool4);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isCustomizing", quickSettingsContainerViewModel.editModeViewModel.isEditing.$$delegate_0.getValue());
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "inFirstPage", Boolean.valueOf(this.inFirstPageViewModel.inFirstPage$receiver.inFirstPage$receiver.inFirstPage));
            Boolean bool5 = (Boolean) quickSettingsContainerViewModel.isBrightnessSliderVisible$delegate.getValue();
            bool5.booleanValue();
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isBrightnessSliderVisible", bool5);
            indentingPrintWriterAsIndenting.decreaseIndent();
            indentingPrintWriterAsIndenting.append("Expansion state").println(":");
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsExpansion", Float.valueOf(((Number) this.qsExpansion$delegate.getValue()).floatValue()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "panelExpansionFraction", Float.valueOf(((Number) this.panelExpansionFraction$delegate.getValue()).floatValue()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "squishinessFraction", Float.valueOf(((Number) this.squishinessFraction$delegate.getValue()).floatValue()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "proposedTranslation", Float.valueOf(((Number) parcelableSnapshotMutableState3.getValue()).floatValue()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "expansionState", getExpansionState());
                Boolean bool6 = (Boolean) this.forceQs$delegate.getValue();
                bool6.booleanValue();
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "forceQS", bool6);
                indentingPrintWriterAsIndenting.append("Derived values").println(":");
                indentingPrintWriterAsIndenting.increaseIndent();
                float f = 0.0f;
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "headerTranslation", Float.valueOf(((Boolean) this.isTransitioningToFullShade$delegate.getValue()).booleanValue() ? 0.0f : ((Number) parcelableSnapshotMutableState3.getValue()).floatValue()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "translationScaleY", Float.valueOf(getTranslationScaleY()));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "viewTranslationY", Float.valueOf(getViewTranslationY()));
                float translationScaleY = getTranslationScaleY() * (((Number) parcelableSnapshotMutableState.getValue()).intValue() + (((Number) parcelableSnapshotMutableState2.getValue()).intValue() - getQqsHeight()));
                int statusBarState = getStatusBarState();
                DerivedSnapshotState derivedSnapshotState = this.showCollapsedOnKeyguard$delegate;
                boolean z = true;
                if (statusBarState == 1 && !((Boolean) derivedSnapshotState.getValue()).booleanValue()) {
                    f = translationScaleY;
                }
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsScrollTranslationY", Float.valueOf(f));
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "viewAlpha", Float.valueOf(((Number) this.viewAlpha$delegate.getValue()).floatValue()));
                indentingPrintWriterAsIndenting.decreaseIndent();
                indentingPrintWriterAsIndenting.decreaseIndent();
                indentingPrintWriterAsIndenting.append("Shade state").println(":");
                indentingPrintWriterAsIndenting.increaseIndent();
                try {
                    Boolean bool7 = (Boolean) this.isStackScrollerOverscrolling$delegate.getValue();
                    bool7.booleanValue();
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "stackOverscrolling", bool7);
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "overscrollAmount", Integer.valueOf(((Number) this.overScrollAmount$delegate.getValue()).intValue()));
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "statusBarState", StatusBarState.toString(getStatusBarState()));
                    if (getStatusBarState() != 1) {
                        z = false;
                    }
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isKeyguardState", Boolean.valueOf(z));
                    Boolean bool8 = (Boolean) this.isSmallScreen$delegate.getValue();
                    bool8.booleanValue();
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isSmallScreen", bool8);
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "heightOverride", ((Number) this.heightOverride$delegate.getValue()).intValue() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsHeaderHeight", getQqsHeaderHeight() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsBottomPadding", ((Number) parcelableSnapshotMutableState.getValue()).intValue() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "isSplitShade", Boolean.valueOf(isInSplitShade()));
                    Boolean bool9 = (Boolean) derivedSnapshotState.getValue();
                    bool9.booleanValue();
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "showCollapsedOnKeyguard", bool9);
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsHeight", getQqsHeight() + "px");
                    DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsScrollHeight", ((Number) parcelableSnapshotMutableState2.getValue()).intValue() + "px");
                    indentingPrintWriterAsIndenting.decreaseIndent();
                    indentingPrintWriterAsIndenting.append("Media").println(":");
                    indentingPrintWriterAsIndenting.increaseIndent();
                    try {
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsMediaVisible", Boolean.valueOf(getQqsMediaVisible()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsMediaInRow", Boolean.valueOf(this.qqsMediaInRowViewModel.getShouldMediaShowInRow()));
                        Boolean bool10 = (Boolean) this.qsMediaVisible$delegate.getValue();
                        bool10.booleanValue();
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsMediaVisible", bool10);
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsMediaInRow", Boolean.valueOf(this.qsMediaInRowViewModel.getShouldMediaShowInRow()));
                        Boolean bool11 = (Boolean) this.collapsedLandscapeMedia$delegate.getValue();
                        bool11.booleanValue();
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "collapsedLandscapeMedia", bool11);
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qqsMediaExpansion", Float.valueOf(getQqsMediaExpansion()));
                        Boolean bool12 = (Boolean) this.shouldUpdateSquishinessOnMedia$delegate.getValue();
                        bool12.booleanValue();
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "shouldUpdateSquishinessOnMedia", bool12);
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "mediaSquishiness", Float.valueOf(((Number) this.mediaSquishiness$delegate.getValue()).floatValue()));
                        DumpUtilsKt.println(indentingPrintWriterAsIndenting, "qsMediaTranslationY", Float.valueOf(((Number) this.qsMediaTranslationY$delegate.getValue()).floatValue()));
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        } finally {
        }
    }

    public final float getAlphaProgress() {
        return ((Number) this.alphaProgress$delegate.getValue()).floatValue();
    }

    public final QSExpansionState getExpansionState() {
        return (QSExpansionState) this.expansionState$delegate.getValue();
    }

    public final int getQqsHeaderHeight() {
        return ((Number) this.qqsHeaderHeight$delegate.getValue()).intValue();
    }

    public final int getQqsHeight() {
        return ((Number) this.qqsHeight$delegate.getValue()).intValue();
    }

    public final float getQqsMediaExpansion() {
        return (this.qqsMediaInRowViewModel.getShouldMediaShowInRow() && ((Boolean) this.collapsedLandscapeMedia$delegate.getValue()).booleanValue()) ? 0.0f : 1.0f;
    }

    public final boolean getQqsMediaVisible() {
        return ((Boolean) this.qqsMediaVisible$delegate.getValue()).booleanValue();
    }

    public final int getStatusBarState() {
        return ((Number) this.statusBarState$delegate.getValue()).intValue();
    }

    public final float getTranslationScaleY() {
        return (((Number) this.qsExpansion$delegate.getValue()).floatValue() - 1) * (isInSplitShade() ? 1.0f : 0.1f);
    }

    public final float getViewTranslationY() {
        if (((Number) this.overScrollAmount$delegate.getValue()).intValue() != 0) {
            return ((Number) r0.getValue()).intValue();
        }
        if (getStatusBarState() == 1 && !((Boolean) this.showCollapsedOnKeyguard$delegate.getValue()).booleanValue()) {
            return getTranslationScaleY() * getQqsHeight();
        }
        if (((Boolean) this.isTransitioningToFullShade$delegate.getValue()).booleanValue()) {
            return 0.0f;
        }
        return ((Number) this.proposedTranslation$delegate.getValue()).floatValue();
    }

    public final boolean isEditing() {
        return ((Boolean) this.isEditing$delegate.getValue()).booleanValue();
    }

    public final boolean isInSplitShade() {
        return ((Boolean) this.isInSplitShade$delegate.getValue()).booleanValue();
    }

    public final boolean isQsVisibleAndAnyShadeExpanded() {
        return ((Boolean) this.isPanelExpanded$delegate.getValue()).booleanValue() && ((Boolean) this.isQsVisible$delegate.getValue()).booleanValue();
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
            boolean r0 = r5 instanceof com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$1 r0 = (com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$1 r0 = new com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L60
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            float r5 = r4.getQqsMediaExpansion()
            com.android.systemui.media.controls.ui.view.MediaHost r2 = r4.qqsMediaHost
            r2.setExpansion(r5)
            r2.setShowsOnlyActiveMedia(r3)
            r2.init(r3)
            r5 = 1065353216(0x3f800000, float:1.0)
            com.android.systemui.media.controls.ui.view.MediaHost r2 = r4.qsMediaHost
            r2.setExpansion(r5)
            r5 = 0
            r2.setShowsOnlyActiveMedia(r5)
            r2.init(r5)
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2 r5 = new com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L60
            return r1
        L60:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
