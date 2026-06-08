package com.android.systemui.development.data.repository;

import android.os.Build;
import android.os.UserManager;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DevelopmentSettingRepository {
    public static final int DEFAULT_ENABLED = Intrinsics.areEqual(Build.TYPE, "eng") ? 1 : 0;
    public final CoroutineDispatcher backgroundDispatcher;
    public final GlobalSettings globalSettings;
    public final Flow settingFlow;
    public final UserManager userManager;

    public DevelopmentSettingRepository(GlobalSettings globalSettings, UserManager userManager, CoroutineDispatcher coroutineDispatcher) {
        this.globalSettings = globalSettings;
        this.userManager = userManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.settingFlow = SettingsProxyExt.observerFlow(globalSettings, "development_settings_enabled");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$checkDevelopmentSettingEnabled(com.android.systemui.development.data.repository.DevelopmentSettingRepository r8, android.content.pm.UserInfo r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            kotlinx.coroutines.CoroutineDispatcher r0 = r8.backgroundDispatcher
            boolean r1 = r10 instanceof com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1
            if (r1 == 0) goto L15
            r1 = r10
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1 r1 = (com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1 r1 = new com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$1
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L43
            if (r3 == r6) goto L3b
            if (r3 != r5) goto L33
            boolean r8 = r1.Z$0
            java.lang.Object r9 = r1.L$0
            android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L71
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r9 = r1.L$0
            android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L56
        L43:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$hasUserRestriction$1 r10 = new com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$hasUserRestriction$1
            r10.<init>(r8, r9, r4)
            r1.L$0 = r9
            r1.label = r6
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r0, r10, r1)
            if (r10 != r2) goto L56
            goto L6d
        L56:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$isSettingEnabled$1 r3 = new com.android.systemui.development.data.repository.DevelopmentSettingRepository$checkDevelopmentSettingEnabled$isSettingEnabled$1
            r3.<init>(r8, r4)
            r1.L$0 = r9
            r1.Z$0 = r10
            r1.label = r5
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r0, r3, r1)
            if (r8 != r2) goto L6e
        L6d:
            return r2
        L6e:
            r7 = r10
            r10 = r8
            r8 = r7
        L71:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            boolean r9 = r9.isAdmin()
            if (r9 == 0) goto L82
            if (r8 != 0) goto L82
            if (r10 == 0) goto L82
            goto L83
        L82:
            r6 = 0
        L83:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.development.data.repository.DevelopmentSettingRepository.access$checkDevelopmentSettingEnabled(com.android.systemui.development.data.repository.DevelopmentSettingRepository, android.content.pm.UserInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
