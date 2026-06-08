package com.android.systemui.qs.shared;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSSettingsPackageRepository {
    public final CoroutineScope backgroundScope;
    public final Context context;
    public String settingsPackageName;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.qs.shared.QSSettingsPackageRepository$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSSettingsPackageRepository.this.new AnonymousClass1(continuation);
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
            String str;
            ActivityInfo activityInfo;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QSSettingsPackageRepository qSSettingsPackageRepository = QSSettingsPackageRepository.this;
            PackageManager packageManager = qSSettingsPackageRepository.context.createContextAsUser(UserHandle.of(qSSettingsPackageRepository.userRepository.mainUserId), 0).getPackageManager();
            QSSettingsPackageRepository qSSettingsPackageRepository2 = QSSettingsPackageRepository.this;
            ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.firstOrNull((List) packageManager.queryIntentActivities(new Intent("android.settings.SETTINGS"), 1114112));
            if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || (str = activityInfo.packageName) == null) {
                str = "com.android.settings";
            }
            qSSettingsPackageRepository2.settingsPackageName = str;
            return Unit.INSTANCE;
        }
    }

    public QSSettingsPackageRepository(Context context, CoroutineScope coroutineScope, UserRepositoryImpl userRepositoryImpl) {
        this.context = context;
        this.backgroundScope = coroutineScope;
        this.userRepository = userRepositoryImpl;
    }

    public final String getSettingsPackageName() {
        String str = this.settingsPackageName;
        return str == null ? "com.android.settings" : str;
    }

    public final void init() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }
}
