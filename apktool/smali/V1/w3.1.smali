.class public final LV1/w3;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LJ/g0;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:D

.field public final synthetic i:LV1/S2;


# direct methods
.method public constructor <init>(LJ/g0;LJ/c0;DLV1/S2;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/w3;->f:LJ/g0;

    iput-object p2, p0, LV1/w3;->g:LJ/c0;

    iput-wide p3, p0, LV1/w3;->h:D

    iput-object p5, p0, LV1/w3;->i:LV1/S2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, LV1/w3;

    iget-wide v3, p0, LV1/w3;->h:D

    iget-object v5, p0, LV1/w3;->i:LV1/S2;

    iget-object v1, p0, LV1/w3;->f:LJ/g0;

    iget-object v2, p0, LV1/w3;->g:LJ/c0;

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LV1/w3;-><init>(LJ/g0;LJ/c0;DLV1/S2;Lu2/d;)V

    iput-object p1, v7, LV1/w3;->e:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/C;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/w3;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/w3;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/w3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/w3;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/w3;->e:Ljava/lang/Object;

    check-cast p1, Lo0/C;

    new-instance v5, LR2/c;

    iget-object v1, p0, LV1/w3;->g:LJ/c0;

    iget-object v4, p0, LV1/w3;->f:LJ/g0;

    const/4 v6, 0x7

    invoke-direct {v5, v4, v1, v6}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v7, LV1/v3;

    iget-wide v8, p0, LV1/w3;->h:D

    iget-object v6, p0, LV1/w3;->i:LV1/S2;

    invoke-direct {v7, v1, v8, v9, v6}, LV1/v3;-><init>(LJ/c0;DLV1/S2;)V

    new-instance v8, LV1/m;

    const/16 v6, 0xc

    invoke-direct {v8, v1, v6}, LV1/m;-><init>(LJ/c0;I)V

    new-instance v6, LV1/l3;

    invoke-direct {v6, v4, v1}, LV1/l3;-><init>(LJ/g0;LJ/c0;)V

    iput v3, p0, LV1/w3;->d:I

    sget v1, Lr/F;->a:F

    new-instance v1, Lr/C;

    const/4 v9, 0x0

    move-object v4, v1

    invoke-direct/range {v4 .. v9}, Lr/C;-><init>(LD2/c;LD2/e;LD2/a;LD2/a;Lu2/d;)V

    invoke-static {p1, v1, p0}, Lf/b;->d(Lo0/C;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object v2
.end method
