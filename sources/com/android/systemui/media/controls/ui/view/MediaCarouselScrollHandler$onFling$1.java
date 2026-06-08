package com.android.systemui.media.controls.ui.view;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselScrollHandler$onFling$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaCarouselScrollHandler this$0;

    public /* synthetic */ MediaCarouselScrollHandler$onFling$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.dismissCallback.invoke();
                break;
            default:
                this.this$0.dismissCallback.invoke();
                break;
        }
    }
}
