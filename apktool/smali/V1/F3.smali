.class public final synthetic LV1/F3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:LV1/j4;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/UserProfile;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:LJ/c0;

.field public final synthetic i:LJ/c0;

.field public final synthetic j:LJ/c0;

.field public final synthetic k:LJ/c0;

.field public final synthetic l:LJ/c0;

.field public final synthetic m:LJ/c0;

.field public final synthetic n:LJ/c0;

.field public final synthetic o:LJ/c0;

.field public final synthetic p:LJ/c0;

.field public final synthetic q:LJ/c0;

.field public final synthetic r:LJ/c0;

.field public final synthetic s:LJ/c0;

.field public final synthetic t:LJ/c0;

.field public final synthetic u:LJ/c0;

.field public final synthetic v:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/UserProfile;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;)V
    .locals 2

    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, LV1/F3;->d:LV1/j4;

    move-object v1, p2

    iput-object v1, v0, LV1/F3;->e:LV1/S2;

    move-object v1, p3

    iput-object v1, v0, LV1/F3;->f:Lcom/ar/music/app/data/UserProfile;

    move-object v1, p4

    iput-object v1, v0, LV1/F3;->g:LJ/c0;

    move-object v1, p5

    iput-object v1, v0, LV1/F3;->h:LJ/c0;

    move-object v1, p6

    iput-object v1, v0, LV1/F3;->i:LJ/c0;

    move-object v1, p7

    iput-object v1, v0, LV1/F3;->j:LJ/c0;

    move-object v1, p8

    iput-object v1, v0, LV1/F3;->k:LJ/c0;

    move-object v1, p9

    iput-object v1, v0, LV1/F3;->l:LJ/c0;

    move-object v1, p10

    iput-object v1, v0, LV1/F3;->m:LJ/c0;

    move-object v1, p11

    iput-object v1, v0, LV1/F3;->n:LJ/c0;

    move-object v1, p12

    iput-object v1, v0, LV1/F3;->o:LJ/c0;

    move-object v1, p13

    iput-object v1, v0, LV1/F3;->p:LJ/c0;

    move-object/from16 v1, p14

    iput-object v1, v0, LV1/F3;->q:LJ/c0;

    move-object/from16 v1, p15

    iput-object v1, v0, LV1/F3;->r:LJ/c0;

    move-object/from16 v1, p16

    iput-object v1, v0, LV1/F3;->s:LJ/c0;

    move-object/from16 v1, p17

    iput-object v1, v0, LV1/F3;->t:LJ/c0;

    move-object/from16 v1, p18

    iput-object v1, v0, LV1/F3;->u:LJ/c0;

    move-object/from16 v1, p19

    iput-object v1, v0, LV1/F3;->v:LJ/c0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 25

    move-object/from16 v0, p0

    iget-object v3, v0, LV1/F3;->g:LJ/c0;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v1, v0, LV1/F3;->h:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lcom/ar/music/app/data/ProfileKt;->validateDisplayName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v4, v0, LV1/F3;->i:LJ/c0;

    invoke-interface {v4}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Lcom/ar/music/app/data/ProfileKt;->validateUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v0, LV1/F3;->j:LJ/c0;

    if-eqz v2, :cond_1

    invoke-interface {v6, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    if-eqz v5, :cond_2

    invoke-interface {v6, v5}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_2
    invoke-interface {v4}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lcom/ar/music/app/data/ProfileKt;->normalizeUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v2, v0, LV1/F3;->d:LV1/j4;

    iget-object v2, v2, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    iget-object v7, v0, LV1/F3;->f:Lcom/ar/music/app/data/UserProfile;

    if-eqz v4, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v8

    if-eqz v7, :cond_4

    invoke-virtual {v7}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v10

    goto :goto_0

    :cond_4
    move-object v10, v5

    :goto_0
    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3

    goto :goto_1

    :cond_5
    move-object v4, v5

    :goto_1
    check-cast v4, Lcom/ar/music/app/data/UserProfile;

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\u201c@"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\u201d is already used by "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " on this device."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v6, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_6
    invoke-interface {v6, v5}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v3, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    new-instance v4, Lcom/ar/music/app/data/ProfileDraft;

    if-eqz v7, :cond_7

    invoke-virtual {v7}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v2

    move-object v8, v2

    goto :goto_2

    :cond_7
    move-object v8, v5

    :goto_2
    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v1, v0, LV1/F3;->k:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xa0

    invoke-static {v2, v1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v11

    iget-object v1, v0, LV1/F3;->l:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x28

    invoke-static {v2, v1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v12

    iget-object v1, v0, LV1/F3;->m:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, Ljava/lang/String;

    iget-object v1, v0, LV1/F3;->n:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    iget-object v1, v0, LV1/F3;->o:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v16, v1

    check-cast v16, Ljava/lang/String;

    iget-object v1, v0, LV1/F3;->p:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Lr2/l;->Y(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v17

    iget-object v1, v0, LV1/F3;->q:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v18, v1

    check-cast v18, Ljava/util/List;

    iget-object v1, v0, LV1/F3;->r:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v19

    iget-object v1, v0, LV1/F3;->s:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v20

    iget-object v1, v0, LV1/F3;->t:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    iget-object v1, v0, LV1/F3;->u:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v22

    const/4 v13, 0x0

    const/16 v23, 0x20

    const/16 v24, 0x0

    move-object v7, v4

    invoke-direct/range {v7 .. v24}, Lcom/ar/music/app/data/ProfileDraft;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZILE2/g;)V

    new-instance v7, LV1/C3;

    iget-object v8, v0, LV1/F3;->v:LJ/c0;

    iget-object v9, v0, LV1/F3;->e:LV1/S2;

    const/4 v10, 0x2

    move-object v1, v7

    move-object v2, v9

    move-object v11, v4

    move-object v4, v8

    move-object v8, v5

    move-object v5, v6

    move v6, v10

    invoke-direct/range {v1 .. v6}, LV1/C3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v2, LV1/H2;

    invoke-direct {v2, v9, v11, v7, v8}, LV1/H2;-><init>(LV1/S2;Lcom/ar/music/app/data/ProfileDraft;LV1/C3;Lu2/d;)V

    const/4 v3, 0x3

    invoke-static {v1, v8, v8, v2, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
