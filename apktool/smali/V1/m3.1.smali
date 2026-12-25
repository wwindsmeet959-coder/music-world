.class public final LV1/m3;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LJ/c0;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:LV1/S2;


# direct methods
.method public constructor <init>(LJ/c0;LJ/c0;LV1/S2;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/m3;->f:LJ/c0;

    iput-object p2, p0, LV1/m3;->g:LJ/c0;

    iput-object p3, p0, LV1/m3;->h:LV1/S2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LV1/m3;

    iget-object v1, p0, LV1/m3;->g:LJ/c0;

    iget-object v2, p0, LV1/m3;->h:LV1/S2;

    iget-object v3, p0, LV1/m3;->f:LJ/c0;

    invoke-direct {v0, v3, v1, v2, p2}, LV1/m3;-><init>(LJ/c0;LJ/c0;LV1/S2;Lu2/d;)V

    iput-object p1, v0, LV1/m3;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/C;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/m3;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/m3;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/m3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    const/4 v1, 0x1

    sget-object v2, Lv2/a;->d:Lv2/a;

    iget v3, v0, LV1/m3;->d:I

    sget-object v4, Lq2/y;->a:Lq2/y;

    if-eqz v3, :cond_1

    if-ne v3, v1, :cond_0

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v3, v0, LV1/m3;->e:Ljava/lang/Object;

    check-cast v3, Lo0/C;

    new-instance v5, LV1/a3;

    iget-object v6, v0, LV1/m3;->f:LJ/c0;

    iget-object v7, v0, LV1/m3;->g:LJ/c0;

    invoke-direct {v5, v6, v7, v1}, LV1/a3;-><init>(LJ/c0;LJ/c0;I)V

    new-instance v8, LV1/k3;

    iget-object v9, v0, LV1/m3;->h:LV1/S2;

    const/4 v10, 0x0

    invoke-direct {v8, v9, v7, v6, v10}, LV1/k3;-><init>(LV1/S2;LJ/c0;LJ/c0;I)V

    new-instance v9, LV1/Y0;

    const/4 v10, 0x6

    invoke-direct {v9, v6, v7, v10}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v10, LV1/l3;

    invoke-direct {v10, v6, v7}, LV1/l3;-><init>(LJ/c0;LJ/c0;)V

    iput v1, v0, LV1/m3;->d:I

    sget v6, Lr/F;->a:F

    new-instance v15, LC/f0;

    const/4 v6, 0x2

    invoke-direct {v15, v6, v5}, LC/f0;-><init>(ILjava/lang/Object;)V

    new-instance v5, LC/d0;

    invoke-direct {v5, v8, v1}, LC/d0;-><init>(LD2/a;I)V

    sget-object v12, Lr/A;->f:Lr/A;

    new-instance v13, LE2/v;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lr/B;

    const/16 v19, 0x0

    const/4 v14, 0x0

    move-object v11, v1

    move-object/from16 v16, v10

    move-object/from16 v17, v9

    move-object/from16 v18, v5

    invoke-direct/range {v11 .. v19}, Lr/B;-><init>(LD2/a;LE2/v;Lr/T;LD2/f;LD2/e;LD2/a;LD2/c;Lu2/d;)V

    invoke-static {v3, v1, v0}, Lf/b;->d(Lo0/C;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    move-object v1, v4

    :goto_0
    if-ne v1, v2, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, v4

    :goto_1
    if-ne v1, v2, :cond_4

    return-object v2

    :cond_4
    :goto_2
    return-object v4
.end method
