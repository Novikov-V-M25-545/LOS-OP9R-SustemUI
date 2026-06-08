package com.android.systemui.statusbar.notification.row;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackScrollerDecorView$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackScrollerDecorView f$0;
    public /* synthetic */ Consumer f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                StackScrollerDecorView stackScrollerDecorView = this.f$0;
                Consumer consumer = this.f$1;
                Boolean bool = (Boolean) obj;
                stackScrollerDecorView.onContentVisibilityAnimationEnd();
                if (consumer != null) {
                    consumer.accept(bool);
                }
                break;
            default:
                StackScrollerDecorView stackScrollerDecorView2 = this.f$0;
                Consumer consumer2 = this.f$1;
                Boolean bool2 = (Boolean) obj;
                stackScrollerDecorView2.onContentVisibilityAnimationEnd();
                if (consumer2 != null) {
                    consumer2.accept(bool2);
                }
                break;
        }
    }
}
