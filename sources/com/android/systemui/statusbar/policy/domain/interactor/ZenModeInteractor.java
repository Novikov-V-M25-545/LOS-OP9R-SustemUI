package com.android.systemui.statusbar.policy.domain.interactor;

import android.content.Context;
import android.media.AudioSystem;
import android.service.notification.Condition;
import android.util.Log;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl;
import com.android.settingslib.notification.modes.ZenIconLoader;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.notification.modes.ZenModesBackend;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ZenModeInteractor {
    public final Flow areNotificationsHiddenInShade;
    public final CoroutineDispatcher bgDispatcher;
    public final Context context;
    public final ReadonlyStateFlow dndMode;
    public final ZenIconLoader iconLoader;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isZenAvailable;
    public final Flow mainActiveMode;
    public final ReadonlyStateFlow modes;
    public final Lazy modesHidingNotifications$delegate;
    public final NotificationSettingsRepository notificationSettingsRepository;
    public final Map zenModeByStreamPredicates;
    public final ZenModeRepositoryImpl zenModeRepository;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$buildActiveZenModes$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ZenModeInteractor.this.buildActiveZenModes(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$getModeIcon$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C08031(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ZenModeInteractor.this.getModeIcon(null, this);
        }
    }

    public ZenModeInteractor(Context context, ZenModeRepositoryImpl zenModeRepositoryImpl, NotificationSettingsRepository notificationSettingsRepository, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, ZenIconLoader zenIconLoader, DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl, UserSetupRepositoryImpl userSetupRepositoryImpl) {
        this.context = context;
        this.zenModeRepository = zenModeRepositoryImpl;
        this.notificationSettingsRepository = notificationSettingsRepository;
        this.bgDispatcher = coroutineDispatcher;
        this.iconLoader = zenIconLoader;
        final int i = 0;
        final int i2 = 1;
        final int i3 = 2;
        this.zenModeByStreamPredicates = MapsKt.mapOf(new Pair(3, new Function1() { // from class: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ZenMode zenMode = (ZenMode) obj;
                switch (i) {
                    case 0:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategoryMedia() == 2);
                    case 1:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategoryAlarms() == 2);
                    default:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategorySystem() == 2);
                }
            }
        }), new Pair(4, new Function1() { // from class: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ZenMode zenMode = (ZenMode) obj;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategoryMedia() == 2);
                    case 1:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategoryAlarms() == 2);
                    default:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategorySystem() == 2);
                }
            }
        }), new Pair(1, new Function1() { // from class: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ZenMode zenMode = (ZenMode) obj;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategoryMedia() == 2);
                    case 1:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategoryAlarms() == 2);
                    default:
                        return Boolean.valueOf(zenMode.getPolicy().getPriorityCategorySystem() == 2);
                }
            }
        }));
        this.isZenAvailable = FlowKt.flowCombine(deviceProvisioningRepositoryImpl.isDeviceProvisioned, userSetupRepositoryImpl.isUserSetUp, new ZenModeInteractor$isZenAvailable$1(3, null));
        StateFlow stateFlow = (StateFlow) zenModeRepositoryImpl.globalZenMode$delegate.getValue();
        ZenModeInteractor$special$$inlined$map$1 zenModeInteractor$special$$inlined$map$1 = new ZenModeInteractor$special$$inlined$map$1(i);
        zenModeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.areNotificationsHiddenInShade = FlowKt.distinctUntilChanged(FlowKt.flowCombine(FlowKt.distinctUntilChanged(zenModeInteractor$special$$inlined$map$1), zenModeRepositoryImpl.getConsolidatedNotificationPolicy(), new ZenModeInteractor$areNotificationsHiddenInShade$1(3, null)));
        ReadonlyStateFlow readonlyStateFlow = zenModeRepositoryImpl.modes;
        this.modes = readonlyStateFlow;
        ZenModeInteractor$special$$inlined$map$2 zenModeInteractor$special$$inlined$map$2 = new ZenModeInteractor$special$$inlined$map$2(i);
        zenModeInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.dndMode = FlowKt.stateIn(zenModeInteractor$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.Eagerly, null);
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = new ZenModeInteractor$special$$inlined$map$3(i);
        zenModeInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlow;
        zenModeInteractor$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowOn(zenModeInteractor$special$$inlined$map$3, coroutineDispatcher));
        ZenModeInteractor$special$$inlined$map$1 zenModeInteractor$special$$inlined$map$12 = new ZenModeInteractor$special$$inlined$map$1(i2);
        zenModeInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.mainActiveMode = FlowKt.distinctUntilChanged(zenModeInteractor$special$$inlined$map$12);
        ZenModeInteractor$$ExternalSyntheticLambda3 zenModeInteractor$$ExternalSyntheticLambda3 = new ZenModeInteractor$$ExternalSyntheticLambda3();
        zenModeInteractor$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.modesHidingNotifications$delegate = LazyKt__LazyJVMKt.lazy(zenModeInteractor$$ExternalSyntheticLambda3);
    }

    public final void activateMode(ZenMode zenMode) {
        boolean zIsManualDnd = zenMode.isManualDnd();
        ZenModeRepositoryImpl zenModeRepositoryImpl = this.zenModeRepository;
        Duration durationOfMinutes = null;
        if (!zIsManualDnd) {
            zenModeRepositoryImpl.activateMode(zenMode, null);
            return;
        }
        int zenDuration = getZenDuration();
        if (zenDuration == -1) {
            Log.e("ZenModeInteractor", "Interactor cannot handle showing the zen duration prompt. Please use EnableZenModeDialog when this setting is active.");
        } else if (zenDuration != 0) {
            durationOfMinutes = Duration.ofMinutes(getZenDuration());
        }
        zenModeRepositoryImpl.activateMode(zenMode, durationOfMinutes);
    }

    /* JADX INFO: renamed from: activeModesBlockingStream-tLTdkI8, reason: not valid java name */
    public final Flow m2597activeModesBlockingStreamtLTdkI8(int i) {
        Function1 function1 = (Function1) this.zenModeByStreamPredicates.get(Integer.valueOf(i));
        if (function1 == null) {
            Set set = AudioStream.supportedStreamTypes;
            throw new IllegalArgumentException(TextUndoManager$$ExternalSyntheticOutline0.m(AudioSystem.streamToString(i), " is unsupported. Use canBeBlockedByZenMode to check if the stream can be affected by the Zen Mode.").toString());
        }
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = new ZenModeInteractor$special$$inlined$map$3(1);
        zenModeInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = this.modes;
        zenModeInteractor$special$$inlined$map$3.this$0 = function1;
        VarHandle.storeStoreFence();
        ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$32 = new ZenModeInteractor$special$$inlined$map$3(2);
        zenModeInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = zenModeInteractor$special$$inlined$map$3;
        zenModeInteractor$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(zenModeInteractor$special$$inlined$map$32, this.bgDispatcher));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[LOOP:0: B:28:0x00b4->B:30:0x00ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object buildActiveZenModes(java.util.List r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.buildActiveZenModes(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void deactivateMode(ZenMode zenMode) {
        ZenModesBackend zenModesBackend = this.zenModeRepository.backend;
        zenModesBackend.getClass();
        if (zenMode.isManualDnd()) {
            zenModesBackend.mNotificationManager.setZenMode(0, null, "ZenModeBackend", true);
        } else {
            zenModesBackend.mNotificationManager.setAutomaticZenRuleState(zenMode.mId, new Condition(zenMode.mRule.getConditionId(), "", 0, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getModeIcon(com.android.settingslib.notification.modes.ZenMode r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.getModeIcon(com.android.settingslib.notification.modes.ZenMode, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final int getZenDuration() {
        return ((Number) this.notificationSettingsRepository.zenDuration.$$delegate_0.getValue()).intValue();
    }

    public final boolean shouldAskForZenDuration(ZenMode zenMode) {
        return zenMode.isManualDnd() && getZenDuration() == -1;
    }
}
