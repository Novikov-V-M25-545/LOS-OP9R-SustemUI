package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.ui.focus.FocusRequester;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FocusRequester $backFocusRequester;
    final /* synthetic */ FocusRequester $homeFocusRequester;
    final /* synthetic */ Screen $lastSelectedScreen;
    final /* synthetic */ FocusRequester $recentAppsFocusRequester;
    final /* synthetic */ FocusRequester $switchAppsFocusRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1(Screen screen, FocusRequester focusRequester, FocusRequester focusRequester2, FocusRequester focusRequester3, FocusRequester focusRequester4, Continuation continuation) {
        super(2, continuation);
        this.$lastSelectedScreen = screen;
        this.$homeFocusRequester = focusRequester;
        this.$backFocusRequester = focusRequester2;
        this.$recentAppsFocusRequester = focusRequester3;
        this.$switchAppsFocusRequester = focusRequester4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1(this.$lastSelectedScreen, this.$homeFocusRequester, this.$backFocusRequester, this.$recentAppsFocusRequester, this.$switchAppsFocusRequester, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1 tutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1 = (TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        tutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = this.$lastSelectedScreen.ordinal();
        if (iOrdinal == 1) {
            FocusRequester.m362requestFocus3ESFkO8$default(this.$backFocusRequester);
        } else if (iOrdinal == 2) {
            FocusRequester.m362requestFocus3ESFkO8$default(this.$homeFocusRequester);
        } else if (iOrdinal == 3) {
            FocusRequester.m362requestFocus3ESFkO8$default(this.$recentAppsFocusRequester);
        } else if (iOrdinal == 4) {
            FocusRequester.m362requestFocus3ESFkO8$default(this.$switchAppsFocusRequester);
        }
        return Unit.INSTANCE;
    }
}
