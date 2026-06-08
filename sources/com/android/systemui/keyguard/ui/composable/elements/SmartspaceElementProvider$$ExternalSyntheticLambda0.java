package com.android.systemui.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWARowElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SmartspaceElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SmartspaceElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SmartspaceElementProvider smartspaceElementProvider = this.f$0;
        LockscreenElementKeys.Smartspace.DWA.SmallClock smallClock = LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE;
        MovableElementKey column = smallClock.getColumn();
        SmartspaceElementProvider.DWAColumnElement dWAColumnElement = new SmartspaceElementProvider.DWAColumnElement();
        dWAColumnElement.this$0 = smartspaceElementProvider;
        dWAColumnElement.key = column;
        dWAColumnElement.context = smartspaceElementProvider.context;
        VarHandle.storeStoreFence();
        SmartspaceElementProvider.DWARowElement dWARowElement = smartspaceElementProvider.new DWARowElement(smallClock.getRow(), false);
        LockscreenElementKeys.Smartspace.DWA.LargeClock largeClock = LockscreenElementKeys.Smartspace.DWA.LargeClock.INSTANCE;
        SmartspaceElementProvider.DWARowElement dWARowElement2 = smartspaceElementProvider.new DWARowElement(largeClock.getAbove(), true);
        SmartspaceElementProvider.DWARowElement dWARowElement3 = smartspaceElementProvider.new DWARowElement(largeClock.getBelow(), true);
        SmartspaceElementProvider.CardsElement cardsElement = new SmartspaceElementProvider.CardsElement();
        cardsElement.this$0 = smartspaceElementProvider;
        cardsElement.key = LockscreenElementKeys.Smartspace.INSTANCE.getCards();
        cardsElement.context = smartspaceElementProvider.context;
        VarHandle.storeStoreFence();
        return Arrays.asList(dWAColumnElement, dWARowElement, dWARowElement2, dWARowElement3, cardsElement);
    }
}
