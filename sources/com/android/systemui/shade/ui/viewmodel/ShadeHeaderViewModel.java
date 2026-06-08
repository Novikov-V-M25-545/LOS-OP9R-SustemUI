package com.android.systemui.shade.ui.viewmodel;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.battery.BatteryMeterViewController;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.PrivacyChipInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.phone.domain.interactor.ShadeDarkIconInteractorImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderViewModel extends ExclusiveActivatable {
    public final ActivityStarter activityStarter;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass106 batteryViewModelFactory;
    public final ClockInteractor clockInteractor;
    public final DualShadeEducationInteractor dualShadeEducationInteractor;
    public final Hydrator hydrator;
    public final ParcelableSnapshotMutableState isLocationIndicationEnabled$delegate;
    public final ParcelableSnapshotMutableState isMicCameraIndicationEnabled$delegate;
    public final DerivedSnapshotState isPrivacyChipVisible$delegate;
    public final ParcelableSnapshotMutableState isShadeAreaDark$delegate;
    public final ParcelableSnapshotMutableState isSingleCarrier$delegate;
    public final ParcelableSnapshotMutableState longerDateText$delegate;
    public final MobileIconsViewModel mobileIconsViewModel;
    public final ParcelableSnapshotMutableState mobileSubIds$delegate;
    public final PrivacyChipInteractor privacyChipInteractor;
    public final ParcelableSnapshotMutableState privacyItems$delegate;
    public final SceneInteractor sceneInteractor;
    public final ShadeInteractor shadeInteractor;
    public final ShadeModeInteractorImpl shadeModeInteractor;
    public final ParcelableSnapshotMutableState shorterDateText$delegate;
    public final StatusBarIconController statusBarIconController;
    public final ParcelableSnapshotMutableState useDesktopStatusBar$delegate;

    /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$1, reason: invalid class name */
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
            ShadeHeaderViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeHeaderViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShadeHeaderViewModel shadeHeaderViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeHeaderViewModel;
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ShadeHeaderViewModel.this.new AnonymousClass2(continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(ShadeHeaderViewModel.this, null), 7);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public ShadeHeaderViewModel(ActivityStarter activityStarter, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, ShadeDarkIconInteractorImpl shadeDarkIconInteractorImpl, MobileIconsInteractor mobileIconsInteractor, MobileIconsViewModel mobileIconsViewModel, PrivacyChipInteractor privacyChipInteractor, ClockInteractor clockInteractor, BatteryMeterViewController.Factory factory, StatusBarIconController statusBarIconController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass106 anonymousClass106, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass107 anonymousClass107, KairosNetwork kairosNetwork, Lazy lazy, DualShadeEducationInteractor dualShadeEducationInteractor, DesktopInteractor desktopInteractor) {
        this.activityStarter = activityStarter;
        this.sceneInteractor = sceneInteractor;
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.mobileIconsViewModel = mobileIconsViewModel;
        this.privacyChipInteractor = privacyChipInteractor;
        this.clockInteractor = clockInteractor;
        this.statusBarIconController = statusBarIconController;
        this.batteryViewModelFactory = anonymousClass106;
        this.dualShadeEducationInteractor = dualShadeEducationInteractor;
        Hydrator hydrator = new Hydrator("ShadeHeaderViewModel.hydrator", null);
        this.hydrator = hydrator;
        this.isShadeAreaDark$delegate = hydrator.hydratedStateOf("isShadeAreaDark", ShadeHeaderViewModel$isShadeAreaDark$2.INSTANCE, shadeDarkIconInteractorImpl.isShadeAreaDark);
        this.isSingleCarrier$delegate = hydrator.hydratedStateOf("isSingleCarrier", mobileIconsInteractor.isSingleCarrier().getValue(), mobileIconsInteractor.isSingleCarrier());
        EmptyList emptyList = EmptyList.INSTANCE;
        Flow filteredSubscriptions = mobileIconsInteractor.getFilteredSubscriptions();
        ShadeHeaderViewModel$special$$inlined$map$1 shadeHeaderViewModel$special$$inlined$map$1 = new ShadeHeaderViewModel$special$$inlined$map$1();
        shadeHeaderViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = filteredSubscriptions;
        VarHandle.storeStoreFence();
        this.mobileSubIds$delegate = hydrator.hydratedStateOf("mobileSubIds", emptyList, shadeHeaderViewModel$special$$inlined$map$1);
        this.privacyItems$delegate = hydrator.hydratedStateOf("privacyItems", privacyChipInteractor.privacyItems);
        this.isMicCameraIndicationEnabled$delegate = hydrator.hydratedStateOf("isMicCameraIndicationEnabled", privacyChipInteractor.isMicCameraIndicationEnabled);
        this.isLocationIndicationEnabled$delegate = hydrator.hydratedStateOf("isLocationIndicationEnabled", privacyChipInteractor.isLocationIndicationEnabled);
        ShadeHeaderViewModel$$ExternalSyntheticLambda0 shadeHeaderViewModel$$ExternalSyntheticLambda0 = new ShadeHeaderViewModel$$ExternalSyntheticLambda0(0);
        shadeHeaderViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isPrivacyChipVisible$delegate = SnapshotStateKt.derivedStateOf(shadeHeaderViewModel$$ExternalSyntheticLambda0);
        ShadeHeaderViewModel$$ExternalSyntheticLambda0 shadeHeaderViewModel$$ExternalSyntheticLambda02 = new ShadeHeaderViewModel$$ExternalSyntheticLambda0(1);
        shadeHeaderViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        SnapshotStateKt.derivedStateOf(shadeHeaderViewModel$$ExternalSyntheticLambda02);
        ChannelFlowTransformLatest channelFlowTransformLatest = clockInteractor.longerDateFormat;
        ReadonlyStateFlow readonlyStateFlow = clockInteractor.currentTime;
        this.longerDateText$delegate = hydrator.hydratedStateOf("longerDateText", "", FlowKt.flowCombine(channelFlowTransformLatest, readonlyStateFlow, new ShadeHeaderViewModel$longerDateText$2(3, null)));
        this.shorterDateText$delegate = hydrator.hydratedStateOf("shorterDateText", "", FlowKt.flowCombine(clockInteractor.shorterDateFormat, readonlyStateFlow, new ShadeHeaderViewModel$shorterDateText$2(3, null)));
        this.useDesktopStatusBar$delegate = hydrator.hydratedStateOf("useDesktopStatusBar", desktopInteractor.useDesktopStatusBar.$$delegate_0.getValue(), desktopInteractor.useDesktopStatusBar);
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
            boolean r0 = r5 instanceof com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$1 r0 = (com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$1 r0 = new com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$1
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
            com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$2 r5 = new com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$onActivated$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
