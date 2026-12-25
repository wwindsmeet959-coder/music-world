.class public final Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/z;

.field public static final b:LJ/Y0;

.field public static final c:LJ/Y0;

.field public static final d:LJ/Y0;

.field public static final e:LJ/Y0;

.field public static final f:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lv0/L;->f:Lv0/L;

    sget-object v1, LJ/W;->i:LJ/W;

    new-instance v2, LJ/z;

    invoke-direct {v2, v1, v0}, LJ/z;-><init>(LJ/M0;LD2/a;)V

    sput-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    sget-object v0, Lv0/L;->g:Lv0/L;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    sget-object v0, Lv0/L;->h:Lv0/L;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:LJ/Y0;

    sget-object v0, Lv0/L;->i:Lv0/L;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d:LJ/Y0;

    sget-object v0, Lv0/L;->j:Lv0/L;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->e:LJ/Y0;

    sget-object v0, Lv0/L;->k:Lv0/L;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LJ/Y0;

    return-void
.end method

.method public static final a(Lv0/t;LR/a;LJ/p;I)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    const/4 v5, 0x1

    const v7, 0x5342453c

    invoke-virtual {v2, v7}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v7, v3, 0x6

    if-nez v7, :cond_1

    invoke-virtual {v2, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int/2addr v7, v3

    goto :goto_1

    :cond_1
    move v7, v3

    :goto_1
    and-int/lit8 v8, v3, 0x30

    if-nez v8, :cond_3

    invoke-virtual {v2, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v7, v8

    :cond_3
    and-int/lit8 v7, v7, 0x13

    const/16 v8, 0x12

    if-ne v7, v8, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_5
    :goto_3
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v9, LJ/l;->a:LJ/W;

    if-ne v8, v9, :cond_6

    new-instance v8, Landroid/content/res/Configuration;

    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    invoke-virtual {v10}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v10

    invoke-direct {v8, v10}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    sget-object v10, LJ/W;->i:LJ/W;

    invoke-static {v8, v10}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v8

    invoke-virtual {v2, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    check-cast v8, LJ/c0;

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v9, :cond_7

    new-instance v10, Lr/p0;

    invoke-direct {v10, v8, v5}, Lr/p0;-><init>(LJ/c0;I)V

    invoke-virtual {v2, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v10, LD2/c;

    invoke-virtual {v0, v10}, Lv0/t;->setConfigurationChangeObserver(LD2/c;)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v9, :cond_8

    new-instance v10, Lv0/W;

    invoke-direct {v10, v7}, Lv0/W;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v10, Lv0/W;

    invoke-virtual/range {p0 .. p0}, Lv0/t;->getViewTreeOwners()Lv0/l;

    move-result-object v11

    if-eqz v11, :cond_1b

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    iget-object v13, v11, Lv0/l;->b:Lx1/f;

    if-ne v12, v9, :cond_d

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v12

    const-string v14, "null cannot be cast to non-null type android.view.View"

    invoke-static {v14, v12}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v12, Landroid/view/View;

    const v14, 0x7f07002d

    invoke-virtual {v12, v14}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v14

    instance-of v15, v14, Ljava/lang/String;

    const/16 v16, 0x0

    if-eqz v15, :cond_9

    check-cast v14, Ljava/lang/String;

    goto :goto_4

    :cond_9
    move-object/from16 v14, v16

    :goto_4
    if-nez v14, :cond_a

    invoke-virtual {v12}, Landroid/view/View;->getId()I

    move-result v12

    invoke-static {v12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v14

    :cond_a
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-class v15, LS/k;

    invoke-virtual {v15}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v15, 0x3a

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    move-object v14, v13

    check-cast v14, Lc/l;

    iget-object v14, v14, Lc/l;->g:LC/S;

    iget-object v14, v14, LC/S;->d:Ljava/lang/Object;

    check-cast v14, Lx1/e;

    invoke-virtual {v14, v12}, Lx1/e;->a(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v15

    if-eqz v15, :cond_b

    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v15}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v16

    check-cast v16, Ljava/lang/Iterable;

    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v5, v17

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v15, v5}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v6

    move-object/from16 v19, v15

    const-string v15, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }"

    invoke-static {v15, v6}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v4, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v15, v19

    const/4 v5, 0x1

    goto :goto_5

    :cond_b
    move-object/from16 v4, v16

    :cond_c
    sget-object v5, Lv0/m;->j:Lv0/m;

    sget-object v6, LS/m;->a:LJ/Y0;

    new-instance v6, LS/l;

    invoke-direct {v6, v4, v5}, LS/l;-><init>(Ljava/util/Map;LD2/c;)V

    :try_start_0
    new-instance v4, Landroidx/lifecycle/J;

    const/4 v5, 0x2

    invoke-direct {v4, v5, v6}, Landroidx/lifecycle/J;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v14, v12, v4}, Lx1/e;->c(Ljava/lang/String;Lx1/d;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v4, 0x1

    goto :goto_6

    :catch_0
    const/4 v4, 0x0

    :goto_6
    new-instance v5, Lv0/i0;

    new-instance v15, Lv0/j0;

    invoke-direct {v15, v4, v14, v12}, Lv0/j0;-><init>(ZLx1/e;Ljava/lang/String;)V

    invoke-direct {v5, v6, v15}, Lv0/i0;-><init>(LS/l;Lv0/j0;)V

    invoke-virtual {v2, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v12, v5

    :cond_d
    check-cast v12, Lv0/i0;

    sget-object v4, Lq2/y;->a:Lq2/y;

    invoke-virtual {v2, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_e

    if-ne v6, v9, :cond_f

    :cond_e
    new-instance v6, Ls0/A;

    const/4 v5, 0x5

    invoke-direct {v6, v5, v12}, Ls0/A;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v6, LD2/c;

    invoke-static {v4, v6, v2}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-interface {v8}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/res/Configuration;

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_10

    new-instance v5, Lz0/c;

    invoke-direct {v5}, Lz0/c;-><init>()V

    invoke-virtual {v2, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v5, Lz0/c;

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_12

    new-instance v6, Landroid/content/res/Configuration;

    invoke-direct {v6}, Landroid/content/res/Configuration;-><init>()V

    if-eqz v4, :cond_11

    invoke-virtual {v6, v4}, Landroid/content/res/Configuration;->setTo(Landroid/content/res/Configuration;)V

    :cond_11
    invoke-virtual {v2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v6, Landroid/content/res/Configuration;

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_13

    new-instance v4, Lv0/M;

    invoke-direct {v4, v6, v5}, Lv0/M;-><init>(Landroid/content/res/Configuration;Lz0/c;)V

    invoke-virtual {v2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    check-cast v4, Lv0/M;

    invoke-virtual {v2, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v6, :cond_14

    if-ne v14, v9, :cond_15

    :cond_14
    new-instance v14, Lv/M;

    const/4 v6, 0x1

    invoke-direct {v14, v7, v4, v6}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    check-cast v14, LD2/c;

    invoke-static {v5, v14, v2}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_16

    new-instance v4, Lz0/d;

    invoke-direct {v4}, Lz0/d;-><init>()V

    invoke-virtual {v2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    check-cast v4, Lz0/d;

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_17

    new-instance v6, Lv0/N;

    invoke-direct {v6, v4}, Lv0/N;-><init>(Lz0/d;)V

    invoke-virtual {v2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v6, Lv0/N;

    invoke-virtual {v2, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v14

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v14, :cond_18

    if-ne v15, v9, :cond_19

    :cond_18
    new-instance v15, Lv/M;

    const/4 v9, 0x2

    invoke-direct {v15, v7, v6, v9}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    check-cast v15, LD2/c;

    invoke-static {v4, v15, v2}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    sget-object v6, Lv0/f0;->t:LJ/z;

    invoke-virtual {v2, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    invoke-virtual/range {p0 .. p0}, Lv0/t;->getScrollCaptureInProgress$ui_release()Z

    move-result v14

    or-int/2addr v9, v14

    invoke-interface {v8}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/content/res/Configuration;

    sget-object v14, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v14, v8}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v17

    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v8, v7}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v18

    sget-object v7, Lq1/e;->a:LJ/p0;

    iget-object v8, v11, Lv0/l;->a:Landroidx/lifecycle/t;

    invoke-virtual {v7, v8}, LJ/p0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v19

    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->e:LJ/Y0;

    invoke-virtual {v7, v13}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v20

    sget-object v7, LS/m;->a:LJ/Y0;

    invoke-virtual {v7, v12}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v21

    invoke-virtual/range {p0 .. p0}, Lv0/t;->getView()Landroid/view/View;

    move-result-object v7

    sget-object v8, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LJ/Y0;

    invoke-virtual {v8, v7}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v22

    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:LJ/Y0;

    invoke-virtual {v7, v5}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v23

    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d:LJ/Y0;

    invoke-virtual {v5, v4}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v24

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v6, v4}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v25

    filled-new-array/range {v17 .. v25}, [LJ/q0;

    move-result-object v4

    new-instance v5, LG/u;

    const/4 v6, 0x4

    invoke-direct {v5, v0, v10, v1, v6}, LG/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v6, 0x57b729fc

    invoke-static {v6, v5, v2}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v6, 0x38

    invoke-static {v4, v5, v2, v6}, LJ/d;->b([LJ/q0;LR/a;LJ/p;I)V

    :goto_7
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_1a

    new-instance v4, LC/Q;

    const/16 v5, 0xa

    invoke-direct {v4, v3, v5, v0, v1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v4, v2, LJ/s0;->d:LD2/e;

    :cond_1a
    return-void

    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Called when the ViewTreeOwnersAvailability is not yet in Available state"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final b(Ljava/lang/String;)V
    .locals 3

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "CompositionLocal "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " not present"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final getLocalLifecycleOwner()LJ/p0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJ/p0;"
        }
    .end annotation

    sget-object v0, Lq1/e;->a:LJ/p0;

    return-object v0
.end method
