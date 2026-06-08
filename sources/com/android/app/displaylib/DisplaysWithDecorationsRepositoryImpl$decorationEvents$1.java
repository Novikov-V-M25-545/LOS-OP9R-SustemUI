package com.android.app.displaylib;

import android.content.res.Configuration;
import android.view.IDisplayWindowListener;
import android.window.DesktopExperienceFlags;
import com.android.app.displaylib.DisplaysWithDecorationsRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DisplaysWithDecorationsRepositoryImpl$decorationEvents$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DisplaysWithDecorationsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displaysWithDecorationsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplaysWithDecorationsRepositoryImpl$decorationEvents$1 displaysWithDecorationsRepositoryImpl$decorationEvents$1 = new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(this.this$0, continuation);
        displaysWithDecorationsRepositoryImpl$decorationEvents$1.L$0 = obj;
        return displaysWithDecorationsRepositoryImpl$decorationEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplaysWithDecorationsRepositoryImpl$decorationEvents$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl = this.this$0;
            IDisplayWindowListener iDisplayWindowListener = new IDisplayWindowListener.Stub() { // from class: com.android.app.displaylib.DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1
                public final void onDisplayAddSystemDecorations(int i2) {
                    if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
                        ProducerScope producerScope2 = producerScope;
                        ChannelResult.m2677boximpl(((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Add(i2)));
                    } else if (displaysWithDecorationsRepositoryImpl.windowManager.shouldShowSystemDecors(i2)) {
                        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Add(i2));
                    }
                }

                public final void onDisplayRemoveSystemDecorations(int i2) {
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Remove(i2));
                }

                public final void onDesktopModeEligibleChanged(int i2) {
                }

                public final void onDisplayAdded(int i2) {
                }

                public final void onDisplayRemoved(int i2) {
                }

                public final void onFixedRotationFinished(int i2) {
                }

                public final void onDisplayAnimationsDisabledChanged(int i2, boolean z) {
                }

                public final void onDisplayConfigurationChanged(int i2, Configuration configuration) {
                }

                public final void onFixedRotationStarted(int i2, int i3) {
                }

                public final void onKeepClearAreasChanged(int i2, List list, List list2) {
                }
            };
            this.this$0.windowManager.registerDisplayWindowListener(iDisplayWindowListener);
            DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl2 = this.this$0;
            DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0 displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0 = new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0();
            displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0.f$0 = displaysWithDecorationsRepositoryImpl2;
            displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0.f$1 = iDisplayWindowListener;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
