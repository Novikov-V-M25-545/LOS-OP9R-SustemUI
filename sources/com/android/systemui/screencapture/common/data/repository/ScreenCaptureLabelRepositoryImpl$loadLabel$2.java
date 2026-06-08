package com.android.systemui.screencapture.common.data.repository;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureLabelRepositoryImpl$loadLabel$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $badged;
    final /* synthetic */ ComponentName $component;
    final /* synthetic */ int $userId;
    int label;
    final /* synthetic */ ScreenCaptureLabelRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureLabelRepositoryImpl$loadLabel$2(ScreenCaptureLabelRepositoryImpl screenCaptureLabelRepositoryImpl, ComponentName componentName, int i, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureLabelRepositoryImpl;
        this.$component = componentName;
        this.$userId = i;
        this.$badged = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureLabelRepositoryImpl$loadLabel$2(this.this$0, this.$component, this.$userId, this.$badged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureLabelRepositoryImpl$loadLabel$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            CharSequence applicationLabel = this.this$0.packageManager.getApplicationLabel(this.this$0.packageManager.getApplicationInfoAsUser(this.$component.getPackageName(), PackageManager.ApplicationInfoFlags.of(0L), this.$userId));
            objCreateFailure = applicationLabel;
            if (this.$badged) {
                objCreateFailure = this.this$0.packageManager.getUserBadgedLabel(applicationLabel, new UserHandle(this.$userId));
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ScreenCaptureLabelRepository", "Unable to get application info", e);
            objCreateFailure = ResultKt.createFailure(e);
        }
        return Result.m2648boximpl(objCreateFailure);
    }
}
