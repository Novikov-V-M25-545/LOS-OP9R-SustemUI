package com.android.systemui.accessibility.data.repository;

import android.hardware.display.ColorDisplayManager;
import android.os.UserHandle;
import com.android.systemui.accessibility.data.model.NightDisplayState;
import com.android.systemui.dagger.NightDisplayListenerModule$Builder;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import com.android.systemui.util.kotlin.LocationControllerExtKt;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NightDisplayRepository {
    public final CoroutineContext bgCoroutineContext;
    public final UserScopedService colorDisplayManagerUserScopedService;
    public final GlobalSettings globalSettings;
    public final Flow isForceAutoModeAvailable;
    public final LocationController locationController;
    public final NightDisplayListenerModule$Builder nightDisplayListenerBuilder;
    public final CoroutineScope scope;
    public final SecureSettings secureSettings;
    public final Map stateFlowUserMap = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.NightDisplayRepository$setNightDisplayActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $activated;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserHandle userHandle, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
            this.$activated = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NightDisplayRepository.this.new AnonymousClass2(this.$user, this.$activated, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((ColorDisplayManager) ((UserScopedServiceImpl) NightDisplayRepository.this.colorDisplayManagerUserScopedService).forUser(this.$user)).setNightDisplayActivated(this.$activated);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.NightDisplayRepository$setNightDisplayAutoMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05742 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $autoMode;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05742(UserHandle userHandle, int i, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
            this.$autoMode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NightDisplayRepository.this.new C05742(this.$user, this.$autoMode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C05742 c05742 = (C05742) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c05742.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((ColorDisplayManager) ((UserScopedServiceImpl) NightDisplayRepository.this.colorDisplayManagerUserScopedService).forUser(this.$user)).setNightDisplayAutoMode(this.$autoMode);
            return Unit.INSTANCE;
        }
    }

    public NightDisplayRepository(CoroutineContext coroutineContext, CoroutineScope coroutineScope, GlobalSettings globalSettings, SecureSettings secureSettings, NightDisplayListenerModule$Builder nightDisplayListenerModule$Builder, UserScopedService userScopedService, LocationController locationController) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.globalSettings = globalSettings;
        this.secureSettings = secureSettings;
        this.nightDisplayListenerBuilder = nightDisplayListenerModule$Builder;
        this.colorDisplayManagerUserScopedService = userScopedService;
        this.locationController = locationController;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(globalSettings, "night_display_forced_auto_mode_available"), new NightDisplayRepository$isForceAutoModeAvailable$1(2, null));
        NightDisplayRepository$special$$inlined$map$1 nightDisplayRepository$special$$inlined$map$1 = new NightDisplayRepository$special$$inlined$map$1();
        nightDisplayRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        nightDisplayRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isForceAutoModeAvailable = FlowKt.distinctUntilChanged(nightDisplayRepository$special$$inlined$map$1);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.accessibility.data.model.NightDisplayState initialState(android.os.UserHandle r9) {
        /*
            r8 = this;
            com.android.systemui.user.utils.UserScopedService r0 = r8.colorDisplayManagerUserScopedService
            com.android.systemui.user.utils.UserScopedServiceImpl r0 = (com.android.systemui.user.utils.UserScopedServiceImpl) r0
            java.lang.Object r0 = r0.forUser(r9)
            android.hardware.display.ColorDisplayManager r0 = (android.hardware.display.ColorDisplayManager) r0
            com.android.systemui.accessibility.data.model.NightDisplayState r1 = new com.android.systemui.accessibility.data.model.NightDisplayState
            int r2 = r0.getNightDisplayAutoMode()
            boolean r3 = r0.isNightDisplayActivated()
            java.time.LocalTime r4 = r0.getNightDisplayCustomStartTime()
            java.time.LocalTime r5 = r0.getNightDisplayCustomEndTime()
            com.android.systemui.util.settings.GlobalSettings r0 = r8.globalSettings
            com.android.systemui.util.settings.GlobalSettingsImpl r0 = (com.android.systemui.util.settings.GlobalSettingsImpl) r0
            android.content.ContentResolver r0 = r0.mContentResolver
            java.lang.String r6 = "night_display_forced_auto_mode_available"
            java.lang.String r0 = android.provider.Settings.Global.getString(r0, r6)
            java.lang.String r6 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L44
            int r9 = r9.getIdentifier()
            com.android.systemui.util.settings.SecureSettings r0 = r8.secureSettings
            r6 = -1
            java.lang.String r7 = "night_display_auto_mode"
            int r9 = r0.getIntForUser(r6, r7, r9)
            if (r9 != r6) goto L44
            r9 = 1
        L42:
            r6 = r9
            goto L46
        L44:
            r9 = 0
            goto L42
        L46:
            com.android.systemui.statusbar.policy.LocationController r8 = r8.locationController
            com.android.systemui.statusbar.policy.LocationControllerImpl r8 = (com.android.systemui.statusbar.policy.LocationControllerImpl) r8
            boolean r7 = r8.isLocationEnabled()
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.NightDisplayRepository.initialState(android.os.UserHandle):com.android.systemui.accessibility.data.model.NightDisplayState");
    }

    public final Flow nightDisplayState(UserHandle userHandle) {
        Flow flowFlowOf;
        Object obj = this.stateFlowUserMap.get(Integer.valueOf(userHandle.getIdentifier()));
        if (obj != null) {
            return (Flow) obj;
        }
        CallbackFlowBuilder callbackFlowBuilderCallbackFlow = FlowKt.callbackFlow(new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1(this, userHandle, null));
        if (userHandle.getIdentifier() == -10000) {
            flowFlowOf = FlowKt.flowOf(Boolean.TRUE);
        } else {
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(this.secureSettings, userHandle.getIdentifier(), "night_display_auto_mode"), new NightDisplayRepository$isDisplayAutoModeRawNotSet$1(2, null));
            NightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1 nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1 = new NightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1();
            nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
            nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1.this$0 = this;
            nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1.$userHandle$inlined = userHandle;
            VarHandle.storeStoreFence();
            flowFlowOf = nightDisplayRepository$isDisplayAutoModeRawNotSet$$inlined$map$1;
        }
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(this.isForceAutoModeAvailable, FlowKt.distinctUntilChanged(flowFlowOf), new NightDisplayRepository$shouldForceAutoMode$1(3, null));
        NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1 nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1 = new NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1(0);
        nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1IsLocationEnabledFlow = LocationControllerExtKt.isLocationEnabledFlow(this.locationController);
        NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1 nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$12 = new NightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1(1);
        nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1IsLocationEnabledFlow;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.buffer$default(FlowKt.runningFold(FlowKt.merge(callbackFlowBuilderCallbackFlow, nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$1, nightDisplayRepository$nightDisplayState$lambda$2$$inlined$map$12), initialState(userHandle), new NightDisplayRepository$nightDisplayState$1$3(3, null)), -1, 2), new NightDisplayRepository$nightDisplayState$1$4(this, userHandle, null)), this.bgCoroutineContext), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new NightDisplayState(0, true, null, null, false, false));
    }

    public final Object setNightDisplayActivated(boolean z, UserHandle userHandle, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.bgCoroutineContext, new AnonymousClass2(userHandle, z, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final Object setNightDisplayAutoMode(UserHandle userHandle, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.bgCoroutineContext, new C05742(userHandle, 1, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
