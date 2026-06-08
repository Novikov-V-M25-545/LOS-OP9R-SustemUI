package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.settings.UserTracker;
import com.android.wm.shell.R;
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
/* JADX INFO: loaded from: classes.dex */
public final class ActionIntentCreator implements IntentCreator {
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final Context context;
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ActionIntentCreator.this.getImageEditIntent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntentAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06091 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer $outputConsumer;
        final /* synthetic */ Uri $uri;
        Object L$0;
        int label;
        final /* synthetic */ ActionIntentCreator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06091(Consumer consumer, ActionIntentCreator actionIntentCreator, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$outputConsumer = consumer;
            this.this$0 = actionIntentCreator;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C06091(this.$outputConsumer, this.this$0, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06091) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Consumer consumer2 = this.$outputConsumer;
                ActionIntentCreator actionIntentCreator = this.this$0;
                Uri uri = this.$uri;
                this.L$0 = consumer2;
                this.label = 1;
                Object imageEditIntent = actionIntentCreator.getImageEditIntent(uri, this);
                if (imageEditIntent == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = imageEditIntent;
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

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C06101(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ActionIntentCreator.this.preferredEditor(this);
        }
    }

    public ActionIntentCreator(Context context, PackageManager packageManager, UserTracker userTracker, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.packageManager = packageManager;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getImageEditIntent(android.net.Uri r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.clipboardoverlay.ActionIntentCreator.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1 r0 = (com.android.systemui.clipboardoverlay.ActionIntentCreator.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1 r0 = new com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.L$3
            android.content.Intent r5 = (android.content.Intent) r5
            java.lang.Object r1 = r0.L$2
            android.content.Intent r1 = (android.content.Intent) r1
            java.lang.Object r2 = r0.L$1
            android.content.Intent r2 = (android.content.Intent) r2
            java.lang.Object r0 = r0.L$0
            android.net.Uri r0 = (android.net.Uri) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L62
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.EDIT"
            r6.<init>(r2)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r6
            r0.L$3 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r0 = r4.preferredEditor(r0)
            if (r0 != r1) goto L5d
            return r1
        L5d:
            r1 = r6
            r2 = r1
            r6 = r0
            r0 = r5
            r5 = r2
        L62:
            android.content.ComponentName r6 = (android.content.ComponentName) r6
            if (r6 != 0) goto L81
            android.content.Context r4 = r4.context     // Catch: java.lang.Throwable -> L74
            r6 = 2131952466(0x7f130352, float:1.9541376E38)
            java.lang.String r4 = r4.getString(r6)     // Catch: java.lang.Throwable -> L74
            android.content.ComponentName r4 = android.content.ComponentName.unflattenFromString(r4)     // Catch: java.lang.Throwable -> L74
            goto L79
        L74:
            r4 = move-exception
            kotlin.Result$Failure r4 = kotlin.ResultKt.createFailure(r4)
        L79:
            boolean r6 = r4 instanceof kotlin.Result.Failure
            if (r6 == 0) goto L7e
            r4 = 0
        L7e:
            r6 = r4
            android.content.ComponentName r6 = (android.content.ComponentName) r6
        L81:
            r5.setComponent(r6)
            java.lang.String r4 = "image/*"
            r1.setDataAndType(r0, r4)
            r1.addFlags(r3)
            r4 = 268468224(0x10008000, float:2.5342157E-29)
            r1.addFlags(r4)
            java.lang.String r4 = "edit_source"
            java.lang.String r5 = "clipboard"
            r1.putExtra(r4, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clipboardoverlay.ActionIntentCreator.getImageEditIntent(android.net.Uri, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public final void getImageEditIntentAsync(Uri uri, Context context, ClipboardOverlayController$$ExternalSyntheticLambda9 clipboardOverlayController$$ExternalSyntheticLambda9) {
        BuildersKt.launch$default(this.applicationScope, null, null, new C06091(clipboardOverlayController$$ExternalSyntheticLambda9, this, uri, null), 3);
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public final Intent getRemoteCopyIntent(ClipData clipData, Context context) {
        String string = context.getString(R.string.config_remoteCopyPackage);
        Intent intent = new Intent("android.intent.action.REMOTE_COPY");
        if (!TextUtils.isEmpty(string)) {
            intent.setComponent(ComponentName.unflattenFromString(string));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
        intent.addFlags(268468224);
        return intent;
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public final Intent getShareIntent(ClipData clipData, Context context) {
        Intent intent = new Intent("android.intent.action.SEND");
        Uri uri = clipData.getItemAt(0).getUri();
        if (uri != null) {
            intent.setType(clipData.getDescription().getMimeType(0));
            intent.setClipData(new ClipData(new ClipDescription("content", new String[]{clipData.getDescription().getMimeType(0)}), new ClipData.Item(uri)));
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.addFlags(1);
        } else {
            intent.putExtra("android.intent.extra.TEXT", clipData.getItemAt(0).coerceToText(context).toString());
            intent.setType("text/plain");
        }
        return Intent.createChooser(intent, null).addFlags(268468224).addFlags(1);
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public final Intent getTextEditorIntent(Context context) {
        Intent intent = new Intent(context, (Class<?>) EditTextActivity.class);
        intent.addFlags(268468224);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.clipboardoverlay.ActionIntentCreator.C06101
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1 r0 = (com.android.systemui.clipboardoverlay.ActionIntentCreator.C06101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1 r0 = new com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1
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
            com.android.systemui.clipboardoverlay.ActionIntentCreator r0 = (com.android.systemui.clipboardoverlay.ActionIntentCreator) r0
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
            com.android.systemui.clipboardoverlay.ActionIntentCreator$isComponentAvailable$2 r3 = new com.android.systemui.clipboardoverlay.ActionIntentCreator$isComponentAvailable$2     // Catch: java.lang.Throwable -> L34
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clipboardoverlay.ActionIntentCreator.preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
