.class public final Ly/f0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lo0/C;

.field public final synthetic f:Ly/m0;


# direct methods
.method public constructor <init>(Lo0/C;Ly/m0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/f0;->e:Lo0/C;

    iput-object p2, p0, Ly/f0;->f:Ly/m0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Ly/f0;

    iget-object v0, p0, Ly/f0;->e:Lo0/C;

    iget-object v1, p0, Ly/f0;->f:Ly/m0;

    invoke-direct {p1, v0, v1, p2}, Ly/f0;-><init>(Lo0/C;Ly/m0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/f0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/f0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/f0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    const/4 v1, 0x1

    sget-object v2, Lv2/a;->d:Lv2/a;

    iget v3, v0, Ly/f0;->d:I

    sget-object v4, Lq2/y;->a:Lq2/y;

    if-eqz v3, :cond_1

    if-ne v3, v1, :cond_0

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iput v1, v0, Ly/f0;->d:I

    new-instance v3, LC/A;

    iget-object v5, v0, Ly/f0;->f:Ly/m0;

    invoke-direct {v3, v5, v1}, LC/A;-><init>(Ly/m0;I)V

    new-instance v6, Ly/h0;

    const/4 v7, 0x0

    invoke-direct {v6, v5, v7}, Ly/h0;-><init>(Ly/m0;I)V

    new-instance v14, Ly/h0;

    invoke-direct {v14, v5, v1}, Ly/h0;-><init>(Ly/m0;I)V

    new-instance v13, LD0/a;

    const/16 v7, 0xd

    invoke-direct {v13, v7, v5}, LD0/a;-><init>(ILjava/lang/Object;)V

    sget v5, Lr/F;->a:F

    new-instance v12, LC/f0;

    const/4 v5, 0x2

    invoke-direct {v12, v5, v3}, LC/f0;-><init>(ILjava/lang/Object;)V

    new-instance v15, LC/d0;

    invoke-direct {v15, v6, v1}, LC/d0;-><init>(LD2/a;I)V

    sget-object v9, Lr/A;->f:Lr/A;

    new-instance v10, LE2/v;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lr/B;

    const/16 v16, 0x0

    const/4 v11, 0x0

    move-object v8, v1

    invoke-direct/range {v8 .. v16}, Lr/B;-><init>(LD2/a;LE2/v;Lr/T;LD2/f;LD2/e;LD2/a;LD2/c;Lu2/d;)V

    iget-object v3, v0, Ly/f0;->e:Lo0/C;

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

    goto :goto_2

    :cond_4
    move-object v1, v4

    :goto_2
    if-ne v1, v2, :cond_5

    return-object v2

    :cond_5
    :goto_3
    return-object v4
.end method
