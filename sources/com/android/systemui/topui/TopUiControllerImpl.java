package com.android.systemui.topui;

import android.app.IActivityManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopUiControllerImpl implements TopUiController, Dumpable {
    public final IActivityManager activityManager;
    public final Set componentsRequestingTopUi = Collections.synchronizedSet(new LinkedHashSet());
    public boolean isTopUiCurrentlyRequested;
    public final ContextScope scope;

    /* JADX INFO: renamed from: com.android.systemui.topui.TopUiControllerImpl$setRequestTopUi$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $shouldRequestTopUi;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$shouldRequestTopUi = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TopUiControllerImpl.this.new AnonymousClass1(this.$shouldRequestTopUi, continuation);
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
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                TopUiControllerImpl.this.activityManager.setHasTopUi(this.$shouldRequestTopUi);
            } catch (RemoteException e) {
                Log.e("TopUiControllerImpl", "Failed to call setHasTopUi(" + this.$shouldRequestTopUi + ")", e);
                TopUiControllerImpl.this.isTopUiCurrentlyRequested = this.$shouldRequestTopUi ^ true;
            }
            return Unit.INSTANCE;
        }
    }

    public TopUiControllerImpl(IActivityManager iActivityManager, CoroutineContext coroutineContext, DumpManager dumpManager) {
        this.activityManager = iActivityManager;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineContext);
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("TopUiControllerImpl state:");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  isTopUiCurrentlyRequested=", this.isTopUiCurrentlyRequested);
        List list = CollectionsKt.toList(this.componentsRequestingTopUi);
        printWriter.println("  componentsRequestingTopUi (" + list.size() + "):");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "    - ", (String) it.next());
        }
    }

    public final synchronized void setRequestTopUi(String str, boolean z) {
        boolean z2;
        try {
            if ((z ? this.componentsRequestingTopUi.add(str) : this.componentsRequestingTopUi.remove(str)) && this.isTopUiCurrentlyRequested != (!this.componentsRequestingTopUi.isEmpty())) {
                this.isTopUiCurrentlyRequested = z2;
                BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(z2, null), 3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
