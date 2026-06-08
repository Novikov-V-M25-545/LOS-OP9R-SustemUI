package com.android.systemui.util.settings;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Trace;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SettingsProxy {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface CurrentUserIdProvider {
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass1(this.$name, this.$settingsObserver, continuation);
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
            SettingsProxy settingsProxy = SettingsProxy.this;
            settingsProxy.registerContentObserverSync(settingsProxy.getUriFor(this.$name), this.$settingsObserver);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass7(this.$uri, this.$notifyForDescendants, this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass7 anonymousClass7 = (AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass7.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy.this.registerContentObserverSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.SettingsProxy$registerContentObserverAsync$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(Uri uri, boolean z, ContentObserver contentObserver, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new AnonymousClass8(this.$uri, this.$notifyForDescendants, this.$settingsObserver, this.$registered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass8 anonymousClass8 = (AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass8.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SettingsProxy.this.registerContentObserverSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver);
            this.$registered.run();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.SettingsProxy$unregisterContentObserverAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08361 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08361(ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsProxy.this.new C08361(this.$settingsObserver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08361) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            SettingsProxy settingsProxy = SettingsProxy.this;
            ContentObserver contentObserver = this.$settingsObserver;
            this.label = 1;
            settingsProxy.getClass();
            SettingsProxy$$ExternalSyntheticLambda0 settingsProxy$$ExternalSyntheticLambda0 = new SettingsProxy$$ExternalSyntheticLambda0();
            settingsProxy$$ExternalSyntheticLambda0.f$0 = settingsProxy;
            settingsProxy$$ExternalSyntheticLambda0.f$1 = contentObserver;
            VarHandle.storeStoreFence();
            Object objExecuteOnSettingsScopeDispatcher$suspendImpl = SettingsProxy.executeOnSettingsScopeDispatcher$suspendImpl(settingsProxy, "unregisterContentObserver", settingsProxy$$ExternalSyntheticLambda0, this);
            if (objExecuteOnSettingsScopeDispatcher$suspendImpl != coroutineSingletons) {
                objExecuteOnSettingsScopeDispatcher$suspendImpl = unit;
            }
            return objExecuteOnSettingsScopeDispatcher$suspendImpl == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.Object executeOnSettingsScopeDispatcher$suspendImpl(com.android.systemui.util.settings.SettingsProxy r5, java.lang.String r6, kotlin.jvm.functions.Function0 r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.settings.SettingsProxy.executeOnSettingsScopeDispatcher$suspendImpl(com.android.systemui.util.settings.SettingsProxy, java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    ContentResolver getContentResolver();

    default int getInt(int i, String str) {
        String string = getString(str);
        if (string != null) {
            try {
                return Integer.parseInt(string);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    CoroutineScope getSettingsScope();

    String getString(String str);

    Uri getUriFor(String str);

    default void registerContentObserverAsync(String str, ContentObserver contentObserver) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-A", null, null, new AnonymousClass1(str, contentObserver, null), 6);
    }

    default void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        registerContentObserverSync(uri, false, contentObserver);
    }

    default void unregisterContentObserverAsync(ContentObserver contentObserver) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "unregisterContentObserverAsync", null, null, new C08361(contentObserver, null), 6);
    }

    default void unregisterContentObserverSync(ContentObserver contentObserver) {
        String str = Trace.isTagEnabled(4096L) ? "SP#unregisterObserver" : null;
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            getContentResolver().unregisterContentObserver(contentObserver);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    default void registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        CoroutineTracingKt.launchTraced$default(((GlobalSettingsImpl) this).mSettingsScope, "registerContentObserverAsync-G", null, null, new AnonymousClass7(uri, z, contentObserver, null), 6);
    }

    default void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        String str;
        if (Trace.isTagEnabled(4096L)) {
            str = "SP#registerObserver#[" + uri + "]";
        } else {
            str = null;
        }
        boolean z2 = str != null;
        if (z2) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            getContentResolver().registerContentObserver(uri, z, contentObserver);
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
