package androidx.compose.ui.platform;

import androidx.collection.MutableObjectList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidComposeView$Companion$$ExternalSyntheticLambda0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        MutableObjectList mutableObjectList = AndroidComposeView.composeViews;
        synchronized (mutableObjectList) {
            Object[] objArr = mutableObjectList.content;
            int i = mutableObjectList._size;
            for (int i2 = 0; i2 < i; i2++) {
                AndroidComposeView.invalidateLayers(((AndroidComposeView) objArr[i2]).root);
            }
        }
    }
}
