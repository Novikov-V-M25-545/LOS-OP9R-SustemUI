package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.view.textclassifier.TextLinks;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda12 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ClipboardOverlayController clipboardOverlayController = this.f$0;
                ClipboardModel clipboardModel = (ClipboardModel) this.f$1;
                ClipboardOverlayUtils clipboardOverlayUtils = clipboardOverlayController.mClipboardUtils;
                TextLinks textLinks = clipboardModel.textLinks;
                String str = clipboardModel.source;
                clipboardOverlayUtils.getClass();
                ArrayList arrayList = new ArrayList();
                for (TextLinks.TextLink textLink : textLinks.getLinks()) {
                    if (textLink.getEnd() - textLink.getStart() >= textLinks.getText().length() * 0.8f) {
                        arrayList.addAll(clipboardOverlayUtils.mTextClassifier.classifyText(textLinks.getText(), textLink.getStart(), textLink.getEnd(), null).getActions());
                    }
                }
                Stream stream = arrayList.stream();
                ClipboardOverlayUtils$$ExternalSyntheticLambda0 clipboardOverlayUtils$$ExternalSyntheticLambda0 = new ClipboardOverlayUtils$$ExternalSyntheticLambda0();
                clipboardOverlayUtils$$ExternalSyntheticLambda0.f$0 = str;
                VarHandle.storeStoreFence();
                Optional optionalFindFirst = stream.filter(clipboardOverlayUtils$$ExternalSyntheticLambda0).findFirst();
                if (clipboardModel.equals(clipboardOverlayController.mClipboardModel)) {
                    ClipboardOverlayController$$ExternalSyntheticLambda9 clipboardOverlayController$$ExternalSyntheticLambda9 = new ClipboardOverlayController$$ExternalSyntheticLambda9(i);
                    clipboardOverlayController$$ExternalSyntheticLambda9.f$0 = clipboardOverlayController;
                    VarHandle.storeStoreFence();
                    optionalFindFirst.ifPresent(clipboardOverlayController$$ExternalSyntheticLambda9);
                }
                break;
            default:
                ClipboardOverlayController clipboardOverlayController2 = this.f$0;
                RemoteAction remoteAction = (RemoteAction) this.f$1;
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController2.mView;
                ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(1);
                clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = clipboardOverlayController2;
                VarHandle.storeStoreFence();
                clipboardOverlayView.setActionChip(remoteAction, clipboardOverlayController$$ExternalSyntheticLambda1);
                break;
        }
    }
}
