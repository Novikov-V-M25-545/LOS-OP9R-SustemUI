package com.android.systemui.shared.customization.data.content;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomizationProviderClientImpl implements CustomizationProviderClient {
    public CoroutineDispatcher backgroundDispatcher;
    public Context context;

    /* JADX INFO: renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$deleteAllSelections$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $slotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$slotId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new AnonymousClass2(this.$slotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContentResolver contentResolver = CustomizationProviderClientImpl.this.context.getContentResolver();
            Uri uri = CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.URI;
            return new Integer(contentResolver.delete(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.URI, "slot_id", new String[]{this.$slotId}));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$insertSelection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07772 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $affordanceId;
        final /* synthetic */ String $slotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07772(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$slotId = str;
            this.$affordanceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C07772(this.$slotId, this.$affordanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContentResolver contentResolver = CustomizationProviderClientImpl.this.context.getContentResolver();
            Uri uri = CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.URI;
            Uri uri2 = CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.URI;
            ContentValues contentValues = new ContentValues();
            String str = this.$slotId;
            String str2 = this.$affordanceId;
            contentValues.put("slot_id", str);
            contentValues.put("affordance_id", str2);
            return contentResolver.insert(uri2, contentValues);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CustomizationProviderClientImpl.this.querySelections(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07782 extends SuspendLambda implements Function2 {
        int label;

        public C07782(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C07782(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07782) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Cursor cursorQuery = CustomizationProviderClientImpl.this.context.getContentResolver().query(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.URI, null, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                int columnIndex = cursorQuery.getColumnIndex("slot_id");
                int columnIndex2 = cursorQuery.getColumnIndex("affordance_id");
                int columnIndex3 = cursorQuery.getColumnIndex("affordance_name");
                if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex);
                        String string2 = cursorQuery.getString(columnIndex2);
                        String string3 = cursorQuery.getString(columnIndex3);
                        CustomizationProviderClient.Selection selection = new CustomizationProviderClient.Selection();
                        selection.slotId = string;
                        selection.affordanceId = string2;
                        selection.affordanceName = string3;
                        VarHandle.storeStoreFence();
                        listBuilderCreateListBuilder.add(selection);
                    }
                }
                ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
                cursorQuery.close();
                return listBuilderBuild;
            } finally {
            }
        }
    }

    public final Object deleteAllSelections(String str, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(str, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final Object insertSelection(String str, String str2, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C07772(str, str2, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final CustomizationProviderClientImpl$observeSelections$$inlined$map$1 observeSelections() {
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.onStart(FlowKt.callbackFlow(new CustomizationProviderClientImpl$observeUri$1(this, CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.URI, null)), new CustomizationProviderClientImpl$observeUri$2(2, null)), this.backgroundDispatcher);
        CustomizationProviderClientImpl$observeSelections$$inlined$map$1 customizationProviderClientImpl$observeSelections$$inlined$map$1 = new CustomizationProviderClientImpl$observeSelections$$inlined$map$1();
        customizationProviderClientImpl$observeSelections$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOn;
        customizationProviderClientImpl$observeSelections$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return customizationProviderClientImpl$observeSelections$$inlined$map$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object querySelections(kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1 r0 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1 r0 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$2 r2 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$2
            r4 = 0
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L4a
            kotlin.collections.EmptyList r5 = kotlin.collections.EmptyList.INSTANCE
            return r5
        L4a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.querySelections(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
