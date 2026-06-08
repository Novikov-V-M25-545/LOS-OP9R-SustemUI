package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import com.android.systemui.util.kotlin.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackGestureScreenViewModel {
    public final GestureRecognizerAdapter gestureRecognizer;
    public final SafeFlow tutorialState;

    public BackGestureScreenViewModel(GestureRecognizerAdapter gestureRecognizerAdapter) {
        this.gestureRecognizer = gestureRecognizerAdapter;
        this.tutorialState = TouchpadTutorialScreenViewModelKt.mapToTutorialState(FlowKt.pairwiseBy(gestureRecognizerAdapter.gestureState, GestureState.NotStarted.INSTANCE, new BackGestureScreenViewModel$tutorialState$1(this, null)));
    }
}
