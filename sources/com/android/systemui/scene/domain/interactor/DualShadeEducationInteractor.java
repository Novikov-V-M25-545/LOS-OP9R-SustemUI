package com.android.systemui.scene.domain.interactor;

import android.util.Log;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.OverlayKey;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.data.repository.DualShadeEducationRepository;
import com.android.systemui.scene.domain.model.DualShadeEducationModel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DualShadeEducationInteractor extends ExclusiveActivatable implements CoreStartable {
    public final CoroutineScope backgroundScope;
    public final ParcelableSnapshotMutableState education$delegate = SnapshotStateKt.mutableStateOf$default(DualShadeEducationModel.None);
    public final DualShadeEducationRepository repository;
    public final SceneInteractor sceneInteractor;
    public final SelectedUserInteractor selectedUserInteractor;
    public final ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$1, reason: invalid class name */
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
            DualShadeEducationInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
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
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                    this.label = 1;
                    dualShadeEducationInteractor.getClass();
                    DualShadeEducationInteractor$hydrateRepository$2 dualShadeEducationInteractor$hydrateRepository$2 = new DualShadeEducationInteractor$hydrateRepository$2(dualShadeEducationInteractor, null);
                    if (Log.isLoggable("DualShadeEducation", 3)) {
                        Log.d("DualShadeEducation", "Monitoring selected user");
                    }
                    Object objCollectLatest = FlowKt.collectLatest(dualShadeEducationInteractor.selectedUserInteractor.selectedUser, new DualShadeEducationInteractor$repeatWhenUserSelected$3(null, dualShadeEducationInteractor$hydrateRepository$2), this);
                    if (objCollectLatest != coroutineSingletons) {
                        objCollectLatest = unit;
                    }
                    if (objCollectLatest != coroutineSingletons) {
                        objCollectLatest = unit;
                    }
                    if (objCollectLatest == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02982 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DualShadeEducationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02982(DualShadeEducationInteractor dualShadeEducationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dualShadeEducationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02982(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02982) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                DualShadeEducationInteractor dualShadeEducationInteractor = this.this$0;
                this.label = 1;
                dualShadeEducationInteractor.getClass();
                DualShadeEducationInteractor$showTooltipsAsNeeded$2 dualShadeEducationInteractor$showTooltipsAsNeeded$2 = new DualShadeEducationInteractor$showTooltipsAsNeeded$2(dualShadeEducationInteractor, null);
                if (Log.isLoggable("DualShadeEducation", 3)) {
                    Log.d("DualShadeEducation", "Monitoring dual shade mode");
                }
                ReadonlyStateFlow readonlyStateFlow = dualShadeEducationInteractor.shadeModeInteractor.shadeMode;
                DualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1 dualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1();
                dualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenDualShadeMode$$inlined$map$1), new DualShadeEducationInteractor$repeatWhenDualShadeMode$4(null, dualShadeEducationInteractor$showTooltipsAsNeeded$2), this);
                if (objCollectLatest != coroutineSingletons) {
                    objCollectLatest = unit;
                }
                if (objCollectLatest != coroutineSingletons) {
                    objCollectLatest = unit;
                }
                return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DualShadeEducationInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(DualShadeEducationInteractor.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C02982(DualShadeEducationInteractor.this, null), 3);
        }
    }

    public DualShadeEducationInteractor(CoroutineScope coroutineScope, SceneInteractor sceneInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, SelectedUserInteractor selectedUserInteractor, DualShadeEducationRepository dualShadeEducationRepository) {
        this.backgroundScope = coroutineScope;
        this.sceneInteractor = sceneInteractor;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.selectedUserInteractor = selectedUserInteractor;
        this.repository = dualShadeEducationRepository;
    }

    public static final Object access$repeatWhenOverlayShown(DualShadeEducationInteractor dualShadeEducationInteractor, OverlayKey overlayKey, Function1 function1, SuspendLambda suspendLambda) {
        if (Log.isLoggable("DualShadeEducation", 3)) {
            dualShadeEducationInteractor.getClass();
            BluetoothUtils$$ExternalSyntheticOutline0.m("Waiting for overlay ", overlayKey.debugName, " to be shown", "DualShadeEducation");
        }
        StateFlow stateFlow = dualShadeEducationInteractor.sceneInteractor.currentOverlays;
        DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1(0);
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$overlay$inlined = overlayKey;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1), new DualShadeEducationInteractor$repeatWhenOverlayShown$4(function1, overlayKey, null), suspendLambda);
        return objCollectLatest == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$repeatWhenTooltipStillNeedsToBeShown(DualShadeEducationInteractor dualShadeEducationInteractor, OverlayKey overlayKey, Function1 function1, SuspendLambda suspendLambda) {
        dualShadeEducationInteractor.getClass();
        if (Log.isLoggable("DualShadeEducation", 3)) {
            FragmentManagerViewModel$$ExternalSyntheticOutline0.m("Monitoring impressions for ", overlayKey.debugName, "DualShadeEducation");
        }
        DualShadeEducationInteractor$$ExternalSyntheticLambda0 dualShadeEducationInteractor$$ExternalSyntheticLambda0 = new DualShadeEducationInteractor$$ExternalSyntheticLambda0();
        dualShadeEducationInteractor$$ExternalSyntheticLambda0.f$0 = dualShadeEducationInteractor;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(dualShadeEducationInteractor$$ExternalSyntheticLambda0);
        DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1 = new DualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1(1);
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowSnapshotFlow;
        dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1.$overlay$inlined = overlayKey;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(dualShadeEducationInteractor$repeatWhenOverlayShown$$inlined$map$1), new DualShadeEducationInteractor$repeatWhenTooltipStillNeedsToBeShown$5(null, function1), suspendLambda);
        return objCollectLatest == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$showTooltip(com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor r7, com.android.compose.animation.scene.OverlayKey r8, com.android.compose.animation.scene.OverlayKey r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7.getClass()
            java.lang.String r0 = "Done waiting 5000ms, showing tooltip for "
            boolean r1 = r10 instanceof com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1
            if (r1 == 0) goto L18
            r1 = r10
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1 r1 = (com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.label = r2
            goto L1d
        L18:
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1 r1 = new com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$showTooltip$1
            r1.<init>(r7, r10)
        L1d:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            r5 = 3
            java.lang.String r6 = "DualShadeEducation"
            if (r3 == 0) goto L40
            if (r3 != r4) goto L38
            java.lang.Object r8 = r1.L$1
            r9 = r8
            com.android.compose.animation.scene.OverlayKey r9 = (com.android.compose.animation.scene.OverlayKey) r9
            java.lang.Object r8 = r1.L$0
            com.android.compose.animation.scene.OverlayKey r8 = (com.android.compose.animation.scene.OverlayKey) r8
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> La9
            goto L74
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = android.util.Log.isLoggable(r6, r5)     // Catch: java.util.concurrent.CancellationException -> La9
            if (r10 == 0) goto L64
            java.lang.String r8 = r8.debugName     // Catch: java.util.concurrent.CancellationException -> La9
            java.lang.String r10 = r9.debugName     // Catch: java.util.concurrent.CancellationException -> La9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> La9
            r3.<init>()     // Catch: java.util.concurrent.CancellationException -> La9
            r3.append(r8)     // Catch: java.util.concurrent.CancellationException -> La9
            java.lang.String r8 = " shown, waiting 5000ms before starting to educate about "
            r3.append(r8)     // Catch: java.util.concurrent.CancellationException -> La9
            r3.append(r10)     // Catch: java.util.concurrent.CancellationException -> La9
            java.lang.String r8 = r3.toString()     // Catch: java.util.concurrent.CancellationException -> La9
            android.util.Log.d(r6, r8)     // Catch: java.util.concurrent.CancellationException -> La9
        L64:
            r8 = 0
            r1.L$0 = r8     // Catch: java.util.concurrent.CancellationException -> La9
            r1.L$1 = r9     // Catch: java.util.concurrent.CancellationException -> La9
            r1.label = r4     // Catch: java.util.concurrent.CancellationException -> La9
            r3 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r1)     // Catch: java.util.concurrent.CancellationException -> La9
            if (r8 != r2) goto L74
            return r2
        L74:
            boolean r8 = android.util.Log.isLoggable(r6, r5)     // Catch: java.util.concurrent.CancellationException -> La9
            if (r8 == 0) goto L8b
            java.lang.String r8 = r9.debugName     // Catch: java.util.concurrent.CancellationException -> La9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> La9
            r10.<init>(r0)     // Catch: java.util.concurrent.CancellationException -> La9
            r10.append(r8)     // Catch: java.util.concurrent.CancellationException -> La9
            java.lang.String r8 = r10.toString()     // Catch: java.util.concurrent.CancellationException -> La9
            android.util.Log.d(r6, r8)     // Catch: java.util.concurrent.CancellationException -> La9
        L8b:
            com.android.systemui.scene.domain.model.DualShadeEducationModel r8 = com.android.systemui.scene.domain.model.DualShadeEducationModel.None     // Catch: java.util.concurrent.CancellationException -> La9
            r7.setEducation(r8)     // Catch: java.util.concurrent.CancellationException -> La9
            com.android.compose.animation.scene.OverlayKey r10 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade     // Catch: java.util.concurrent.CancellationException -> La9
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)     // Catch: java.util.concurrent.CancellationException -> La9
            if (r10 == 0) goto L9b
            com.android.systemui.scene.domain.model.DualShadeEducationModel r8 = com.android.systemui.scene.domain.model.DualShadeEducationModel.ForNotificationsShade     // Catch: java.util.concurrent.CancellationException -> La9
            goto La5
        L9b:
            com.android.compose.animation.scene.OverlayKey r10 = com.android.systemui.scene.shared.model.Overlays.QuickSettingsShade     // Catch: java.util.concurrent.CancellationException -> La9
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)     // Catch: java.util.concurrent.CancellationException -> La9
            if (r10 == 0) goto La5
            com.android.systemui.scene.domain.model.DualShadeEducationModel r8 = com.android.systemui.scene.domain.model.DualShadeEducationModel.ForQuickSettingsShade     // Catch: java.util.concurrent.CancellationException -> La9
        La5:
            r7.setEducation(r8)     // Catch: java.util.concurrent.CancellationException -> La9
            goto Lbd
        La9:
            boolean r8 = android.util.Log.isLoggable(r6, r5)
            if (r8 == 0) goto Lb8
            java.lang.String r8 = r9.debugName
            java.lang.String r9 = "Canceled education for "
            java.lang.String r10 = ", resetting state"
            com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0.m(r9, r8, r10, r6)
        Lb8:
            com.android.systemui.scene.domain.model.DualShadeEducationModel r8 = com.android.systemui.scene.domain.model.DualShadeEducationModel.None
            r7.setEducation(r8)
        Lbd:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.access$showTooltip(com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor, com.android.compose.animation.scene.OverlayKey, com.android.compose.animation.scene.OverlayKey, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$1 r0 = (com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$1 r0 = new com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2 r6 = new com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor$onActivated$2
            r2 = 0
            r6.<init>(r2)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setEducation(DualShadeEducationModel dualShadeEducationModel) {
        this.education$delegate.setValue(dualShadeEducationModel);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
