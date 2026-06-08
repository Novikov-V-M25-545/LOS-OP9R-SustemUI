package com.android.systemui.unfold.progress;

import android.os.Handler;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MainThreadUnfoldTransitionProgressProvider implements UnfoldTransitionProgressProvider {
    public Map listenerMap;
    public Handler mainHandler;
    public UnfoldTransitionProgressProvider rootProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TransitionProgressListerProxy implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public UnfoldTransitionProgressProvider.TransitionProgressListener listener;
        public /* synthetic */ MainThreadUnfoldTransitionProgressProvider this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            Handler handler = this.this$0.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(1);
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinishing() {
            Handler handler = this.this$0.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(2);
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionProgress(float f) {
            Handler handler = this.this$0.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1();
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1.this$0 = this;
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1.$progress = f;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1);
        }

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionStarted() {
            Handler handler = this.this$0.mainHandler;
            MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 = new MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(0);
            mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(mainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1);
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void addCallback(Object obj) {
        UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener = (UnfoldTransitionProgressProvider.TransitionProgressListener) obj;
        TransitionProgressListerProxy transitionProgressListerProxy = new TransitionProgressListerProxy();
        transitionProgressListerProxy.this$0 = this;
        transitionProgressListerProxy.listener = transitionProgressListener;
        VarHandle.storeStoreFence();
        this.rootProvider.addCallback(transitionProgressListerProxy);
        this.listenerMap.put(transitionProgressListener, transitionProgressListerProxy);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void removeCallback(Object obj) {
        UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener = (UnfoldTransitionProgressProvider.TransitionProgressListener) this.listenerMap.remove((UnfoldTransitionProgressProvider.TransitionProgressListener) obj);
        if (transitionProgressListener == null) {
            return;
        }
        this.rootProvider.removeCallback(transitionProgressListener);
    }
}
