package com.android.systemui.accessibility.data.repository;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.settings.UserTracker;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityShortcutsRepositoryImpl {
    public final AccessibilityManager accessibilityManager;
    public final CoroutineDispatcher backgroundDispatcher;
    public final Context context;
    public final Map keyCodeMap = MapsKt.mapOf(new Pair(41, "M"), new Pair(48, "T"), new Pair(47, "S"), new Pair(50, "V"));
    public final PackageManager packageManager;
    public final Resources resources;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AccessibilityShortcutsRepositoryImpl.this.getFeatureNameToIntro(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getTitleToContentForKeyGestureDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05731 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05731(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AccessibilityShortcutsRepositoryImpl.this.getTitleToContentForKeyGestureDialog(0, 0, 0, null, this);
        }
    }

    public AccessibilityShortcutsRepositoryImpl(Context context, AccessibilityManager accessibilityManager, PackageManager packageManager, UserTracker userTracker, Resources resources, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.accessibilityManager = accessibilityManager;
        this.packageManager = packageManager;
        this.userTracker = userTracker;
        this.resources = resources;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getFeatureNameToIntro(int r7, java.lang.String r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1 r0 = (com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1 r0 = new com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 63
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            int r7 = r0.I$0
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L56
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r7 == r3) goto L42
            r9 = 73
            if (r7 == r9) goto L42
            goto L5a
        L42:
            com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1 r9 = new com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$getFeatureNameToIntro$accessibilityServiceInfo$1
            r9.<init>(r6, r8, r5)
            r0.L$0 = r5
            r0.I$0 = r7
            r0.label = r4
            kotlinx.coroutines.CoroutineDispatcher r8 = r6.backgroundDispatcher
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r8, r9, r0)
            if (r9 != r1) goto L56
            return r1
        L56:
            android.accessibilityservice.AccessibilityServiceInfo r9 = (android.accessibilityservice.AccessibilityServiceInfo) r9
            if (r9 != 0) goto L5b
        L5a:
            return r5
        L5b:
            android.content.pm.ResolveInfo r8 = r9.getResolveInfo()
            android.content.pm.PackageManager r0 = r6.packageManager
            java.lang.CharSequence r8 = r8.loadLabel(r0)
            android.content.Context r0 = r6.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            android.os.LocaleList r0 = r0.getLocales()
            r1 = 0
            java.util.Locale r0 = r0.get(r1)
            android.text.BidiFormatter r0 = android.text.BidiFormatter.getInstance(r0)
            java.lang.CharSequence r8 = r0.unicodeWrap(r8)
            android.content.pm.PackageManager r0 = r6.packageManager
            java.lang.CharSequence r9 = r9.loadIntro(r0)
            if (r7 != r3) goto L96
            android.content.res.Resources r6 = r6.resources
            r7 = 2131951802(0x7f1300ba, float:1.9540029E38)
            java.lang.Object[] r9 = new java.lang.Object[]{r8}
            java.lang.String r9 = r6.getString(r7, r9)
            goto L9a
        L96:
            if (r9 != 0) goto L9a
            java.lang.String r9 = ""
        L9a:
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r8, r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.getFeatureNameToIntro(int, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getTitleToContentForKeyGestureDialog(int r18, int r19, int r20, java.lang.String r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl.getTitleToContentForKeyGestureDialog(int, int, int, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
