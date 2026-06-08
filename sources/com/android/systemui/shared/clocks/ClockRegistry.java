package com.android.systemui.shared.clocks;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Trace;
import android.provider.Settings;
import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListeners;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ThreadAssert;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClockRegistry {
    public String TAG;

    /* JADX INFO: renamed from: assert, reason: not valid java name */
    public ThreadAssert f57assert;
    public ConcurrentHashMap availableClocks;
    public CoroutineDispatcher bgDispatcher;
    public ClockMessageBuffers clockBuffers;
    public List clockChangeListeners;
    public Context context;
    public ClockRegistry$$ExternalSyntheticLambda0 endChangeTrace;
    public String fallbackClockId;
    public AtomicBoolean isClockChanged;
    public AtomicBoolean isClockListChanged;
    public AtomicBoolean isQueued;
    public boolean isRegistered;
    public Logger logger;
    public CoroutineDispatcher mainDispatcher;
    public int nextTraceCookie;
    public ClockRegistry$pluginListener$1 pluginListener;
    public PluginManager pluginManager;
    public ConcurrentHashMap replacementMap;
    public CoroutineScope scope;
    public ClockRegistry$settingObserver$1 settingObserver;
    public ClockSettings settings;
    public ClockRegistry$userSwitchObserver$1 userSwitchObserver;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ClockChangeListener {
        void onCurrentClockChanged();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockInfo {
        public final PluginLifecycleManager manager;
        public final ClockMetadata metadata;
        public ClockProvider provider;

        public ClockInfo(ClockMetadata clockMetadata, ClockProvider clockProvider, PluginLifecycleManager pluginLifecycleManager) {
            this.metadata = clockMetadata;
            this.provider = clockProvider;
            this.manager = pluginLifecycleManager;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClockInfo)) {
                return false;
            }
            ClockInfo clockInfo = (ClockInfo) obj;
            return Intrinsics.areEqual(this.metadata, clockInfo.metadata) && Intrinsics.areEqual(this.provider, clockInfo.provider) && Intrinsics.areEqual(this.manager, clockInfo.manager);
        }

        public final int hashCode() {
            int iHashCode = this.metadata.hashCode() * 31;
            ClockProvider clockProvider = this.provider;
            int iHashCode2 = (iHashCode + (clockProvider == null ? 0 : clockProvider.hashCode())) * 31;
            PluginLifecycleManager pluginLifecycleManager = this.manager;
            return iHashCode2 + (pluginLifecycleManager != null ? pluginLifecycleManager.hashCode() : 0);
        }

        public final String toString() {
            return "ClockInfo(metadata=" + this.metadata + ", provider=" + this.provider + ", manager=" + this.manager + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.clocks.ClockRegistry$createPreviewClockAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ ClockSettings $settings;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shared.clocks.ClockRegistry$createPreviewClockAsync$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $ctx;
            final /* synthetic */ ClockSettings $settings;
            int label;
            final /* synthetic */ ClockRegistry this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClockRegistry clockRegistry, ClockSettings clockSettings, Context context, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clockRegistry;
                this.$settings = clockSettings;
                this.$ctx = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$settings, this.$ctx, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ClockProvider clockProvider;
                PluginLifecycleManager pluginLifecycleManager;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ClockRegistry clockRegistry = this.this$0;
                ConcurrentHashMap concurrentHashMap = clockRegistry.availableClocks;
                ClockSettings clockSettings = this.$settings;
                Context context = this.$ctx;
                synchronized (concurrentHashMap) {
                    try {
                        ClockInfo clockInfo = (ClockInfo) clockRegistry.availableClocks.get(clockSettings.getClockId());
                        if (clockInfo != null && (pluginLifecycleManager = clockInfo.manager) != null) {
                            pluginLifecycleManager.loadPlugin();
                        }
                        ClockInfo clockInfo2 = (ClockInfo) clockRegistry.availableClocks.get(clockSettings.getClockId());
                        ClockController clockControllerCreateClock = (clockInfo2 == null || (clockProvider = clockInfo2.provider) == null) ? null : clockProvider.createClock(context, clockSettings);
                        clockRegistry.verifyLoadedProviders();
                        if (clockControllerCreateClock != null) {
                            return clockControllerCreateClock;
                        }
                        Logger logger = clockRegistry.logger;
                        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockRegistry$$ExternalSyntheticLambda1(7), null);
                        logMessageObtain.setStr1(clockSettings.getClockId());
                        logger.getBuffer().commit(logMessageObtain);
                        ClockController clockControllerCreateClock2 = clockRegistry.createClock(context, "DEFAULT");
                        clockControllerCreateClock2.getClass();
                        return clockControllerCreateClock2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ClockSettings clockSettings, Context context, Continuation continuation) {
            super(2, continuation);
            this.$settings = clockSettings;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ClockRegistry.this.new AnonymousClass2(this.$settings, this.$ctx, continuation);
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
            return BuildersKt.async(coroutineScope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new AnonymousClass1(ClockRegistry.this, this.$settings, this.$ctx, null));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.clocks.ClockRegistry$registerListeners$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07741 extends SuspendLambda implements Function2 {
        int label;

        public C07741(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockRegistry.this.new C07741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07741 c07741 = (C07741) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07741.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ClockRegistry.this.querySettings();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.clocks.ClockRegistry$triggerOnCurrentClockChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07751 extends SuspendLambda implements Function2 {
        int label;

        public C07751(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockRegistry.this.new C07751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07751 c07751 = (C07751) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07751.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ThreadAssert threadAssert = ClockRegistry.this.f57assert;
            Assert.isMainThread();
            ClockRegistry.this.isClockChanged.set(false);
            Iterator it = ClockRegistry.this.clockChangeListeners.iterator();
            while (it.hasNext()) {
                ((ClockChangeListener) it.next()).onCurrentClockChanged();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.clocks.ClockRegistry$verifyLoadedProviders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07761 extends SuspendLambda implements Function2 {
        int label;

        public C07761(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockRegistry.this.new C07761(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ClockRegistry clockRegistry = ClockRegistry.this;
            synchronized (clockRegistry.availableClocks) {
                try {
                    clockRegistry.isQueued.set(false);
                    ClockInfo clockInfo = (ClockInfo) clockRegistry.availableClocks.get(clockRegistry.getCurrentClockId());
                    if (clockInfo == null) {
                        Logger.i$default(clockRegistry.logger, "verifyLoadedProviders: currentClock=null", null, 2, null);
                        Iterator it = clockRegistry.availableClocks.entrySet().iterator();
                        while (it.hasNext()) {
                            PluginLifecycleManager pluginLifecycleManager = ((ClockInfo) ((Map.Entry) it.next()).getValue()).manager;
                            if (pluginLifecycleManager != null) {
                                pluginLifecycleManager.unloadPlugin();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    Logger.i$default(clockRegistry.logger, "verifyLoadedProviders: load currentClock", null, 2, null);
                    PluginLifecycleManager pluginLifecycleManager2 = clockInfo.manager;
                    if (pluginLifecycleManager2 != null) {
                        pluginLifecycleManager2.loadPlugin();
                    }
                    Iterator it2 = clockRegistry.availableClocks.entrySet().iterator();
                    while (it2.hasNext()) {
                        PluginLifecycleManager pluginLifecycleManager3 = ((ClockInfo) ((Map.Entry) it2.next()).getValue()).manager;
                        if (pluginLifecycleManager3 != null && !Intrinsics.areEqual(pluginLifecycleManager2, pluginLifecycleManager3)) {
                            pluginLifecycleManager3.unloadPlugin();
                        }
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final void access$onConnected(ClockRegistry clockRegistry, ClockInfo clockInfo) {
        boolean zAreEqual = Intrinsics.areEqual(clockRegistry.getCurrentClockId(), clockInfo.metadata.getClockId());
        Logger logger = clockRegistry.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), zAreEqual ? LogLevel.INFO : LogLevel.DEBUG, new ClockRegistry$$ExternalSyntheticLambda1(5), null);
        logMessageObtain.setStr1(clockInfo.metadata.getClockId());
        logMessageObtain.setStr2(String.valueOf(clockInfo.manager));
        logMessageObtain.setBool1(zAreEqual);
        logger.getBuffer().commit(logMessageObtain);
    }

    public static final void access$triggerOnAvailableClocksChanged(ClockRegistry clockRegistry) {
        if (clockRegistry.isClockListChanged.compareAndSet(false, true)) {
            BuildersKt.launch$default(clockRegistry.scope, clockRegistry.mainDispatcher, null, new ClockRegistry$triggerOnAvailableClocksChanged$1(clockRegistry, null), 2);
        }
    }

    public final void attachEndChangeTrace(ClockController clockController) {
        ClockRegistry$$ExternalSyntheticLambda0 clockRegistry$$ExternalSyntheticLambda0 = this.endChangeTrace;
        if (clockRegistry$$ExternalSyntheticLambda0 != null) {
            this.endChangeTrace = null;
            ClockEventListeners eventListeners = clockController.getEventListeners();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$onComplete = clockRegistry$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            eventListeners.attach(anonymousClass1);
        }
    }

    public final ClockController createClock(Context context, String str) {
        ClockProvider clockProvider;
        ClockSettings clockSettings = this.settings;
        ClockSettings clockSettings2 = clockSettings == null ? new ClockSettings(null, null, null, 7, null) : clockSettings;
        if (!Intrinsics.areEqual(str, clockSettings2.getClockId())) {
            clockSettings2 = ClockSettings.copy$default(clockSettings2, str, null, null, 6, null);
        }
        ClockInfo clockInfo = (ClockInfo) this.availableClocks.get(clockSettings2.getClockId());
        if (clockInfo == null || (clockProvider = clockInfo.provider) == null) {
            return null;
        }
        return clockProvider.createClock(context, clockSettings2);
    }

    public final ClockController createCurrentClock(Context context) {
        Logger logger = this.logger;
        String currentClockId = getCurrentClockId();
        if (currentClockId.length() == 0) {
            ClockController clockControllerCreateClock = createClock(context, "DEFAULT");
            clockControllerCreateClock.getClass();
            attachEndChangeTrace(clockControllerCreateClock);
            return clockControllerCreateClock;
        }
        ClockController clockControllerCreateClock2 = createClock(context, currentClockId);
        if (clockControllerCreateClock2 != null) {
            ClockRegistry$$ExternalSyntheticLambda1 clockRegistry$$ExternalSyntheticLambda1 = new ClockRegistry$$ExternalSyntheticLambda1(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockRegistry$$ExternalSyntheticLambda1, null);
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, currentClockId, logger, logMessageObtain);
            attachEndChangeTrace(clockControllerCreateClock2);
            return clockControllerCreateClock2;
        }
        if (this.availableClocks.containsKey(currentClockId)) {
            ClockRegistry$$ExternalSyntheticLambda1 clockRegistry$$ExternalSyntheticLambda12 = new ClockRegistry$$ExternalSyntheticLambda1(1);
            LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, clockRegistry$$ExternalSyntheticLambda12, null);
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain2, currentClockId, logger, logMessageObtain2);
            ClockController clockControllerCreateClock3 = createClock(context, "DEFAULT");
            clockControllerCreateClock3.getClass();
            verifyLoadedProviders();
            return clockControllerCreateClock3;
        }
        ClockRegistry$$ExternalSyntheticLambda1 clockRegistry$$ExternalSyntheticLambda13 = new ClockRegistry$$ExternalSyntheticLambda1(2);
        LogMessage logMessageObtain3 = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, clockRegistry$$ExternalSyntheticLambda13, null);
        ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain3, currentClockId, logger, logMessageObtain3);
        ClockController clockControllerCreateClock4 = createClock(context, "DEFAULT");
        clockControllerCreateClock4.getClass();
        attachEndChangeTrace(clockControllerCreateClock4);
        return clockControllerCreateClock4;
    }

    public final Object createPreviewClockAsync(Context context, ClockSettings clockSettings, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(clockSettings, context, null), continuation);
    }

    public final String getCurrentClockId() {
        String clockId;
        ClockSettings clockSettings = this.settings;
        return (clockSettings == null || (clockId = clockSettings.getClockId()) == null) ? this.fallbackClockId : clockId;
    }

    public final void querySettings() {
        String stringForUser;
        Assert.isNotMainThread();
        try {
            stringForUser = Settings.Secure.getStringForUser(this.context.getContentResolver(), "lock_screen_custom_clock_face", ActivityManager.getCurrentUser());
        } catch (Exception e) {
            this.logger.e("Failed to parse clock settings", e);
        }
        ClockSettings clockSettingsFromJson = stringForUser != null ? ClockSettings.Companion.fromJson(new JSONObject(stringForUser)) : null;
        if (Intrinsics.areEqual(this.settings, clockSettingsFromJson)) {
            return;
        }
        ClockSettings clockSettings = this.settings;
        String str = !Intrinsics.areEqual(clockSettings != null ? clockSettings.getClockId() : null, clockSettingsFromJson != null ? clockSettingsFromJson.getClockId() : null) ? ClockRegistryKt.TRACE_CLOCK_CHANGE : ClockRegistryKt.TRACE_STYLE_CHANGE;
        int i = this.nextTraceCookie;
        this.nextTraceCookie = i + 1;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Trace.beginAsyncSection(str, i);
        ClockRegistry$$ExternalSyntheticLambda0 clockRegistry$$ExternalSyntheticLambda0 = new ClockRegistry$$ExternalSyntheticLambda0();
        clockRegistry$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        clockRegistry$$ExternalSyntheticLambda0.f$1 = str;
        clockRegistry$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        this.endChangeTrace = clockRegistry$$ExternalSyntheticLambda0;
        this.settings = clockSettingsFromJson;
        verifyLoadedProviders();
        triggerOnCurrentClockChanged();
    }

    public final void registerListeners() {
        ClockRegistry$settingObserver$1 clockRegistry$settingObserver$1 = this.settingObserver;
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        this.pluginManager.addPluginListener(this.pluginListener, ClockProviderPlugin.class, true);
        BuildersKt.launch$default(this.scope, this.bgDispatcher, null, new C07741(null), 2);
        this.context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("lock_screen_custom_clock_face"), false, clockRegistry$settingObserver$1, -1);
        ActivityManager.getService().registerUserSwitchObserver(this.userSwitchObserver, this.TAG);
    }

    public final void triggerOnCurrentClockChanged() {
        if (this.isClockChanged.compareAndSet(false, true)) {
            BuildersKt.launch$default(this.scope, this.mainDispatcher, null, new C07751(null), 2);
        }
    }

    public final void verifyLoadedProviders() {
        if (this.isQueued.compareAndSet(false, true)) {
            BuildersKt.launch$default(this.scope, this.bgDispatcher, null, new C07761(null), 2);
        } else {
            Logger.v$default(this.logger, "verifyLoadedProviders: shouldSchedule=false", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.clocks.ClockRegistry$attachEndChangeTrace$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ClockEventListener {
        public /* synthetic */ ClockRegistry$$ExternalSyntheticLambda0 $onComplete;

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
        public final void onChangeComplete() {
            this.$onComplete.invoke();
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
        /* JADX INFO: renamed from: onBoundsChanged-6Tt3RLE */
        public final void mo861onBoundsChanged6Tt3RLE(long j, boolean z) {
        }

        @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListener
        /* JADX INFO: renamed from: onMaxSizeChanged-wKagnMU */
        public final void mo862onMaxSizeChangedwKagnMU(long j, boolean z) {
        }
    }
}
