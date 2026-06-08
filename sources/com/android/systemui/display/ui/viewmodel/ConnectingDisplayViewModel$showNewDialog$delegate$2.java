package com.android.systemui.display.ui.viewmodel;

import android.view.View;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectingDisplayViewModel$showNewDialog$delegate$2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$BooleanRef $saveChoice;
    public /* synthetic */ ConnectedDisplayInteractor$PendingDisplay $this_showNewDialog;
    public /* synthetic */ ConnectingDisplayViewModel this$0;

    public /* synthetic */ ConnectingDisplayViewModel$showNewDialog$delegate$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ConnectingDisplayViewModel connectingDisplayViewModel = this.this$0;
                ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay = this.$this_showNewDialog;
                ExternalDisplayConnectionType externalDisplayConnectionType = ExternalDisplayConnectionType.DESKTOP;
                CoroutineTracingKt.launchTraced$default(connectingDisplayViewModel.scope, null, connectingDisplayViewModel.bgDispatcher, null, new ConnectingDisplayViewModel$enableFor$1(this.$saveChoice.element, connectedDisplayInteractor$PendingDisplay, externalDisplayConnectionType, connectingDisplayViewModel, null), 5);
                connectingDisplayViewModel.dismissDialog$1();
                break;
            default:
                ConnectingDisplayViewModel connectingDisplayViewModel2 = this.this$0;
                ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay2 = this.$this_showNewDialog;
                ExternalDisplayConnectionType externalDisplayConnectionType2 = ExternalDisplayConnectionType.MIRROR;
                CoroutineTracingKt.launchTraced$default(connectingDisplayViewModel2.scope, null, connectingDisplayViewModel2.bgDispatcher, null, new ConnectingDisplayViewModel$enableFor$1(this.$saveChoice.element, connectedDisplayInteractor$PendingDisplay2, externalDisplayConnectionType2, connectingDisplayViewModel2, null), 5);
                connectingDisplayViewModel2.dismissDialog$1();
                break;
        }
    }
}
