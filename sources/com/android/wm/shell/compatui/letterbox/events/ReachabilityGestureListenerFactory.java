package com.android.wm.shell.compatui.letterbox.events;

import com.android.wm.shell.common.suppliers.WindowContainerTransactionSupplier;
import com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReachabilityGestureListenerFactory {
    public final LetterboxAnimationHandler animationHandler;
    public final LetterboxState letterboxState;
    public final Transitions transitions;
    public final WindowContainerTransactionSupplier wctSupplier;

    public ReachabilityGestureListenerFactory(Transitions transitions, LetterboxAnimationHandler letterboxAnimationHandler, WindowContainerTransactionSupplier windowContainerTransactionSupplier, LetterboxState letterboxState) {
        this.transitions = transitions;
        this.animationHandler = letterboxAnimationHandler;
        this.wctSupplier = windowContainerTransactionSupplier;
        this.letterboxState = letterboxState;
    }
}
