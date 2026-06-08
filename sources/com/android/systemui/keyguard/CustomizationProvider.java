package com.android.systemui.keyguard;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.SystemUIAppComponentFactoryBase$instantiateProviderCompat$1;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CustomizationProvider extends ContentProvider implements ContentProviderContextInitializer {
    public SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 contextAvailableCallback;
    public FingerprintPropertyInteractor fingerprintPropertyInteractor;
    public KeyguardQuickAffordanceInteractor interactor;
    public CoroutineDispatcher mainDispatcher;
    public KeyguardRemotePreviewManager previewManager;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public final UriMatcher uriMatcher;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.CustomizationProvider$delete$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $selectionArgs;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, String[] strArr, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$selectionArgs = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProvider.this.new AnonymousClass1(this.$uri, this.$selectionArgs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CustomizationProvider customizationProvider = CustomizationProvider.this;
            Uri uri = this.$uri;
            String[] strArr = this.$selectionArgs;
            this.label = 1;
            Object objAccess$deleteSelection = CustomizationProvider.access$deleteSelection(customizationProvider, uri, strArr, this);
            return objAccess$deleteSelection == coroutineSingletons ? coroutineSingletons : objAccess$deleteSelection;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.CustomizationProvider$insert$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06801 extends SuspendLambda implements Function2 {
        final /* synthetic */ ContentValues $values;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06801(ContentValues contentValues, Continuation continuation) {
            super(2, continuation);
            this.$values = contentValues;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProvider.this.new C06801(this.$values, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CustomizationProvider customizationProvider = CustomizationProvider.this;
            ContentValues contentValues = this.$values;
            this.label = 1;
            Object objAccess$insertSelection = CustomizationProvider.access$insertSelection(customizationProvider, contentValues, this);
            return objAccess$insertSelection == coroutineSingletons ? coroutineSingletons : objAccess$insertSelection;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.CustomizationProvider$query$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06811 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06811(Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProvider.this.new C06811(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f5, code lost:
        
            if (r10 == r0) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0103, code lost:
        
            if (r10 == r0) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0111, code lost:
        
            if (r10 == r0) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x011f, code lost:
        
            if (r10 == r0) goto L66;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.C06811.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public CustomizationProvider() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        Uri uri = CustomizationProviderContract.LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI;
        uriMatcher.addURI("com.android.systemui.customization", "lockscreen_quickaffordance/".concat("slots"), 1);
        uriMatcher.addURI("com.android.systemui.customization", "lockscreen_quickaffordance/".concat("affordances"), 2);
        uriMatcher.addURI("com.android.systemui.customization", "lockscreen_quickaffordance/".concat("selections"), 3);
        uriMatcher.addURI("com.android.systemui.customization", "flags", 4);
        uriMatcher.addURI("com.android.systemui.customization", "runtime_values", 5);
        this.uriMatcher = uriMatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$deleteSelection(com.android.systemui.keyguard.CustomizationProvider r7, android.net.Uri r8, java.lang.String[] r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.access$deleteSelection(com.android.systemui.keyguard.CustomizationProvider, android.net.Uri, java.lang.String[], kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$insertSelection(com.android.systemui.keyguard.CustomizationProvider r6, android.content.ContentValues r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.access$insertSelection(com.android.systemui.keyguard.CustomizationProvider, android.content.ContentValues, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$queryAffordances(com.android.systemui.keyguard.CustomizationProvider r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r13.getClass()
            boolean r0 = r14 instanceof com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1
            if (r0 == 0) goto L16
            r0 = r14
            com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1 r0 = (com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$queryAffordances$1
            r0.<init>(r13, r14)
        L1b:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r13 = r0.L$1
            android.database.MatrixCursor r13 = (android.database.MatrixCursor) r13
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L78
        L33:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3b:
            kotlin.ResultKt.throwOnFailure(r14)
            android.database.MatrixCursor r14 = new android.database.MatrixCursor
            java.lang.String r11 = "enablement_action_intent"
            java.lang.String r12 = "configure_intent"
            java.lang.String r5 = "id"
            java.lang.String r6 = "name"
            java.lang.String r7 = "icon"
            java.lang.String r8 = "is_enabled"
            java.lang.String r9 = "enablement_explanation"
            java.lang.String r10 = "enablement_action_text"
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12}
            r14.<init>(r2)
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor r13 = r13.interactor
            if (r13 == 0) goto L5c
            goto L5d
        L5c:
            r13 = r3
        L5d:
            r0.L$0 = r14
            r0.L$1 = r14
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            dagger.Lazy r13 = r13.repository
            java.lang.Object r13 = r13.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r13 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r13
            java.lang.Object r13 = r13.getAffordancePickerRepresentations(r0)
            if (r13 != r1) goto L75
            return r1
        L75:
            r0 = r14
            r14 = r13
            r13 = r0
        L78:
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L7e:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto Lbe
            java.lang.Object r1 = r14.next()
            com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation r1 = (com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation) r1
            java.lang.String r5 = r1.id
            java.lang.String r6 = r1.name
            int r2 = r1.iconResourceId
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r2)
            boolean r2 = r1.isEnabled
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r2)
            java.lang.String r9 = r1.explanation
            java.lang.String r10 = r1.actionText
            android.content.Intent r2 = r1.actionIntent
            if (r2 == 0) goto Laa
            java.lang.String r2 = r2.toUri(r4)
            r11 = r2
            goto Lab
        Laa:
            r11 = r3
        Lab:
            android.content.Intent r1 = r1.configureIntent
            if (r1 == 0) goto Lb5
            java.lang.String r1 = r1.toUri(r4)
            r12 = r1
            goto Lb6
        Lb5:
            r12 = r3
        Lb6:
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r6, r7, r8, r9, r10, r11, r12}
            r13.addRow(r1)
            goto L7e
        Lbe:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.access$queryAffordances(com.android.systemui.keyguard.CustomizationProvider, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$queryFlags(com.android.systemui.keyguard.CustomizationProvider r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.keyguard.CustomizationProvider$queryFlags$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.keyguard.CustomizationProvider$queryFlags$1 r0 = (com.android.systemui.keyguard.CustomizationProvider$queryFlags$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.CustomizationProvider$queryFlags$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$queryFlags$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            android.database.MatrixCursor r5 = (android.database.MatrixCursor) r5
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            android.database.MatrixCursor r6 = new android.database.MatrixCursor
            java.lang.String r2 = "name"
            java.lang.String r4 = "value"
            java.lang.String[] r2 = new java.lang.String[]{r2, r4}
            r6.<init>(r2)
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor r5 = r5.interactor
            if (r5 == 0) goto L50
            goto L51
        L50:
            r5 = 0
        L51:
            r0.L$0 = r6
            r0.L$1 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r5 = r5.getPickerFlags(r0)
            if (r5 != r1) goto L61
            return r1
        L61:
            r0 = r6
            r6 = r5
            r5 = r0
        L64:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L6a:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L87
            java.lang.Object r1 = r6.next()
            com.android.systemui.keyguard.shared.model.KeyguardPickerFlag r1 = (com.android.systemui.keyguard.shared.model.KeyguardPickerFlag) r1
            java.lang.String r2 = r1.name
            boolean r1 = r1.value
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r3}
            r5.addRow(r1)
            goto L6a
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.access$queryFlags(com.android.systemui.keyguard.CustomizationProvider, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$querySelections(com.android.systemui.keyguard.CustomizationProvider r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.android.systemui.keyguard.CustomizationProvider$querySelections$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.keyguard.CustomizationProvider$querySelections$1 r0 = (com.android.systemui.keyguard.CustomizationProvider$querySelections$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.CustomizationProvider$querySelections$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$querySelections$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            android.database.MatrixCursor r6 = (android.database.MatrixCursor) r6
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            android.database.MatrixCursor r7 = new android.database.MatrixCursor
            java.lang.String r2 = "affordance_id"
            java.lang.String r4 = "affordance_name"
            java.lang.String r5 = "slot_id"
            java.lang.String[] r2 = new java.lang.String[]{r5, r2, r4}
            r7.<init>(r2)
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor r6 = r6.interactor
            if (r6 == 0) goto L52
            goto L53
        L52:
            r6 = 0
        L53:
            r0.L$0 = r7
            r0.L$1 = r7
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r6 = r6.getSelections(r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            r0 = r7
            r7 = r6
            r6 = r0
        L66:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Set r7 = r7.entrySet()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L72:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto La6
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            java.util.Iterator r1 = r1.iterator()
        L8e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r1.next()
            com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation r3 = (com.android.systemui.keyguard.shared.model.KeyguardQuickAffordancePickerRepresentation) r3
            java.lang.String r4 = r3.id
            java.lang.String r3 = r3.name
            java.lang.String[] r3 = new java.lang.String[]{r2, r4, r3}
            r6.addRow(r3)
            goto L8e
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.access$querySelections(com.android.systemui.keyguard.CustomizationProvider, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$querySlots(com.android.systemui.keyguard.CustomizationProvider r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.keyguard.CustomizationProvider$querySlots$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.keyguard.CustomizationProvider$querySlots$1 r0 = (com.android.systemui.keyguard.CustomizationProvider$querySlots$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.keyguard.CustomizationProvider$querySlots$1 r0 = new com.android.systemui.keyguard.CustomizationProvider$querySlots$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            android.database.MatrixCursor r5 = (android.database.MatrixCursor) r5
            java.lang.Object r0 = r0.L$0
            android.database.MatrixCursor r0 = (android.database.MatrixCursor) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L63
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            android.database.MatrixCursor r6 = new android.database.MatrixCursor
            java.lang.String r2 = "id"
            java.lang.String r4 = "capacity"
            java.lang.String[] r2 = new java.lang.String[]{r2, r4}
            r6.<init>(r2)
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor r5 = r5.interactor
            if (r5 == 0) goto L4f
            goto L50
        L4f:
            r5 = 0
        L50:
            r0.L$0 = r6
            r0.L$1 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r5 = r5.getSlotPickerRepresentations(r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            r0 = r6
            r6 = r5
            r5 = r0
        L63:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L69:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L86
            java.lang.Object r1 = r6.next()
            com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation r1 = (com.android.systemui.keyguard.shared.model.KeyguardSlotPickerRepresentation) r1
            java.lang.String r2 = r1.id
            int r1 = r1.maxSelectedAffordances
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r3}
            r5.addRow(r1)
            goto L69
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.CustomizationProvider.access$querySlots(com.android.systemui.keyguard.CustomizationProvider, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 systemUIAppComponentFactoryBase$instantiateProviderCompat$1 = this.contextAvailableCallback;
        if (systemUIAppComponentFactoryBase$instantiateProviderCompat$1 == null) {
            systemUIAppComponentFactoryBase$instantiateProviderCompat$1 = null;
        }
        if (context == null) {
            throw new IllegalStateException("Required value was null.");
        }
        systemUIAppComponentFactoryBase$instantiateProviderCompat$1.onContextAvailable(context);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        if (requireContext().checkPermission("android.permission.BIND_WALLPAPER", Binder.getCallingPid(), Binder.getCallingUid()) != 0) {
            return null;
        }
        KeyguardRemotePreviewManager keyguardRemotePreviewManager = this.previewManager;
        return (keyguardRemotePreviewManager != null ? keyguardRemotePreviewManager : null).preview(bundle);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        if (this.mainDispatcher == null) {
            return 0;
        }
        if (this.uriMatcher.match(uri) != 3) {
            throw new UnsupportedOperationException();
        }
        CoroutineDispatcher coroutineDispatcher = this.mainDispatcher;
        if (coroutineDispatcher == null) {
            coroutineDispatcher = null;
        }
        return ((Number) CoroutineTracingKt.runBlockingTraced("KeyguardQuickAffordanceProvider#delete", coroutineDispatcher, new AnonymousClass1(uri, strArr, null))).intValue();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        String strConcat;
        int iMatch = this.uriMatcher.match(uri);
        String str = (iMatch == 1 || iMatch == 2 || iMatch == 3 || iMatch == 4 || iMatch == 5) ? "vnd.android.cursor.dir/vnd." : null;
        int iMatch2 = this.uriMatcher.match(uri);
        if (iMatch2 == 1) {
            Uri uri2 = CustomizationProviderContract.LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI;
            strConcat = "lockscreen_quickaffordance/".concat("slots");
        } else if (iMatch2 == 2) {
            Uri uri3 = CustomizationProviderContract.LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI;
            strConcat = "lockscreen_quickaffordance/".concat("affordances");
        } else if (iMatch2 != 3) {
            strConcat = iMatch2 != 4 ? iMatch2 != 5 ? null : "runtime_values" : "flags";
        } else {
            Uri uri4 = CustomizationProviderContract.LockScreenQuickAffordances.LOCK_SCREEN_QUICK_AFFORDANCE_BASE_URI;
            strConcat = "lockscreen_quickaffordance/".concat("selections");
        }
        if (str == null || strConcat == null) {
            return null;
        }
        return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(str, "com.android.systemui.customization.", strConcat);
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        if (this.mainDispatcher == null) {
            return null;
        }
        if (this.uriMatcher.match(uri) != 3) {
            throw new UnsupportedOperationException();
        }
        CoroutineDispatcher coroutineDispatcher = this.mainDispatcher;
        if (coroutineDispatcher == null) {
            coroutineDispatcher = null;
        }
        return (Uri) CoroutineTracingKt.runBlockingTraced("KeyguardQuickAffordanceProvider#insert", coroutineDispatcher, new C06801(contentValues, null));
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        CoroutineDispatcher coroutineDispatcher = this.mainDispatcher;
        if (coroutineDispatcher == null) {
            return null;
        }
        if (coroutineDispatcher == null) {
            coroutineDispatcher = null;
        }
        return (Cursor) CoroutineTracingKt.runBlockingTraced("KeyguardQuickAffordanceProvider#query", coroutineDispatcher, new C06811(uri, null));
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public final void setContextAvailableCallback(SystemUIAppComponentFactoryBase$instantiateProviderCompat$1 systemUIAppComponentFactoryBase$instantiateProviderCompat$1) {
        this.contextAvailableCallback = systemUIAppComponentFactoryBase$instantiateProviderCompat$1;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Log.e("KeyguardQuickAffordanceProvider", "Update is not supported!");
        return 0;
    }
}
