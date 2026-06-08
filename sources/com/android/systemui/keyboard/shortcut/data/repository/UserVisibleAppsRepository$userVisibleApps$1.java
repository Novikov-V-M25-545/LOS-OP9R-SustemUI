package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class UserVisibleAppsRepository$userVisibleApps$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ UserVisibleAppsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserVisibleAppsRepository$userVisibleApps$1(UserVisibleAppsRepository userVisibleAppsRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userVisibleAppsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserVisibleAppsRepository$userVisibleApps$1 userVisibleAppsRepository$userVisibleApps$1 = new UserVisibleAppsRepository$userVisibleApps$1(this.this$0, continuation);
        userVisibleAppsRepository$userVisibleApps$1.L$0 = obj;
        return userVisibleAppsRepository$userVisibleApps$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserVisibleAppsRepository$userVisibleApps$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.content.pm.LauncherApps$Callback, com.android.systemui.keyboard.shortcut.data.repository.UserVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final UserVisibleAppsRepository userVisibleAppsRepository = this.this$0;
            ?? r8 = new LauncherApps.Callback() { // from class: com.android.systemui.keyboard.shortcut.data.repository.UserVisibleAppsRepository$userVisibleApps$1$packageChangeCallback$1
                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackageAdded(String str, UserHandle userHandle) {
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository2.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository2.userTracker).getUserHandle()));
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        Log.e("UserVisibleAppsRepository", "Failed to send onPackageAdded - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackageChanged(String str, UserHandle userHandle) {
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository2.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository2.userTracker).getUserHandle()));
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        Log.e("UserVisibleAppsRepository", "Failed to send onPackageChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackageRemoved(String str, UserHandle userHandle) {
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository2.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository2.userTracker).getUserHandle()));
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        Log.e("UserVisibleAppsRepository", "Failed to send onPackageRemoved - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository2.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository2.userTracker).getUserHandle()));
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        Log.e("UserVisibleAppsRepository", "Failed to send onPackagesAvailable - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }

                @Override // android.content.pm.LauncherApps.Callback
                public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
                    ProducerScope producerScope2 = producerScope;
                    UserVisibleAppsRepository userVisibleAppsRepository2 = userVisibleAppsRepository;
                    Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository2.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository2.userTracker).getUserHandle()));
                    if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                        Log.e("UserVisibleAppsRepository", "Failed to send onPackagesUnavailable - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                    }
                }
            };
            UserVisibleAppsRepository userVisibleAppsRepository2 = this.this$0;
            UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1 = new UserVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1();
            userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1.$$this$conflatedCallbackFlow = producerScope;
            userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1.this$0 = userVisibleAppsRepository2;
            VarHandle.storeStoreFence();
            ((UserTrackerImpl) userVisibleAppsRepository2.userTracker).addCallback(userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1, userVisibleAppsRepository2.bgExecutor);
            UserVisibleAppsRepository userVisibleAppsRepository3 = this.this$0;
            userVisibleAppsRepository3.launcherApps.registerCallback(r8, userVisibleAppsRepository3.bgHandler);
            UserVisibleAppsRepository userVisibleAppsRepository4 = this.this$0;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(userVisibleAppsRepository4.launcherApps.getActivityList(null, ((UserTrackerImpl) userVisibleAppsRepository4.userTracker).getUserHandle()));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("UserVisibleAppsRepository", "Failed to send InitialValue - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            UserVisibleAppsRepository userVisibleAppsRepository5 = this.this$0;
            UserVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0 userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0 = new UserVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0();
            userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0.f$0 = userVisibleAppsRepository5;
            userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0.f$1 = userVisibleAppsRepository$userVisibleApps$1$userChangeCallback$1;
            userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0.f$2 = r8;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, userVisibleAppsRepository$userVisibleApps$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
