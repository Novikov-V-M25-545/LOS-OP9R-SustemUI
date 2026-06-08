package com.android.systemui.screenshot;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.UserHandle;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screenshot.scroll.LongScreenshotActivity;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionIntentCreator {
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final Context context;
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ActionIntentCreator$createEdit$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer $consumer;
        final /* synthetic */ Uri $rawUri;
        Object L$0;
        int label;
        final /* synthetic */ ActionIntentCreator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Consumer consumer, ActionIntentCreator actionIntentCreator, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$consumer = consumer;
            this.this$0 = actionIntentCreator;
            this.$rawUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$consumer, this.this$0, this.$rawUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Consumer consumer2 = this.$consumer;
                ActionIntentCreator actionIntentCreator = this.this$0;
                Uri uri = this.$rawUri;
                this.L$0 = consumer2;
                this.label = 1;
                actionIntentCreator.getClass();
                Object objCreateEditOrView = actionIntentCreator.createEditOrView(uri, new Intent("android.intent.action.EDIT"), this);
                if (objCreateEditOrView == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objCreateEditOrView;
                consumer = consumer2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                consumer = (Consumer) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            consumer.accept(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ActionIntentCreator$createEditOrView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C07471(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ActionIntentCreator.this.createEditOrView(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07481 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C07481(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ActionIntentCreator.this.preferredEditor(this);
        }
    }

    public ActionIntentCreator(Context context, PackageManager packageManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.packageManager = packageManager;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    public static Intent createShare(Uri uri, String str, String str2) {
        Uri uriWithoutUserId = ContentProvider.getUriWithoutUserId(uri);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setDataAndType(uriWithoutUserId, "image/png");
        intent.putExtra("android.intent.extra.STREAM", uriWithoutUserId);
        intent.setClipData(new ClipData(new ClipDescription("content", new String[]{"text/plain"}), new ClipData.Item(uriWithoutUserId)));
        if (str != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str);
        }
        if (str2 != null) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
        intent.addFlags(1);
        intent.addFlags(2);
        return Intent.createChooser(intent, null).addFlags(32768).addFlags(268435456).addFlags(1);
    }

    public final void createEdit(Uri uri, Consumer consumer) {
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(consumer, this, uri, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object createEditOrView(android.net.Uri r6, android.content.Intent r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.screenshot.ActionIntentCreator.C07471
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screenshot.ActionIntentCreator$createEditOrView$1 r0 = (com.android.systemui.screenshot.ActionIntentCreator.C07471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ActionIntentCreator$createEditOrView$1 r0 = new com.android.systemui.screenshot.ActionIntentCreator$createEditOrView$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r6 = r0.L$3
            r7 = r6
            android.content.Intent r7 = (android.content.Intent) r7
            java.lang.Object r6 = r0.L$2
            android.net.Uri r6 = (android.net.Uri) r6
            java.lang.Object r1 = r0.L$1
            android.content.Intent r1 = (android.content.Intent) r1
            java.lang.Object r0 = r0.L$0
            android.net.Uri r0 = (android.net.Uri) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            android.net.Uri r6 = android.content.ContentProvider.getUriWithoutUserId(r6)
            r0.L$0 = r3
            r0.L$1 = r7
            r0.L$2 = r6
            r0.L$3 = r7
            r0.label = r4
            java.lang.Object r8 = r5.preferredEditor(r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            r1 = r7
        L5a:
            android.content.ComponentName r8 = (android.content.ComponentName) r8
            if (r8 != 0) goto L7a
            android.content.Context r5 = r5.context     // Catch: java.lang.Throwable -> L6c
            r8 = 2131952466(0x7f130352, float:1.9541376E38)
            java.lang.String r5 = r5.getString(r8)     // Catch: java.lang.Throwable -> L6c
            android.content.ComponentName r5 = android.content.ComponentName.unflattenFromString(r5)     // Catch: java.lang.Throwable -> L6c
            goto L71
        L6c:
            r5 = move-exception
            kotlin.Result$Failure r5 = kotlin.ResultKt.createFailure(r5)
        L71:
            boolean r8 = r5 instanceof kotlin.Result.Failure
            if (r8 == 0) goto L76
            goto L77
        L76:
            r3 = r5
        L77:
            r8 = r3
            android.content.ComponentName r8 = (android.content.ComponentName) r8
        L7a:
            r7.setComponent(r8)
            java.lang.String r5 = "image/png"
            android.content.Intent r5 = r1.setDataAndType(r6, r5)
            java.lang.String r6 = "edit_source"
            java.lang.String r7 = "screenshot"
            android.content.Intent r5 = r5.putExtra(r6, r7)
            android.content.Intent r5 = r5.addFlags(r4)
            r6 = 2
            android.content.Intent r5 = r5.addFlags(r6)
            r6 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r5 = r5.addFlags(r6)
            r6 = 32768(0x8000, float:4.5918E-41)
            android.content.Intent r5 = r5.addFlags(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ActionIntentCreator.createEditOrView(android.net.Uri, android.content.Intent, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Intent createLongScreenshotIntent(UserHandle userHandle) {
        return new Intent(this.context, (Class<?>) LongScreenshotActivity.class).putExtra("screenshot-userhandle", userHandle).addFlags(268435456).addFlags(67108864).addFlags(65536);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.screenshot.ActionIntentCreator.C07481
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1 r0 = (com.android.systemui.screenshot.ActionIntentCreator.C07481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1 r0 = new com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$1
            android.content.ComponentName r6 = (android.content.ComponentName) r6
            java.lang.Object r0 = r0.L$0
            com.android.systemui.screenshot.ActionIntentCreator r0 = (com.android.systemui.screenshot.ActionIntentCreator) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L34
            goto L6d
        L34:
            r6 = move-exception
            goto L77
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            android.content.Context r7 = r6.context     // Catch: java.lang.Throwable -> L34
            r2 = 2131952454(0x7f130346, float:1.9541351E38)
            java.lang.String r7 = r7.getString(r2)     // Catch: java.lang.Throwable -> L34
            android.content.ComponentName r7 = android.content.ComponentName.unflattenFromString(r7)     // Catch: java.lang.Throwable -> L34
            if (r7 != 0) goto L51
            goto L76
        L51:
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L34
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L34
            r0.L$2 = r4     // Catch: java.lang.Throwable -> L34
            r2 = 0
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L34
            r0.label = r3     // Catch: java.lang.Throwable -> L34
            kotlinx.coroutines.CoroutineDispatcher r2 = r6.backgroundDispatcher     // Catch: java.lang.Throwable -> L34
            com.android.systemui.screenshot.ActionIntentCreator$isComponentAvailable$2 r3 = new com.android.systemui.screenshot.ActionIntentCreator$isComponentAvailable$2     // Catch: java.lang.Throwable -> L34
            r3.<init>(r6, r7, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r0)     // Catch: java.lang.Throwable -> L34
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r5 = r7
            r7 = r6
            r6 = r5
        L6d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L34
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r7 == 0) goto L76
            return r6
        L76:
            return r4
        L77:
            kotlin.ResultKt.createFailure(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ActionIntentCreator.preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
