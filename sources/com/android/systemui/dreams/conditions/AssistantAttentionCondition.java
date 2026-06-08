package com.android.systemui.dreams.conditions;

import com.android.systemui.assist.AssistManager;
import com.android.systemui.shared.condition.Condition;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AssistantAttentionCondition extends Condition {
    public AssistManager assistManager;
    public AssistantAttentionCondition$visualQueryAttentionListener$1 visualQueryAttentionListener;

    @Override // com.android.systemui.shared.condition.Condition
    public final void start() {
        AssistManager assistManager = this.assistManager;
        AssistantAttentionCondition$visualQueryAttentionListener$1 assistantAttentionCondition$visualQueryAttentionListener$1 = this.visualQueryAttentionListener;
        if (assistManager.mVisualQueryAttentionListeners.contains(assistantAttentionCondition$visualQueryAttentionListener$1)) {
            return;
        }
        assistManager.mVisualQueryAttentionListeners.add(assistantAttentionCondition$visualQueryAttentionListener$1);
    }

    @Override // com.android.systemui.shared.condition.Condition
    public final void stop() {
        AssistManager assistManager = this.assistManager;
        assistManager.mVisualQueryAttentionListeners.remove(this.visualQueryAttentionListener);
    }
}
