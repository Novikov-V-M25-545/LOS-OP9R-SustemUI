package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectList;
import androidx.compose.runtime.collection.MultiValueMap;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedContentMap {
    public MutableScatterMap containerMap;
    public MutableScatterMap contentMap;

    public final void usedContainer(MovableContentStateReference movableContentStateReference) {
        MutableScatterMap mutableScatterMap = this.contentMap;
        Object obj = this.containerMap.get(movableContentStateReference);
        if (obj != null) {
            if (!(obj instanceof MutableObjectList)) {
                NestedContentMap$$ExternalSyntheticLambda0 nestedContentMap$$ExternalSyntheticLambda0 = new NestedContentMap$$ExternalSyntheticLambda0();
                nestedContentMap$$ExternalSyntheticLambda0.f$0 = movableContentStateReference;
                VarHandle.storeStoreFence();
                MultiValueMap.m334removeValueIfimpl(mutableScatterMap, (MovableContent) obj, nestedContentMap$$ExternalSyntheticLambda0);
                return;
            }
            ObjectList objectList = (ObjectList) obj;
            Object[] objArr = objectList.content;
            int i = objectList._size;
            for (int i2 = 0; i2 < i; i2++) {
                MovableContent movableContent = (MovableContent) objArr[i2];
                NestedContentMap$$ExternalSyntheticLambda0 nestedContentMap$$ExternalSyntheticLambda02 = new NestedContentMap$$ExternalSyntheticLambda0();
                nestedContentMap$$ExternalSyntheticLambda02.f$0 = movableContentStateReference;
                VarHandle.storeStoreFence();
                MultiValueMap.m334removeValueIfimpl(mutableScatterMap, movableContent, nestedContentMap$$ExternalSyntheticLambda02);
            }
        }
    }
}
