package com.android.systemui.wallet.controller;

import com.android.systemui.wallet.controller.QuickAccessWalletController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WalletContextualSuggestionsController$allWalletCards$1$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WalletContextualSuggestionsController this$0;

    /* JADX INFO: renamed from: com.android.systemui.wallet.controller.WalletContextualSuggestionsController$allWalletCards$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ WalletContextualSuggestionsController this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.this$0.walletController.unregisterWalletChangeObservers(QuickAccessWalletController.WalletChangeEvent.WALLET_PREFERENCE_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletContextualSuggestionsController$allWalletCards$1$1(WalletContextualSuggestionsController walletContextualSuggestionsController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = walletContextualSuggestionsController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WalletContextualSuggestionsController$allWalletCards$1$1 walletContextualSuggestionsController$allWalletCards$1$1 = new WalletContextualSuggestionsController$allWalletCards$1$1(this.this$0, continuation);
        walletContextualSuggestionsController$allWalletCards$1$1.L$0 = obj;
        return walletContextualSuggestionsController$allWalletCards$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WalletContextualSuggestionsController$allWalletCards$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WalletContextualSuggestionsController$allWalletCards$1$1$callback$1 walletContextualSuggestionsController$allWalletCards$1$1$callback$1 = new WalletContextualSuggestionsController$allWalletCards$1$1$callback$1();
            walletContextualSuggestionsController$allWalletCards$1$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.walletController.setupWalletChangeObservers(walletContextualSuggestionsController$allWalletCards$1$1$callback$1, QuickAccessWalletController.WalletChangeEvent.WALLET_PREFERENCE_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_PAYMENT_APP_CHANGE, QuickAccessWalletController.WalletChangeEvent.DEFAULT_WALLET_APP_CHANGE);
            this.this$0.walletController.updateWalletPreference();
            this.this$0.walletController.queryWalletCards(walletContextualSuggestionsController$allWalletCards$1$1$callback$1, 50);
            WalletContextualSuggestionsController walletContextualSuggestionsController = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = walletContextualSuggestionsController;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
