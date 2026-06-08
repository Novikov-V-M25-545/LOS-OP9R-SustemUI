package com.android.systemui.shared.animation;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisableSubpixelTextTransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    public List childrenTextViews;
    public boolean isTransitionInProgress;
    public NotificationShadeWindowView rootView;

    public static void getAllChildTextView(ViewGroup viewGroup, List list) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    getAllChildTextView((ViewGroup) childAt, list);
                } else if ((childAt instanceof TextView) && (((TextView) childAt).getPaintFlags() & 128) <= 0) {
                    list.add(new WeakReference(childAt));
                }
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        if (this.isTransitionInProgress) {
            this.isTransitionInProgress = false;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "subpixelFlagEnableForTextView");
            }
            try {
                Iterator it = this.childrenTextViews.iterator();
                while (it.hasNext()) {
                    TextView textView = (TextView) ((WeakReference) it.next()).get();
                    if (textView != null) {
                        textView.setPaintFlags(textView.getPaintFlags() & (-129));
                    }
                }
                this.childrenTextViews.clear();
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        this.isTransitionInProgress = true;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "subpixelFlagSetForTextView");
        }
        try {
            boolean zIsTagEnabled2 = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled2) {
                Trace.traceBegin(4096L, "subpixelFlagTraverseHierarchy");
            }
            try {
                getAllChildTextView(this.rootView, this.childrenTextViews);
                if (zIsTagEnabled2) {
                    Trace.traceEnd(4096L);
                }
                zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, "subpixelFlagDisableForTextView");
                }
                try {
                    Iterator it = this.childrenTextViews.iterator();
                    while (it.hasNext()) {
                        TextView textView = (TextView) ((WeakReference) it.next()).get();
                        if (textView != null) {
                            textView.setPaintFlags(textView.getPaintFlags() | 128);
                        }
                    }
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            } finally {
                if (zIsTagEnabled2) {
                    Trace.traceEnd(4096L);
                }
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
