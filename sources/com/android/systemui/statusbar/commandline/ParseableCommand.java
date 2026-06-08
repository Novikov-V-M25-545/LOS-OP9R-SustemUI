package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ParseableCommand implements Command {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public final String description;
    public final Flag help$delegate;
    public final String name;
    public final CommandParser parser;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static void describe(Iterable iterable, IndentingPrintWriter indentingPrintWriter) {
            indentingPrintWriter.increaseIndent();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ((Describable) it.next()).describe(indentingPrintWriter);
                indentingPrintWriter.println();
            }
            indentingPrintWriter.decreaseIndent();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ParseableCommand.class, "help", "getHelp()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    public ParseableCommand(String str, String str2) {
        this.name = str;
        this.description = str2;
        CommandParser commandParser = new CommandParser();
        ArrayList arrayList = new ArrayList();
        commandParser._flags = arrayList;
        commandParser.flags = arrayList;
        ArrayList arrayList2 = new ArrayList();
        commandParser._params = arrayList2;
        commandParser.params = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        commandParser._subCommands = arrayList3;
        commandParser.subCommands = arrayList3;
        commandParser.tokenSet = new LinkedHashSet();
        VarHandle.storeStoreFence();
        this.parser = commandParser;
        this.help$delegate = flag("help", "h", "Print help and return");
    }

    public abstract void execute(PrintWriter printWriter);

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        KProperty[] kPropertyArr;
        int i;
        CommandParser commandParser = this.parser;
        try {
            boolean z = commandParser.parse(list);
            List list2 = commandParser.subCommands;
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                kPropertyArr = $$delegatedProperties;
                i = 0;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                Flag flag = ((OptionalSubCommand) next).cmd.help$delegate;
                KProperty kProperty = kPropertyArr[0];
                if (flag.inner) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(((OptionalSubCommand) obj).cmd);
            }
            KProperty kProperty2 = kPropertyArr[0];
            if (this.help$delegate.inner) {
                help(printWriter);
                return;
            }
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ((ParseableCommand) obj2).help(printWriter);
                }
                return;
            }
            if (z) {
                execute(printWriter);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            if (!commandParser.getUnhandledParams().isEmpty()) {
                List unhandledParams = commandParser.getUnhandledParams();
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unhandledParams, 10));
                Iterator it2 = unhandledParams.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((Param) it2.next()).getLongName());
                }
                arrayList3.add("No values passed for required params: " + arrayList4);
            }
            if (!commandParser.getUnhandledSubCmds().isEmpty()) {
                List unhandledSubCmds = commandParser.getUnhandledSubCmds();
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unhandledSubCmds, 10));
                Iterator it3 = unhandledSubCmds.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(((OptionalSubCommand) it3.next()).longName);
                }
                arrayList3.addAll(arrayList5);
                List unhandledSubCmds2 = commandParser.getUnhandledSubCmds();
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(unhandledSubCmds2, 10));
                Iterator it4 = unhandledSubCmds2.iterator();
                while (it4.hasNext()) {
                    ((OptionalSubCommand) it4.next()).getClass();
                    arrayList6.add(null);
                }
                arrayList3.add("No values passed for required sub-commands: " + arrayList6);
            }
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                printWriter.println((String) obj3);
            }
        } catch (ArgParseError e) {
            printWriter.println(e.getMessage());
        } catch (Exception e2) {
            printWriter.println("Unknown exception encountered during parse");
            printWriter.println(e2);
        }
    }

    public final Flag flag(String str, String str2, String str3) {
        if (str2 != null && str2.length() != 1) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Flag short name must be one character long, or null. Got (", str2, ")"));
        }
        if (str.startsWith("-")) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Flags must not start with '-'. Got $(", str, ")"));
        }
        String strConcat = str2 != null ? "-".concat(str2) : null;
        String strConcat2 = "--".concat(str);
        CommandParser commandParser = this.parser;
        String strCheckCliNames = commandParser.checkCliNames(strConcat, strConcat2);
        if (strCheckCliNames != null) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Detected reused flag name (", strCheckCliNames, ")"));
        }
        if (strConcat != null) {
            commandParser.tokenSet.add(strConcat);
        }
        commandParser.tokenSet.add(strConcat2);
        Flag flag = new Flag();
        flag.shortName = strConcat;
        flag.longName = strConcat2;
        flag.description = str3;
        VarHandle.storeStoreFence();
        commandParser._flags.add(flag);
        return flag;
    }

    public final void help(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        String str = this.name;
        int length = str.length() + 2;
        indentingPrintWriter.println("┌" + StringsKt__StringsJVMKt.repeat(length, "─") + "┐");
        indentingPrintWriter.println("│ " + str + " │");
        indentingPrintWriter.println("└" + StringsKt__StringsJVMKt.repeat(length, "─") + "┘");
        indentingPrintWriter.println();
        indentingPrintWriter.increaseIndent();
        usage(indentingPrintWriter);
        indentingPrintWriter.decreaseIndent();
        String str2 = this.description;
        if (str2 != null) {
            indentingPrintWriter.increaseIndent();
            indentingPrintWriter.println(str2);
            indentingPrintWriter.decreaseIndent();
            indentingPrintWriter.println();
        }
        CommandParser commandParser = this.parser;
        List list = commandParser.flags;
        if (!list.isEmpty()) {
            indentingPrintWriter.println("FLAGS:");
            indentingPrintWriter.increaseIndent();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Flag) it.next()).describe(indentingPrintWriter);
                indentingPrintWriter.println();
            }
            indentingPrintWriter.decreaseIndent();
        }
        List list2 = commandParser.params;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (((Param) obj) instanceof SingleArgParam) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list3 = (List) pair.component1();
        List list4 = (List) pair.component2();
        boolean zIsEmpty = list3.isEmpty();
        Companion companion = Companion;
        if (!zIsEmpty) {
            indentingPrintWriter.println("REQUIRED PARAMS:");
            companion.getClass();
            Companion.describe(list3, indentingPrintWriter);
        }
        if (!list4.isEmpty()) {
            indentingPrintWriter.println("OPTIONAL PARAMS:");
            companion.getClass();
            Companion.describe(list4, indentingPrintWriter);
        }
        List list5 = commandParser.subCommands;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list5) {
            arrayList4.add(obj2);
        }
        Pair pair2 = new Pair(arrayList3, arrayList4);
        List list6 = (List) pair2.component1();
        List list7 = (List) pair2.component2();
        if (!list6.isEmpty()) {
            indentingPrintWriter.println("REQUIRED SUBCOMMANDS:");
            companion.getClass();
            Companion.describe(list6, indentingPrintWriter);
        }
        if (list7.isEmpty()) {
            return;
        }
        indentingPrintWriter.println("OPTIONAL SUBCOMMANDS:");
        companion.getClass();
        Companion.describe(list7, indentingPrintWriter);
    }

    public final SingleArgParamOptional param(String str, String str2, String str3, ValueParser valueParser) {
        if (str2 != null && str2.length() != 1) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Parameter short name must be one character long, or null. Got (", str2, ")"));
        }
        if (str.startsWith("-")) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Parameters must not start with '-'. Got $(", str, ")"));
        }
        String strConcat = str2 != null ? "-".concat(str2) : null;
        String strConcat2 = "--".concat(str);
        CommandParser commandParser = this.parser;
        String strCheckCliNames = commandParser.checkCliNames(strConcat, strConcat2);
        if (strCheckCliNames != null) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Detected reused param name (", strCheckCliNames, ")"));
        }
        if (strConcat != null) {
            commandParser.tokenSet.add(strConcat);
        }
        commandParser.tokenSet.add(strConcat2);
        SingleArgParamOptional singleArgParamOptional = new SingleArgParamOptional(new MultipleArgParam(strConcat2, strConcat, str3, valueParser));
        singleArgParamOptional.longName = strConcat2;
        singleArgParamOptional.shortName = strConcat;
        singleArgParamOptional.description = str3;
        singleArgParamOptional.valueParser = valueParser;
        VarHandle.storeStoreFence();
        commandParser._params.add(singleArgParamOptional);
        return singleArgParamOptional;
    }

    public final SingleArgParam required(SingleArgParamOptional singleArgParamOptional) {
        CommandParser commandParser = this.parser;
        commandParser.getClass();
        String str = singleArgParamOptional.longName;
        String str2 = singleArgParamOptional.shortName;
        String str3 = singleArgParamOptional.description;
        SingleArgParam singleArgParam = new SingleArgParam(new MultipleArgParam(str, str2, str3, singleArgParamOptional.valueParser));
        singleArgParam.longName = str;
        singleArgParam.shortName = str2;
        singleArgParam.description = str3;
        VarHandle.storeStoreFence();
        commandParser._params.remove(singleArgParamOptional);
        commandParser._params.add(singleArgParam);
        return singleArgParam;
    }

    public final OptionalSubCommand subCommand(ParseableCommand parseableCommand) {
        CommandParser commandParser = this.parser;
        commandParser.getClass();
        String str = parseableCommand.name;
        String strCheckCliNames = commandParser.checkCliNames(null, str);
        if (strCheckCliNames != null) {
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot re-use name for subcommand (", strCheckCliNames, ")"));
        }
        if (!parseableCommand.parser.subCommands.isEmpty()) {
            throw new IllegalArgumentException("SubCommands may not contain other SubCommands. " + parseableCommand);
        }
        commandParser.tokenSet.add(str);
        OptionalSubCommand optionalSubCommand = new OptionalSubCommand();
        optionalSubCommand.cmd = parseableCommand;
        optionalSubCommand.longName = str;
        optionalSubCommand.description = parseableCommand.description;
        optionalSubCommand.validationStatus = true;
        VarHandle.storeStoreFence();
        commandParser._subCommands.add(optionalSubCommand);
        return optionalSubCommand;
    }

    public void usage(IndentingPrintWriter indentingPrintWriter) {
    }
}
