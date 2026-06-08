package androidx.compose.foundation.text;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction$Cancel;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.foundation.interaction.PressInteraction$Release;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LinkStateInteractionSourceObserver$collectInteractionsForLinks$2 implements FlowCollector {
    public /* synthetic */ MutableObjectList $interactions;
    public /* synthetic */ LinkStateInteractionSourceObserver this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Interaction interaction = (Interaction) obj;
        LinkStateInteractionSourceObserver linkStateInteractionSourceObserver = this.this$0;
        MutableObjectList mutableObjectList = this.$interactions;
        if ((interaction instanceof HoverInteraction$Enter) || (interaction instanceof FocusInteraction$Focus) || (interaction instanceof PressInteraction$Press)) {
            mutableObjectList.add(interaction);
        } else if (interaction instanceof HoverInteraction$Exit) {
            mutableObjectList.remove(((HoverInteraction$Exit) interaction).enter);
        } else if (interaction instanceof FocusInteraction$Unfocus) {
            mutableObjectList.remove(((FocusInteraction$Unfocus) interaction).focus);
        } else if (interaction instanceof PressInteraction$Release) {
            mutableObjectList.remove(((PressInteraction$Release) interaction).press);
        } else if (interaction instanceof PressInteraction$Cancel) {
            mutableObjectList.remove(((PressInteraction$Cancel) interaction).press);
        }
        Object[] objArr = mutableObjectList.content;
        int i = mutableObjectList._size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Interaction interaction2 = (Interaction) objArr[i3];
            if (interaction2 instanceof HoverInteraction$Enter) {
                linkStateInteractionSourceObserver.getClass();
                i2 |= 2;
            } else if (interaction2 instanceof FocusInteraction$Focus) {
                linkStateInteractionSourceObserver.getClass();
                i2 |= 1;
            } else if (interaction2 instanceof PressInteraction$Press) {
                linkStateInteractionSourceObserver.getClass();
                i2 |= 4;
            }
        }
        linkStateInteractionSourceObserver.interactionState.setIntValue(i2);
        return Unit.INSTANCE;
    }
}
