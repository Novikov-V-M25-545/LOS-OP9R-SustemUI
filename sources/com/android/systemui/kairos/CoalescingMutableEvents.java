package com.android.systemui.kairos;

import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.internal.InputNode;
import com.android.systemui.kairos.internal.InputNode$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import kotlin.InitializedLazyImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CoalescingMutableEvents extends Events {
    public final Function2 coalesce;
    public final Function0 getInitialValue;
    public final InputNode impl;
    public final NameData nameData;
    public final Network network;
    public final AtomicReference storage;

    /* JADX INFO: renamed from: com.android.systemui.kairos.CoalescingMutableEvents$emit$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UnaryOperator {
        public /* synthetic */ Object $value;
        public /* synthetic */ CoalescingMutableEvents this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return new Pair(Boolean.TRUE, new InitializedLazyImpl(this.this$0.coalesce.invoke((Lazy) ((Pair) obj).component2(), this.$value)));
        }
    }

    public CoalescingMutableEvents(NameData nameData, Function2 function2, Network network, Function0 function0, InputNode inputNode) {
        this.nameData = nameData;
        this.coalesce = function2;
        this.network = network;
        this.getInitialValue = function0;
        this.impl = inputNode;
        TaggingKt.forceInit(nameData);
        Boolean bool = Boolean.FALSE;
        CoalescingMutableEvents$$ExternalSyntheticLambda1 coalescingMutableEvents$$ExternalSyntheticLambda1 = new CoalescingMutableEvents$$ExternalSyntheticLambda1(0);
        coalescingMutableEvents$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.storage = new AtomicReference(new Pair(bool, LazyKt__LazyJVMKt.lazy(coalescingMutableEvents$$ExternalSyntheticLambda1)));
    }

    public final void emit(Object obj) {
        AtomicReference atomicReference = this.storage;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$value = obj;
        VarHandle.storeStoreFence();
        if (((Boolean) ((Pair) atomicReference.getAndUpdate(anonymousClass1)).component1()).booleanValue()) {
            return;
        }
        CoalescingMutableEvents$$ExternalSyntheticLambda0 coalescingMutableEvents$$ExternalSyntheticLambda0 = new CoalescingMutableEvents$$ExternalSyntheticLambda0();
        coalescingMutableEvents$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.network.transaction(coalescingMutableEvents$$ExternalSyntheticLambda0);
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(CoalescingMutableEvents.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }

    public /* synthetic */ CoalescingMutableEvents(NameData nameData, Function2 function2, Network network, Function0 function0) {
        this(nameData, function2, network, function0, new InputNode(nameData, new InputNode$$ExternalSyntheticLambda0(), new AnimatedDialog$$ExternalSyntheticLambda4()));
    }
}
