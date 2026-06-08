package com.android.systemui.screencapture.common.data.repository;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.PackageManagerWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureIconRepositoryImpl$loadIcon$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $badged;
    final /* synthetic */ ComponentName $component;
    final /* synthetic */ int $userId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureIconRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconRepositoryImpl$loadIcon$2(ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl, ComponentName componentName, int i, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureIconRepositoryImpl;
        this.$component = componentName;
        this.$userId = i;
        this.$badged = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureIconRepositoryImpl$loadIcon$2(this.this$0, this.$component, this.$userId, this.$badged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureIconRepositoryImpl$loadIcon$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ActivityInfo activityInfo;
        Object objCreateFailure;
        Drawable drawableLoadIcon;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PackageManagerWrapper packageManagerWrapper = this.this$0.packageManagerWrapper;
            ComponentName componentName = this.$component;
            int i2 = this.$userId;
            packageManagerWrapper.getClass();
            try {
                activityInfo = PackageManagerWrapper.mIPackageManager.getActivityInfo(componentName, 128L, i2);
            } catch (RemoteException e) {
                e.printStackTrace();
                activityInfo = null;
            }
            if (activityInfo == null || (drawableLoadIcon = activityInfo.loadIcon(this.this$0.packageManager)) == null) {
                objCreateFailure = ResultKt.createFailure(new IllegalStateException(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(this.$userId, "Could not find icon for ", this.$component.flattenToString(), ", user ")));
                return Result.m2648boximpl(objCreateFailure);
            }
            boolean z = this.$badged;
            ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl = this.this$0;
            int i3 = this.$userId;
            if (z) {
                this.L$0 = null;
                this.I$0 = 0;
                this.label = 1;
                obj = BuildersKt.withContext(screenCaptureIconRepositoryImpl.bgContext, new ScreenCaptureIconRepositoryImpl$badgeIcon$2(screenCaptureIconRepositoryImpl, i3, drawableLoadIcon, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            objCreateFailure = DrawableKt.toBitmap$default(drawableLoadIcon, 0, 0, 7);
            return Result.m2648boximpl(objCreateFailure);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        drawableLoadIcon = (Drawable) obj;
        objCreateFailure = DrawableKt.toBitmap$default(drawableLoadIcon, 0, 0, 7);
        return Result.m2648boximpl(objCreateFailure);
    }
}
