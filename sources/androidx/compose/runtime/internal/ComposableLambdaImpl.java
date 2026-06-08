package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableLambdaImpl implements ComposableLambda {
    public Object _block;
    public final int key;
    public RecomposeScopeImpl scope;
    public List scopes;
    public final boolean tracked;

    /* JADX INFO: renamed from: androidx.compose.runtime.internal.ComposableLambdaImpl$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            int iIntValue = ((Number) obj2).intValue();
            ((ComposableLambdaImpl) this.receiver).invoke((Composer) obj, iIntValue);
            return Unit.INSTANCE;
        }
    }

    public ComposableLambdaImpl(int i, boolean z, Object obj) {
        this.key = i;
        this.tracked = z;
        this._block = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((Composer) obj, ((Number) obj2).intValue());
    }

    public final Object invoke$1(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        int iBitsForSlot = composerStartRestartGroup.changed(this) ? ComposableLambdaKt.bitsForSlot(2, 5) : ComposableLambdaKt.bitsForSlot(1, 5);
        Object obj5 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(7, obj5);
        Object objInvoke = ((Function7) obj5).invoke(obj, obj2, obj3, obj4, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda3 composableLambdaImpl$$ExternalSyntheticLambda3 = new ComposableLambdaImpl$$ExternalSyntheticLambda3(1);
            composableLambdaImpl$$ExternalSyntheticLambda3.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda3);
        }
        return objInvoke;
    }

    public final void trackRead(Composer composer) {
        RecomposeScopeImpl recomposeScope;
        if (!this.tracked || (recomposeScope = composer.getRecomposeScope()) == null) {
            return;
        }
        composer.recordUsed(recomposeScope);
        if (ComposableLambdaKt.replacableWith(this.scope, recomposeScope)) {
            this.scope = recomposeScope;
            return;
        }
        List list = this.scopes;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.scopes = arrayList;
            arrayList.add(recomposeScope);
            return;
        }
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            if (ComposableLambdaKt.replacableWith((RecomposeScopeImpl) arrayList2.get(i), recomposeScope)) {
                list.set(i, recomposeScope);
                return;
            }
        }
        list.add(recomposeScope);
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(obj, (Composer) obj2, ((Number) obj3).intValue());
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke(obj, obj2, (Composer) obj3, ((Number) obj4).intValue());
    }

    @Override // kotlin.jvm.functions.Function7
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, Object obj5) {
        return invoke$1(obj, obj2, obj3, obj4, composer, ((Number) obj5).intValue());
    }

    @Override // kotlin.jvm.functions.Function5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return invoke(obj, obj2, obj3, (Composer) obj4, ((Number) obj5).intValue());
    }

    @Override // kotlin.jvm.functions.Function6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return invoke(obj, obj2, obj3, obj4, (Composer) obj5, ((Number) obj6).intValue());
    }

    @Override // kotlin.jvm.functions.Function8
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Composer composer, Object obj7) {
        return invoke(obj, obj2, obj3, obj4, obj5, obj6, composer, ((Number) obj7).intValue());
    }

    public final Object invoke(Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 0);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 0);
        }
        int i2 = i | iBitsForSlot;
        Object obj = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj);
        Object objInvoke = ((Function2) obj).invoke(composerStartRestartGroup, Integer.valueOf(i2));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new AnonymousClass1(2, this, ComposableLambdaImpl.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8));
        }
        return objInvoke;
    }

    public final Object invoke(Object obj, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 1);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 1);
        }
        Object obj2 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, obj2);
        Object objInvoke = ((Function3) obj2).invoke(obj, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda1 composableLambdaImpl$$ExternalSyntheticLambda1 = new ComposableLambdaImpl$$ExternalSyntheticLambda1();
            composableLambdaImpl$$ExternalSyntheticLambda1.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda1.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda1);
        }
        return objInvoke;
    }

    public final Object invoke(Object obj, Object obj2, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 2);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 2);
        }
        Object obj3 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(4, obj3);
        Object objInvoke = ((Function4) obj3).invoke(obj, obj2, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda2 composableLambdaImpl$$ExternalSyntheticLambda2 = new ComposableLambdaImpl$$ExternalSyntheticLambda2();
            composableLambdaImpl$$ExternalSyntheticLambda2.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda2);
        }
        return objInvoke;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 3);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 3);
        }
        Object obj4 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(5, obj4);
        Object objInvoke = ((Function5) obj4).invoke(obj, obj2, obj3, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda0 composableLambdaImpl$$ExternalSyntheticLambda0 = new ComposableLambdaImpl$$ExternalSyntheticLambda0();
            composableLambdaImpl$$ExternalSyntheticLambda0.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda0);
        }
        return objInvoke;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 4);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 4);
        }
        Object obj5 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(6, obj5);
        Object objInvoke = ((Function6) obj5).invoke(obj, obj2, obj3, obj4, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda3 composableLambdaImpl$$ExternalSyntheticLambda3 = new ComposableLambdaImpl$$ExternalSyntheticLambda3(0);
            composableLambdaImpl$$ExternalSyntheticLambda3.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda3.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda3);
        }
        return objInvoke;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Composer composer, int i) {
        int iBitsForSlot;
        Composer composerStartRestartGroup = composer.startRestartGroup(this.key);
        trackRead(composerStartRestartGroup);
        if (composerStartRestartGroup.changed(this)) {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(2, 6);
        } else {
            iBitsForSlot = ComposableLambdaKt.bitsForSlot(1, 6);
        }
        Object obj7 = this._block;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(8, obj7);
        Object objInvoke = ((Function8) obj7).invoke(obj, obj2, obj3, obj4, obj5, obj6, composerStartRestartGroup, Integer.valueOf(iBitsForSlot | i));
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ComposableLambdaImpl$$ExternalSyntheticLambda5 composableLambdaImpl$$ExternalSyntheticLambda5 = new ComposableLambdaImpl$$ExternalSyntheticLambda5();
            composableLambdaImpl$$ExternalSyntheticLambda5.f$0 = this;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$1 = obj;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$2 = obj2;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$3 = obj3;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$4 = obj4;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$5 = obj5;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$6 = obj6;
            composableLambdaImpl$$ExternalSyntheticLambda5.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(composableLambdaImpl$$ExternalSyntheticLambda5);
        }
        return objInvoke;
    }
}
