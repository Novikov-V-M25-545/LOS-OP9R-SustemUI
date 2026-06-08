package com.android.systemui.util.settings;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Trace;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.dagger.SystemUIModule$$ExternalSyntheticLambda0;
import com.android.systemui.qs.ReduceBrightColorsControllerImpl;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.util.settings.SettingsProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface UserSettingsProxy extends SettingsProxy {

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass1(this.$uri, this.$settingsObserver, continuation);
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
            UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
            userSettingsProxy.registerContentObserverForUserSync(this.$uri, false, this.$settingsObserver, userSettingsProxy.getUserId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Uri uri, boolean z, ContentObserver contentObserver, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass2(this.$uri, this.$notifyForDescendants, this.$settingsObserver, continuation);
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
            UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
            userSettingsProxy.registerContentObserverForUserSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver, userSettingsProxy.getUserId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08371 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08371(String str, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new C08371(this.$name, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C08371 c08371 = (C08371) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c08371.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
                userSettingsProxy.registerContentObserverForUserSync(userSettingsProxy.getUriFor(this.$name), false, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("registerContentObserverForUserAsync-A, name: ", this.$name), e);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08382 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08382(Uri uri, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new C08382(this.$uri, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C08382 c08382 = (C08382) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c08382.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy.this.registerContentObserverForUserSync(this.$uri, false, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException("registerContentObserverForUserAsync-B, uri: " + this.$uri, e);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $registered;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Uri uri, ContentObserver contentObserver, int i, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
            this.$registered = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass3(this.$uri, this.$settingsObserver, this.$userHandle, this.$registered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy.this.registerContentObserverForUserSync(this.$uri, false, this.$settingsObserver, this.$userHandle);
                this.$registered.run();
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException("registerContentObserverForUserAsync-C, uri: " + this.$uri, e);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $name;
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$name = str;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass4(this.$name, this.$notifyForDescendants, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy userSettingsProxy = UserSettingsProxy.this;
                userSettingsProxy.registerContentObserverForUserSync(userSettingsProxy.getUriFor(this.$name), this.$notifyForDescendants, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("registerContentObserverForUserAsync-D, name: ", this.$name), e);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.settings.UserSettingsProxy$registerContentObserverForUserAsync$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $notifyForDescendants;
        final /* synthetic */ ContentObserver $settingsObserver;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ int $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Uri uri, boolean z, ContentObserver contentObserver, int i, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$notifyForDescendants = z;
            this.$settingsObserver = contentObserver;
            this.$userHandle = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSettingsProxy.this.new AnonymousClass5(this.$uri, this.$notifyForDescendants, this.$settingsObserver, this.$userHandle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass5 anonymousClass5 = (AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass5.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                UserSettingsProxy.this.registerContentObserverForUserSync(this.$uri, this.$notifyForDescendants, this.$settingsObserver, this.$userHandle);
                return Unit.INSTANCE;
            } catch (SecurityException e) {
                throw new SecurityException("registerContentObserverForUserAsync-E, uri: " + this.$uri, e);
            }
        }
    }

    default boolean getBoolForUser(int i, String str, boolean z) {
        return getIntForUser(z ? 1 : 0, str, i) != 0;
    }

    SettingsProxy.CurrentUserIdProvider getCurrentUserProvider();

    @Override // com.android.systemui.util.settings.SettingsProxy
    default int getInt(int i, String str) {
        return getIntForUser(i, str, getUserId());
    }

    default int getIntForUser(int i, String str, int i2) {
        String stringForUser = getStringForUser(i2, str);
        if (stringForUser != null) {
            try {
                return Integer.parseInt(stringForUser);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    default int getRealUserHandle(int i) {
        return i != -2 ? i : ((UserTrackerImpl) ((SystemUIModule$$ExternalSyntheticLambda0) getCurrentUserProvider()).f$0).getUserId();
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default String getString(String str) {
        return getStringForUser(getUserId(), str);
    }

    String getStringForUser(int i, String str);

    default int getUserId() {
        return getContentResolver().getUserId();
    }

    default boolean putInt(int i, String str) {
        return putIntForUser(i, str, getUserId());
    }

    default boolean putIntForUser(int i, String str, int i2) {
        return putStringForUser(i2, str, String.valueOf(i));
    }

    boolean putStringForUser(int i, String str, String str2);

    /* JADX WARN: Multi-variable type inference failed */
    default void registerContentObserverAsync(Uri uri, NotificationLockscreenUserManagerImpl.AnonymousClass5 anonymousClass5) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverAsync-A", null, null, new AnonymousClass1(uri, anonymousClass5, null), 6);
    }

    default void registerContentObserverForUserAsync(String str, ContentObserver contentObserver) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-A", null, null, new C08371(str, contentObserver, -1, null), 6);
    }

    default void registerContentObserverForUserSync(String str, ContentObserver contentObserver, int i) {
        registerContentObserverForUserSync(getUriFor(str), false, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default void registerContentObserverSync(Uri uri, ContentObserver contentObserver) {
        registerContentObserverForUserSync(uri, false, contentObserver, getUserId());
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default void registerContentObserverAsync(Uri uri, boolean z, ContentObserver contentObserver) {
        CoroutineTracingKt.launchTraced$default(((SystemSettingsImpl) this).mSettingsScope, "registerContentObserverAsync-B", null, null, new AnonymousClass2(uri, false, contentObserver, null), 6);
    }

    default void registerContentObserverForUserAsync(Uri uri, DozeParameters.SettingsObserver settingsObserver) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-B", null, null, new C08382(uri, settingsObserver, -1, null), 6);
    }

    default void registerContentObserverForUserAsync(Uri uri, ContentObserver contentObserver, int i, Runnable runnable) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-C", null, null, new AnonymousClass3(uri, contentObserver, i, runnable, null), 6);
    }

    default void registerContentObserverForUserSync(String str, boolean z, ContentObserver contentObserver, int i) {
        registerContentObserverForUserSync(getUriFor(str), z, contentObserver, i);
    }

    @Override // com.android.systemui.util.settings.SettingsProxy
    default void registerContentObserverSync(Uri uri, boolean z, ContentObserver contentObserver) {
        registerContentObserverForUserSync(uri, z, contentObserver, getUserId());
    }

    default void registerContentObserverForUserAsync(ReduceBrightColorsControllerImpl.AnonymousClass1 anonymousClass1, int i) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-D", null, null, new AnonymousClass4("reduce_bright_colors_activated", false, anonymousClass1, i, null), 6);
    }

    default void registerContentObserverForUserAsync(Uri uri, ContentObserver contentObserver) {
        CoroutineTracingKt.launchTraced$default(getSettingsScope(), "registerContentObserverForUserAsync-E", null, null, new AnonymousClass5(uri, false, contentObserver, -1, null), 6);
    }

    default void registerContentObserverForUserSync(Uri uri, boolean z, ContentObserver contentObserver, int i) {
        String str;
        if (Trace.isTagEnabled(4096L)) {
            str = "USP#registerObserver#[" + uri + "]";
        } else {
            str = null;
        }
        boolean z2 = str != null;
        if (z2) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            getContentResolver().registerContentObserver(uri, z, contentObserver, getRealUserHandle(i));
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
