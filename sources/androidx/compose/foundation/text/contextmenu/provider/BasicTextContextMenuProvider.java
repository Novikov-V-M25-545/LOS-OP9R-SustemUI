package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextContextMenuProvider implements TextContextMenuProvider {
    public Function5 contextMenuBlock;
    public MutatorMutex mutatorMutex;
    public ParcelableSnapshotMutableState session$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SessionImpl implements TextContextMenuSession {
        public BufferedChannel channel;
        public TextContextMenuDataProvider dataProvider;

        @Override // androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession
        public final void close() {
            this.channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ SessionImpl $localSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SessionImpl sessionImpl, Continuation continuation) {
            super(1, continuation);
            this.$localSession = sessionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return BasicTextContextMenuProvider.this.new AnonymousClass2(this.$localSession, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v5, types: [androidx.compose.runtime.ParcelableSnapshotMutableState] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BasicTextContextMenuProvider basicTextContextMenuProvider = BasicTextContextMenuProvider.this;
                    basicTextContextMenuProvider.session$delegate.setValue(this.$localSession);
                    SessionImpl sessionImpl = this.$localSession;
                    this.label = 1;
                    Object objReceive = sessionImpl.channel.receive(this);
                    if (objReceive != coroutineSingletons) {
                        objReceive = unit;
                    }
                    if (objReceive == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            } finally {
                BasicTextContextMenuProvider.this.session$delegate.setValue(null);
            }
        }
    }

    public final void ContextMenu(Function0 function0, Composer composer, int i) {
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(723898654);
        int i2 = (composerStartRestartGroup.changed(this) ? 32 : 16) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)");
            }
            SessionImpl sessionImpl = (SessionImpl) this.session$delegate.getValue();
            if (sessionImpl == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    BasicTextContextMenuProvider$$ExternalSyntheticLambda0 basicTextContextMenuProvider$$ExternalSyntheticLambda0 = new BasicTextContextMenuProvider$$ExternalSyntheticLambda0(0);
                    basicTextContextMenuProvider$$ExternalSyntheticLambda0.f$0 = this;
                    basicTextContextMenuProvider$$ExternalSyntheticLambda0.f$1 = function0;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(basicTextContextMenuProvider$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            function02 = function0;
            this.contextMenuBlock.invoke(sessionImpl, sessionImpl.dataProvider, function02, composerStartRestartGroup, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            BasicTextContextMenuProvider$$ExternalSyntheticLambda0 basicTextContextMenuProvider$$ExternalSyntheticLambda02 = new BasicTextContextMenuProvider$$ExternalSyntheticLambda0(1);
            basicTextContextMenuProvider$$ExternalSyntheticLambda02.f$0 = this;
            basicTextContextMenuProvider$$ExternalSyntheticLambda02.f$1 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(basicTextContextMenuProvider$$ExternalSyntheticLambda02);
        }
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider
    public final Object showTextContextMenu(TextContextMenuDataProvider textContextMenuDataProvider, SuspendLambda suspendLambda) {
        SessionImpl sessionImpl = new SessionImpl();
        sessionImpl.dataProvider = textContextMenuDataProvider;
        sessionImpl.channel = ChannelKt.Channel$default(0, 7, null);
        VarHandle.storeStoreFence();
        Object objMutate = this.mutatorMutex.mutate(MutatePriority.Default, new AnonymousClass2(sessionImpl, null), suspendLambda);
        return objMutate == CoroutineSingletons.COROUTINE_SUSPENDED ? objMutate : Unit.INSTANCE;
    }
}
