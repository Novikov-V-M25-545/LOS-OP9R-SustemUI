package com.android.systemui.shade.ui.viewmodel;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.qs.FooterActionsController;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.panels.domain.interactor.TileSquishinessInteractor;
import com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.logger.SceneLogger;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneDataSource;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeSceneContentViewModel extends ExclusiveActivatable {
    public static final MediaUiBehavior qqsMediaUiBehavior = new MediaUiBehavior(true, false, MediaCarouselVisibility.WhenAnyCardIsActive, null, 10);
    public FooterActionsController footerActionsController;
    public AtomicBoolean footerActionsControllerInitialized;
    public FooterActionsViewModel.Factory footerActionsViewModelFactory;
    public Hydrator hydrator;
    public ParcelableSnapshotMutableState isEmptySpaceClickable$delegate;
    public ParcelableSnapshotMutableState isQsEnabled$delegate;
    public ParcelableSnapshotMutableState isShadeBlurred$delegate;
    public ParcelableSnapshotMutableState isTransparencyEnabled$delegate;
    public CoroutineDispatcher mainDispatcher;
    public MediaCarouselInteractor mediaCarouselInteractor;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 mediaViewModelFactory;
    public MediaInRowInLandscapeViewModel qqsMediaInRowViewModel;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass122 qsContainerViewModelFactory;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass127 quickQuickSettingsViewModel;
    public SceneInteractor sceneInteractor;
    public ParcelableSnapshotMutableFloatState shadeBlurRadius$delegate;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass105 shadeHeaderViewModelFactory;
    public ParcelableSnapshotMutableState shadeMode$delegate;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public ParcelableSnapshotMutableState showMedia$delegate;
    public TileSquishinessInteractor tileSquishinessInteractor;
    public ParcelableSnapshotMutableState unfoldTranslationXForStartSide$delegate;

    /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$1, reason: invalid class name */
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
            ShadeSceneContentViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeSceneContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShadeSceneContentViewModel shadeSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeSceneContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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

        /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03402 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeSceneContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03402(ShadeSceneContentViewModel shadeSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeSceneContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03402(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C03402) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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

        /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeSceneContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2$3$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03412 implements FlowCollector {
                public /* synthetic */ ShadeSceneContentViewModel this$0;

                /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2$3$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ ShadeSceneContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(ShadeSceneContentViewModel shadeSceneContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = shadeSceneContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass1(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.invokeSuspend(unit);
                        return unit;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.sceneInteractor.snapToScene(SceneFamilies.Home, "Unfold while on notifications shade", true);
                        SceneInteractor sceneInteractor = this.this$0.sceneInteractor;
                        OverlayKey overlayKey = Overlays.NotificationsShade;
                        sceneInteractor.getClass();
                        if (SceneInteractor.validateOverlayChange$default(sceneInteractor, null, overlayKey, "Unfold while on notifications shade", 1)) {
                            SceneLogger.logOverlayChangeRequested$default(sceneInteractor.logger, null, overlayKey, "Unfold while on notifications shade", 1);
                            SceneDataSource.instantlyTransitionTo$default(sceneInteractor.repository, null, SetsKt.plus((Set) sceneInteractor.currentOverlays.getValue(), overlayKey), 1);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    ShadeSceneContentViewModel shadeSceneContentViewModel = this.this$0;
                    Object objWithContext = BuildersKt.withContext(shadeSceneContentViewModel.mainDispatcher, new AnonymousClass1(shadeSceneContentViewModel, null), continuation);
                    return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ShadeSceneContentViewModel shadeSceneContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeSceneContentViewModel;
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
            public final Object invokeSuspend(Object obj) {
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
                ShadeSceneContentViewModel shadeSceneContentViewModel = this.this$0;
                ReadonlyStateFlow readonlyStateFlow = shadeSceneContentViewModel.shadeModeInteractor.shadeMode;
                C03412 c03412 = new C03412();
                c03412.this$0 = shadeSceneContentViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                ShadeSceneContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1$2 shadeSceneContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1$2 = new ShadeSceneContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1$2();
                shadeSceneContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c03412;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(shadeSceneContentViewModel$onActivated$2$3$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ShadeSceneContentViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(ShadeSceneContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03402(ShadeSceneContentViewModel.this, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(ShadeSceneContentViewModel.this, null), 7);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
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
            boolean r0 = r5 instanceof com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$1 r0 = (com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$1 r0 = new com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$1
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
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2 r5 = new com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
